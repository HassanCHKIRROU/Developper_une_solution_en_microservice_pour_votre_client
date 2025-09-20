package com.medapp.patientservice.service;

import com.medapp.patientservice.domain.Patient;
import com.medapp.patientservice.repo.PatientRepository;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

/**
 * Service métier pour la gestion des patients.
 *
 *   <li>Ajout de la prise en charge du champ optionnel
 *       pour mettre à jour uniquement les informations personnelles .</li>
 *   <li>Annote les méthodes avec {@code @Transactional} pour réduire les I/O inutiles
 *       (lecture seule par défaut) .</li>
 *   <li>Optimise la suppression.</li>
 * </ul>
 * </p>
 *l’accès est protégé par Spring Security (authentification) via les couches Web.</p>
 */
@Service
@Transactional(readOnly = true)
public class PatientService {

  private final PatientRepository repo;

  public PatientService(PatientRepository repo) {
    this.repo = repo;
  }

  /**
   * Liste paginée des patients.
   */
  public Page<Patient> list(Pageable pageable) {
    return repo.findAll(pageable);
  }

  /**
   * Récupère un patient par identifiant.
   *
   * @throws ResponseStatusException 404 si non trouvé
   */
  public Patient getById(Long id) {
    return repo.findById(id)
        .orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient not found"));
  }

  /**
   * Crée un patient.
   * <p>
   * L’ID est forcé à {@code null} pour laisser JPA l’auto-générer.
   * Tous les champs de l’entité, y compris {@code informationsPersonnelles}, sont pris en compte.
   * </p>
   */
  @Transactional
  public Patient create(Patient p) {
    p.setId(null); // sécurité: s'assurer que JPA génère l'id
    normalize(p);
    return repo.save(p);
  }

  /**
   * Met à jour un patient existant (remplacement des champs).
   * <p>
   * Inclus : firstName, lastName, birthDate, gender, address, phone,
   * et <b>informationsPersonnelles</b>.
   * </p>
   *
   * @throws ResponseStatusException 404 si non trouvé
   */
  @Transactional
  public Patient update(Long id, Patient p) {
    Patient existing = getById(id);

    existing.setFirstName(p.getFirstName());
    existing.setLastName(p.getLastName());
    existing.setBirthDate(p.getBirthDate());
    existing.setGender(p.getGender());
    existing.setAddress(p.getAddress());
    existing.setPhone(p.getPhone());
    // Nouveau champ pris en charge :
    existing.setInformationsPersonnelles(p.getInformationsPersonnelles());

    normalize(existing);
    return repo.save(existing);
  }

  /**
   * Met à jour uniquement les « informations personnelles » d’un patient.
   * <p>
   * Utile pour le bouton « Mettre à jour informations personnelles » côté front
   * sans toucher aux autres champs.
   * </p>
   *
   * @throws ResponseStatusException 404 si non trouvé
   */
  @Transactional
  public Patient updateInformationsPersonnelles(Long id, String informationsPersonnelles) {
    Patient existing = getById(id);
    existing.setInformationsPersonnelles(emptyToNull(informationsPersonnelles));
    return repo.save(existing);
  }

  /**
   * Supprime un patient par identifiant.
   * <p>
   * Utilise un seul appel BDD ({@code deleteById}) et traduit en 404 si l’ID n’existe pas.
   * </p>
   *
   * @throws ResponseStatusException 404 si non trouvé
   */
  @Transactional
  public void delete(Long id) {
    try {
      repo.deleteById(id);
    } catch (EmptyResultDataAccessException e) {
      throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient not found");
    }
  }

  // ---------- Helpers ----------

  /**
   * Normalise légèrement les champs texte pour éviter les espaces parasites
   * et réduire l’empreinte en base .
   */
  private void normalize(Patient p) {
    p.setFirstName(trimToNull(p.getFirstName()));
    p.setLastName(trimToNull(p.getLastName()));
    p.setAddress(trimToNull(p.getAddress()));
    p.setPhone(trimToNull(p.getPhone()));
    p.setInformationsPersonnelles(trimToNull(p.getInformationsPersonnelles()));
  }

  private String trimToNull(String s) {
    if (s == null) return null;
    String t = s.trim();
    return t.isEmpty() ? null : t;
  }

  private String emptyToNull(String s) {
    return (s == null || s.isEmpty()) ? null : s;
    
  }
}
