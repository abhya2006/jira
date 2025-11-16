// Developed by Abhay Kumar Pathak
package com.example.jira.web;

import com.example.jira.model.TaskStatus;
import com.example.jira.service.TaskService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final TaskService taskService;

    public DashboardController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping({"/", "/dashboard"})
    public String dashboard(Model model) {

        model.addAttribute("toDo", taskService.findByStatus(TaskStatus.TO_DO));
        model.addAttribute("inProgress", taskService.findByStatus(TaskStatus.IN_PROGRESS));
        model.addAttribute("inReview", taskService.findByStatus(TaskStatus.IN_REVIEW));
        model.addAttribute("completed", taskService.findByStatus(TaskStatus.COMPLETED));
        model.addAttribute("accepted", taskService.findByStatus(TaskStatus.ACCEPTED));

        return "dashboard";
    }
}
