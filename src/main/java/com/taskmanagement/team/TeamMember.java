package com.taskmanagement.team;
import com.taskmanagement.user.User;
import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;
@Entity @Table(uniqueConstraints=@UniqueConstraint(columnNames={"team_id","user_id"})) @Getter @Setter @NoArgsConstructor
public class TeamMember {
 @Id @GeneratedValue(strategy=GenerationType.UUID) private String id;
 @ManyToOne(optional=false) private Team team;
 @ManyToOne(optional=false) private User user;
 @Enumerated(EnumType.STRING) @Column(nullable=false) private TeamRole role;
 @Column(nullable=false,updatable=false) private Instant joinedAt=Instant.now();
 public TeamMember(Team team,User user,TeamRole role){this.team=team;this.user=user;this.role=role;}
}
