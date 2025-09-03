package com.taskmanagement.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.taskmanagement.model.Task;
import com.taskmanagement.model.TaskReassignment;
import com.taskmanagement.model.User;
import com.taskmanagement.repository.TaskReassignmentRepository;
import com.taskmanagement.repository.TaskRepository;
import com.taskmanagement.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TaskReassignmentService {

    private final TaskReassignmentRepository repo;
    private final TaskRepository taskRepo;
    private final UserRepository userRepo;

    public TaskReassignment reassignTask(Long taskId, Long fromUserId, Long toUserId, String comment) {
        Task task = taskRepo.findById(taskId).orElseThrow();
        User fromUser = userRepo.findById(fromUserId).orElseThrow();
        User toUser = userRepo.findById(toUserId).orElseThrow();

        TaskReassignment reassignment = TaskReassignment.builder()
                .task(task)
                .fromUser(fromUser)
                .toUser(toUser)
                .comment(comment)
                .reassignedAt(LocalDateTime.now())
                .build();

        return repo.save(reassignment);
    }

    public List<TaskReassignment> getByTask(Long taskId) {
        return repo.findByTask_Id(taskId);
    }
}