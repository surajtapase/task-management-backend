package com.taskmanagement.task;
import org.springframework.data.domain.*; import org.springframework.data.jpa.repository.*; import java.util.*;
public interface TaskRepository extends JpaRepository<Task,String> {
 @Query("select t from Task t where (:teamId is null or t.team.id=:teamId) and (:assigneeId is null or t.assignee.id=:assigneeId) and (:status is null or t.status=:status) and (:query is null or lower(t.title) like lower(concat('%',:query,'%')) or lower(coalesce(t.description,'')) like lower(concat('%',:query,'%')))")
 Page<Task> search(String teamId,String assigneeId,TaskStatus status,String query,Pageable pageable);
}
