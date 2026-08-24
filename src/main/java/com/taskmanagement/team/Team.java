package com.taskmanagement.team;
import com.taskmanagement.user.User;
import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;
@Entity @Getter @Setter @NoArgsConstructor
public class Team {
 @Id @GeneratedValue(strategy=GenerationType.UUID) private String id;
 @Column(nullable=false,length=120) private String name;
 @Column(length=1000) private String description;
 @ManyToOne(optional=false) private User owner;
 @Column(nullable=false,updatable=false) private Instant createdAt=Instant.now();
 public Team(String name,String description,User owner){this.name=name;this.description=description;this.owner=owner;}
}
