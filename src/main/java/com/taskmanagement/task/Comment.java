package com.taskmanagement.task;
import com.taskmanagement.user.User; import jakarta.persistence.*; import lombok.*; import java.time.Instant;
@Entity @Table(name="task_comments") @Getter @Setter @NoArgsConstructor
public class Comment { @Id @GeneratedValue(strategy=GenerationType.UUID) private String id; @ManyToOne(optional=false) private Task task; @ManyToOne(optional=false) private User author; @Column(nullable=false,length=4000) private String content; @Column(nullable=false,updatable=false) private Instant createdAt=Instant.now(); public Comment(Task task,User author,String content){this.task=task;this.author=author;this.content=content;} }
