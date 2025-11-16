// Developed by Abhay Kumar Pathak
package com.example.jira.service.impl;

import com.example.jira.model.Task;
import com.example.jira.model.TaskStatus;
import com.example.jira.repository.TaskRepository;
import com.example.jira.service.TaskService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepo;

    public TaskServiceImpl(TaskRepository taskRepo) {
        this.taskRepo = taskRepo;
    }

    @Override
    public Task save(Task t) {
        return taskRepo.save(t);
    }

    @Override
    public Optional<Task> findById(Long id) {
        return taskRepo.findById(id);
    }

    @Override
    public List<Task> findByStatus(TaskStatus status) {
        return taskRepo.findByStatus(status);
    }
}
