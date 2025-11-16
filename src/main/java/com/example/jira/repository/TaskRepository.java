// Developed by Abhay Kumar Pathak
package com.example.jira.repository;

import com.example.jira.model.Task;
import com.example.jira.model.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByStatus(TaskStatus status);
}
