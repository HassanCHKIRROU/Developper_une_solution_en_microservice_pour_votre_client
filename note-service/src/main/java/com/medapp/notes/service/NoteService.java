package com.medapp.notes.service;

import com.medapp.notes.domain.Note;
import com.medapp.notes.dto.NoteCreateDTO;
import com.medapp.notes.repo.NoteRepository;
import java.util.List;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@Transactional(readOnly = true)
public class NoteService {
	
	
  private final NoteRepository repo;
  public NoteService(NoteRepository repo) { this.repo = repo; }

  @Transactional
  public Note create(NoteCreateDTO dto) {
    // Normalisation douce: unifie les retours chariot -> \n, mais conserve le contenu
    String content = dto.getContent().replace("\r\n", "\n");
    return repo.save(new Note(dto.getPatientId(), content));
  }

  public List<Note> listByPatient(Long patientId, int page, int size) {
    return repo.findByPatientIdOrderByCreatedAtDesc(patientId, PageRequest.of(page, size));
  }

  public long countByPatient(Long patientId) {
    return repo.countByPatientId(patientId);
  }

  @Transactional
  public void delete(String id) {
    repo.deleteById(id);
  }
}
