package com.medapp.patientservice.web;

import com.medapp.patientservice.domain.Patient;
import com.medapp.patientservice.dto.PatientCreateDTO;
import com.medapp.patientservice.dto.PatientResponseDTO;
import com.medapp.patientservice.service.PatientService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

/**
 * Contrôleur REST du microservice Patient.
 *
 * <p>Responsabilités :
 * <ul>
 *   <li>Exposer les endpoints CRUD /api/patients</li>
 *   <li>Valider les entrées (@Valid)</li>
 *   <li>Mapper les entités {@link Patient} vers/depuis des DTOs</li>
 * </ul>
 * « informations personnelles » exposé dans le DTO de réponse.</p>
 */
@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final PatientService service;

    public PatientController(PatientService service) {
        this.service = service;
    }

    /**
     * Liste paginée des patients.
     *
     * @param page index de page (0 par défaut)
     * @param size taille de page (20 par défaut)
     * @return page de {@link PatientResponseDTO}
     */
    @GetMapping
    public Page<PatientResponseDTO> list(@RequestParam(name = "page", defaultValue = "0") int page,
                                         @RequestParam(name = "size", defaultValue = "20") int size) {
        return service.list(PageRequest.of(page, size))
                      .map(this::toDto);
    }

    /**
     * Récupère un patient par identifiant.
     *
     * @param id identifiant du patient
     * @return dossier patient
     */
    @GetMapping("/{id}")
    public PatientResponseDTO getOne(@PathVariable("id") Long id) {
        return toDto(service.getById(id));
    }

    /**
     * Crée un patient.
     *
     * @param body payload de création (validé)
     * @return patient créé
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PatientResponseDTO create(@Valid @RequestBody PatientCreateDTO body) {
        Patient saved = service.create(fromCreateDto(body));
        return toDto(saved);
    }

    /**
     * Met à jour un patient.
     *
     * @param id   identifiant du patient à modifier
     * @param body payload de mise à jour (validé)
     * @return patient mis à jour
     */
    @PutMapping("/{id}")
    public PatientResponseDTO update(@PathVariable("id") Long id,
                                     @Valid @RequestBody PatientCreateDTO body) {
        Patient saved = service.update(id, fromCreateDto(body));
        return toDto(saved);
    }

    /**
     * Supprime un patient.
     *
     * @param id identifiant du patient à supprimer
     */
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("id") Long id) {
        service.delete(id);
    }

    /*
       Mappers Entité  DTO
    */

    /** Convertit une entité {@link Patient} en {@link PatientResponseDTO}. */
    private PatientResponseDTO toDto(Patient p) {
        PatientResponseDTO dto = new PatientResponseDTO();
        dto.setId(p.getId());
        dto.setFirstName(p.getFirstName());
        dto.setLastName(p.getLastName());
        dto.setBirthDate(p.getBirthDate());
        dto.setGender(p.getGender());
        dto.setAddress(p.getAddress());
        dto.setPhone(p.getPhone());
        dto.setInformationsPersonnelles(p.getInformationsPersonnelles());
        return dto;
    }

    /**
     * Convertit un {@link PatientCreateDTO} en entité {@link Patient}.
     * <p>
     * Remarque : dans la version corrigée de {@code PatientCreateDTO},
     * le champ {@code gender} est une chaîne "M" ou "F" (validation via @Pattern).
     * On la convertit ici en {@code char}.
     */
    private Patient fromCreateDto(PatientCreateDTO body) {
        Patient p = new Patient();
        p.setFirstName(body.getFirstName());
        p.setLastName(body.getLastName());
        p.setBirthDate(body.getBirthDate());
        String g = body.getGender(); // "M" ou "F"
        p.setGender((g != null && !g.isEmpty()) ? g.charAt(0) : 0);
        p.setAddress(body.getAddress());
        p.setPhone(body.getPhone());
        p.setInformationsPersonnelles(body.getInformationsPersonnelles());
        return p;
    }
}
