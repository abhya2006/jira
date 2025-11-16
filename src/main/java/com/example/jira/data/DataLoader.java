// Developed by Abhay Kumar Pathak
package com.example.jira.data;

import com.example.jira.model.*;
import com.example.jira.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Set;

@Component
public class DataLoader implements CommandLineRunner {

    private final UserRepository userRepo;
    private final TaskRepository taskRepo;
    private final ProjectRepository projectRepo;

    public DataLoader(UserRepository userRepo, TaskRepository taskRepo, ProjectRepository projectRepo) {
        this.userRepo = userRepo;
        this.taskRepo = taskRepo;
        this.projectRepo = projectRepo;
    }

    @Override
    public void run(String... args) throws Exception {

        if (userRepo.count() == 0) {

            User emp1 = new User(null, "emp1", "pass", "Employee One", Set.of(Role.ROLE_EMPLOYEE));
            User emp2 = new User(null, "emp2", "pass", "Employee Two", Set.of(Role.ROLE_EMPLOYEE));
            User manager = new User(null, "manager1", "pass", "Manager One", Set.of(Role.ROLE_MANAGER));

            userRepo.save(manager);
            userRepo.save(emp1);
            userRepo.save(emp2);

            Project p = new Project(null, "Demo Project", "This is a test project");
            projectRepo.save(p);

            taskRepo.save(new Task(null, "Task A", "Initialize repo", emp1, p, TaskStatus.TO_DO, LocalDateTime.now(), null));
            taskRepo.save(new Task(null, "Task B", "Setup database", emp2, p, TaskStatus.IN_PROGRESS, LocalDateTime.now(), null));
            taskRepo.save(new Task(null, "Task C", "Write API", emp1, p, TaskStatus.IN_REVIEW, LocalDateTime.now(), null));
        }
    }
}
