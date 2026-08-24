package com.taskmanagement.user;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity @Table(name = "users") @Getter @Setter @NoArgsConstructor
public class User {
  @Id @GeneratedValue(strategy = GenerationType.UUID) private String id;
  @Column(nullable = false, unique = true, length = 120) private String email;
  @Column(nullable = false) private String password;
  @Column(nullable = false, length = 100) private String name;
  @Column(nullable = false, updatable = false) private Instant createdAt = Instant.now();
  public User(String email, String password, String name) { this.email=email; this.password=password; this.name=name; }
}
