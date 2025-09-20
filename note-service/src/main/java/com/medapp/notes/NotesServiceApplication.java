package com.medapp.notes;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.config.EnableMongoAuditing;

@SpringBootApplication
@EnableMongoAuditing // pour @CreatedDate / @LastModifiedDate
public class NotesServiceApplication {
  public static void main(String[] args) {
    SpringApplication.run(NotesServiceApplication.class, args);
  }
}
