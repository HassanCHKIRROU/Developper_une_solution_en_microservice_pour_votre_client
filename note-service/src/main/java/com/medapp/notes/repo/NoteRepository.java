package com.medapp.notes.repo;

import com.medapp.notes.domain.Note;
import java.util.List;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface NoteRepository extends MongoRepository<Note, String> {
  List<Note> findByPatientIdOrderByCreatedAtDesc(Long patientId, Pageable pageable);
  long countByPatientId(Long patientId);
}
