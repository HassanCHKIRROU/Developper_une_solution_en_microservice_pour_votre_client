package com.medapp.front.web;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

/**
 * Contrôleur MVC côté front.
 *
 * Responsabilités :
 * - Liste paginée des patients
 * - Détail d’un patient + affichage de l’historique de notes
 * - Création / édition / suppression de patient
 * - Ajout de notes (lecture seule côté historique)
 */
@Controller
public class PatientsController {

  private final RestTemplate rest;

  
  /** URL de la Gateway (ex: http://localhost:8080) */
  @Value("${gateway.base-url}")
  private String gatewayBaseUrl;

  public PatientsController(RestTemplate rest) {
    this.rest = rest;
  }

  
  
  /** Liste paginée des patients. */
  @GetMapping("/")
  public String index(Model model,
                      @RequestParam(name = "page", defaultValue = "0") int page,
                      @RequestParam(name = "size", defaultValue = "20") int size,
                      @RequestParam(name = "msg", required = false) String msg) {
    Object pageObj = null;
    try {
      pageObj = rest.getForObject(
          gatewayBaseUrl + "/api/patients?page=" + page + "&size=" + size,
          Object.class
      );
    } catch (RestClientException e) {
      model.addAttribute("error", "Impossible de charger la liste des patients (API) : " + e.getMessage());
    }
    model.addAttribute("page", pageObj);
    model.addAttribute("msg", msg);
    return "index";
  }

  
  
  /**
   * Détail d’un patient + historique des notes (lecture seule) + badge de risque.
   */
  @GetMapping("/patients/{id}")
  public String details(@PathVariable("id") Long id,
                        Model model,
                        @RequestParam(name = "msg", required = false) String msg,
                        @RequestParam(name = "editNote", required = false) String editNoteId,
                        RedirectAttributes ra) {

    //  Dossier patient 
    PatientDto patient;
    try {
      patient = rest.getForObject(gatewayBaseUrl + "/api/patients/" + id, PatientDto.class);
      if (patient == null) {
        ra.addAttribute("msg", "Dossier introuvable.");
        return "redirect:/";
      }
    } catch (HttpClientErrorException.NotFound e) {
      ra.addAttribute("msg", "Dossier introuvable.");
      return "redirect:/";
    } catch (RestClientException e) {
      ra.addAttribute("msg", "Erreur lors du chargement du dossier : " + e.getMessage());
      return "redirect:/";
    }

    // Historique des notes 
    List<NoteDto> notesList = List.of();
    try {
      NoteDto[] notes = rest.getForObject(
          gatewayBaseUrl + "/api/notes?patientId=" + id + "&page=0&size=100",
          NoteDto[].class
      );
      notesList = (notes != null) ? Arrays.asList(notes) : List.of();
    } catch (RestClientException ignored) {
      // On n'empêche pas l'affichage du dossier si le service de notes est indisponible
    }

    //  Rapport de risque 
    RiskReportDto risk = null;
    try {
      risk = rest.getForObject(gatewayBaseUrl + "/api/risk?patientId=" + id, RiskReportDto.class);
    } catch (RestClientException ignored) {
      // Pas de blocage d’affichage si risk-service indisponible
    }

    model.addAttribute("patient", patient);
    model.addAttribute("notes", notesList);
    model.addAttribute("risk", risk);      // pour la vue (badge)
    model.addAttribute("msg", msg);
    model.addAttribute("editNoteId", editNoteId);
    return "details";
  }

  /** Formulaire de création (vide). */
  @GetMapping("/patients/new")
  public String newForm(Model model) {
    model.addAttribute("form", new PatientDto());
    return "new";
  }

  
  
  /** Création d’un patient. */
  @PostMapping("/patients")
  public String create(@ModelAttribute("form") PatientDto form,
                       Model model,
                       RedirectAttributes ra) {
    try {
      HttpEntity<Map<String, Object>> entity = jsonEntity(toPayload(form));
      rest.postForEntity(gatewayBaseUrl + "/api/patients", entity, PatientDto.class);
      ra.addAttribute("msg", "Dossier créé avec succès.");
      return "redirect:/";
    } catch (HttpClientErrorException.BadRequest e) {
      model.addAttribute("form", form);
      model.addAttribute("error",
          "Données invalides. Vérifie Prénom, Nom, Naissance (yyyy-MM-dd) et Genre (M/F).");
      return "new";
    } catch (RestClientException e) {
      model.addAttribute("form", form);
      model.addAttribute("error",
          "Erreur d’appel API : " + e.getClass().getSimpleName() + " — " + e.getMessage());
      return "new";
    }
  }

  
  
