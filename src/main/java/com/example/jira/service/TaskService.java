// Developed by Abhay Kumar Pathak
package com.example.jira.service;

import com.example.jira.model.Task;
import com.example.jira.model.TaskStatus;
import java.util.List;
import java.util.Optional;

public interface TaskService {
    Task save(Task t);
    Optional<Task> findById(Long id);
    List<Task> findByStatus(TaskStatus status);
}
