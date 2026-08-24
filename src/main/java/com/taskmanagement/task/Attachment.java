package com.taskmanagement.task;
import com.taskmanagement.user.User; import jakarta.persistence.*; import lombok.*; import java.time.Instant;
@Entity @Getter @Setter @NoArgsConstructor
public class Attachment { @Id @GeneratedValue(strategy=GenerationType.UUID) private String id; @ManyToOne(optional=false) private Task task; @ManyToOne(optional=false) private User uploadedBy; @Column(nullable=false) private String originalFilename; @Column(nullable=false) private String storedFilename; @Column(nullable=false) private String contentType; @Column(nullable=false) private long size; @Column(nullable=false,updatable=false) private Instant createdAt=Instant.now(); }
