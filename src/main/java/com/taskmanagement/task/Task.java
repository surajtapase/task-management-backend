package com.taskmanagement.task;
import com.taskmanagement.team.Team; import com.taskmanagement.user.User; import jakarta.persistence.*; import lombok.*; import java.time.*;
@Entity @Table(name="tasks") @Getter @Setter @NoArgsConstructor
public class Task {
 @Id @GeneratedValue(strategy=GenerationType.UUID) private String id;
 @Column(nullable=false,length=200) private String title;
 @Column(columnDefinition="TEXT") private String description;
 private Instant dueDate;
 @Enumerated(EnumType.STRING) @Column(nullable=false) private TaskStatus status=TaskStatus.OPEN;
 @ManyToOne(optional=false) private Team team;
 @ManyToOne(optional=false) private User createdBy;
 @ManyToOne private User assignee;
 @Column(nullable=false,updatable=false) private Instant createdAt=Instant.now(); private Instant updatedAt=Instant.now();
 @PreUpdate void touch(){updatedAt=Instant.now();}
}
