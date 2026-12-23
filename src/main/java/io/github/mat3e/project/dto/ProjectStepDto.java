package io.github.mat3e.project.dto;

import javax.validation.constraints.NotNull;

public interface ProjectStepDto {

    int getId();

    @NotNull String getDescription();

}
