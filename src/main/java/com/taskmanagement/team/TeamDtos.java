package com.taskmanagement.team;
import jakarta.validation.constraints.*; import java.time.Instant; import java.util.List;
public final class TeamDtos { private TeamDtos(){} public record CreateTeamRequest(@NotBlank @Size(max=120) String name,@Size(max=1000) String description){} public record AddMemberRequest(@NotBlank @Email String email){} public record TeamResponse(String id,String name,String description,String ownerId,Instant createdAt,List<MemberResponse> members){} public record MemberResponse(String id,String name,String email,TeamRole role){} }
