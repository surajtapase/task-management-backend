package com.taskmanagement.team;
import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface TeamMemberRepository extends JpaRepository<TeamMember,String> { boolean existsByTeamIdAndUserId(String teamId,String userId); Optional<TeamMember> findByTeamIdAndUserId(String teamId,String userId); List<TeamMember> findByTeamId(String teamId); }
