// Developed by Abhay Kumar Pathak
package com.example.jira.repository;

import com.example.jira.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project, Long> {
}