  /** Formulaire d’édition (pré-rempli). */
  @GetMapping("/patients/{id}/edit")
  public String editForm(@PathVariable("id") Long id, Model model) {
    PatientDto patient = rest.getForObject(gatewayBaseUrl + "/api/patients/" + id, PatientDto.class);
    model.addAttribute("form", patient);
    model.addAttribute("id", id);
    return "edit";
  }

  /** Mise à jour d’un patient. */
  @PostMapping("/patients/{id}/edit")
  public String update(@PathVariable("id") Long id,
                       @ModelAttribute("form") PatientDto form,
                       RedirectAttributes ra) {
    HttpEntity<Map<String, Object>> entity = jsonEntity(toPayload(form));
    rest.exchange(
        gatewayBaseUrl + "/api/patients/" + id,
        HttpMethod.PUT,
        entity,
        PatientDto.class
    );
    ra.addAttribute("msg", "Dossier mis à jour.");
    return "redirect:/patients/" + id;
  }

  
  
  /** Suppression d’un patient. */
  @PostMapping("/patients/{id}/delete")
  public String delete(@PathVariable("id") Long id, RedirectAttributes ra) {
    try {
      rest.delete(gatewayBaseUrl + "/api/patients/" + id);
      ra.addAttribute("msg", "Dossier supprimé.");
    } catch (HttpClientErrorException.NotFound e) {
      ra.addAttribute("msg", "Dossier introuvable (déjà supprimé ?).");
    }
    return "redirect:/";
  }

  
  
  /* ==================== NOTES  ==================== */

  
  
  /** Ajout d'une note (POST), puis redirection vers la page du patient. */
  @PostMapping("/patients/{id}/notes")
  public String addNote(@PathVariable("id") Long id,
                        @RequestParam("content") String content,
                        RedirectAttributes ra) {

    String body = (content == null) ? "" : content.trim();
    if (body.isEmpty()) {
      ra.addAttribute("msg", "Le contenu de la note est vide.");
      return "redirect:/patients/" + id;
    }

    Map<String, Object> payload = new HashMap<>();
    payload.put("patientId", id);
    payload.put("content", body);

    try {
      rest.postForEntity(gatewayBaseUrl + "/api/notes", jsonEntity(payload), NoteDto.class);
      ra.addAttribute("msg", "Note ajoutée.");
    } catch (RestClientException e) {
      ra.addAttribute("msg", "Erreur lors de l’ajout de la note : " + e.getMessage());
    }
    return "redirect:/patients/" + id;
  }

  
  
  /* ---------------- Helpers ---------------- */

  
  
  /** Construit une requête JSON (Content-Type: application/json). */
  private HttpEntity<Map<String, Object>> jsonEntity(Map<String, Object> payload) {
    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_JSON);
    return new HttpEntity<>(payload, headers);
  }

  
  
  /**
   * Mappe le PatientDto (front) vers le JSON attendu par l’API patient-service.
   * NB : birthDate est au format ISO "yyyy-MM-dd".
   */
  private Map<String, Object> toPayload(PatientDto dto) {
    Map<String, Object> map = new HashMap<>();
    map.put("firstName", dto.getFirstName());
    map.put("lastName", dto.getLastName());
    map.put("birthDate", dto.getBirthDate() != null ? dto.getBirthDate().toString() : null); // "yyyy-MM-dd"
    String g = dto.getGender();
    map.put("gender", (g != null && !g.isBlank()) ? g.trim().substring(0, 1) : null); // "M"/"F"
    map.put("address", dto.getAddress());
    map.put("phone", dto.getPhone());
    map.put("informationsPersonnelles", dto.getInformationsPersonnelles());
    return map;
  }
}
