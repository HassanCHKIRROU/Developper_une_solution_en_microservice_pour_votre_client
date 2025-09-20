package com.medapp.notes.web;

import com.medapp.notes.domain.Note;
import com.medapp.notes.dto.NoteCreateDTO;
import com.medapp.notes.dto.NoteResponseDTO;
import com.medapp.notes.service.NoteService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notes")
public class NoteController {
  private final NoteService service;
  public NoteController(NoteService service) { this.service = service; }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public NoteResponseDTO create(@Valid @RequestBody NoteCreateDTO body) {
    Note n = service.create(body);
    return new NoteResponseDTO(n.getId(), n.getPatientId(), n.getContent(), n.getCreatedAt());
  }

  @GetMapping
  public List<NoteResponseDTO> list(@RequestParam(name = "patientId") Long patientId,
                                    @RequestParam(name = "page", defaultValue = "0") int page,
                                    @RequestParam(name = "size", defaultValue = "50") int size) {
    return service.listByPatient(patientId, page, size)
        .stream()
        .map(n -> new NoteResponseDTO(n.getId(), n.getPatientId(), n.getContent(), n.getCreatedAt()))
        .collect(Collectors.toList());
  }

  @GetMapping("/count")
  public long count(@RequestParam(name = "patientId") Long patientId) {
    return service.countByPatient(patientId);
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void delete(@PathVariable("id") String id) {
    service.delete(id);
  }
}

