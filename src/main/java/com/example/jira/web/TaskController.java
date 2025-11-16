// Developed by Abhay Kumar Pathak
package com.example.jira.web;

import com.example.jira.model.Task;
import com.example.jira.model.TaskStatus;
import com.example.jira.repository.ProjectRepository;
import com.example.jira.repository.TaskRepository;
import com.example.jira.repository.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Controller
@RequestMapping("/tasks")
public class TaskController {

    private final TaskRepository taskRepo;
    private final UserRepository userRepo;
    private final ProjectRepository projectRepo;

    public TaskController(TaskRepository taskRepo, UserRepository userRepo, ProjectRepository projectRepo) {
        this.taskRepo = taskRepo;
        this.userRepo = userRepo;
        this.projectRepo = projectRepo;
    }

    @PostMapping("/{id}/status")
    public String changeStatus(@PathVariable Long id,
                               @RequestParam TaskStatus status) {

        Task t = taskRepo.findById(id).orElseThrow();
        t.setStatus(status);
        taskRepo.save(t);

        return "redirect:/dashboard";
    }

    @GetMapping("/create")
    public String createTaskForm(Model model) {
        model.addAttribute("users", userRepo.findAll());
        model.addAttribute("projects", projectRepo.findAll());
        return "create-task";
    }

    @PostMapping("/save")
    public String saveTask(@RequestParam String title,
                           @RequestParam String description,
                           @RequestParam Long assigneeId,
                           @RequestParam Long projectId) {

        var assignee = userRepo.findById(assigneeId).orElse(null);
        var project = projectRepo.findById(projectId).orElse(null);

        Task t = new Task();
        t.setTitle(title);
        t.setDescription(description);
        t.setAssignee(assignee);
        t.setProject(project);
        t.setStatus(TaskStatus.TO_DO);
        t.setCreatedAt(LocalDateTime.now());

        taskRepo.save(t);

        return "redirect:/dashboard";
    }
}
