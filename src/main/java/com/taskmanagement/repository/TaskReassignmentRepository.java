package com.taskmanagement.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.taskmanagement.model.TaskReassignment;

public interface TaskReassignmentRepository extends JpaRepository<TaskReassignment, Long> {
    List<TaskReassignment> findByTask_Id(Long taskId);
}