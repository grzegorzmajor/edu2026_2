package io.github.mat3e.project.dto;

import javax.persistence.*;
import java.util.List;

@Table(name = "projects")
public interface ProjectDto {
    int getId();
    String getName();
    List<ProjectStepDto> getSteps();
}
