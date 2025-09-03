package com.taskmanagement.repository;


import com.taskmanagement.model.TaskActivity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskActivityRepository extends JpaRepository<TaskActivity, Long> {
 List<TaskActivity> findByTask_IdOrderByCreatedAtDesc(Long taskId);
}
