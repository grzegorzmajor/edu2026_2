package io.github.mat3e.project;

import io.github.mat3e.project.dto.ProjectDto;

class ProjectFactory {
    ProjectSnapshot from(ProjectDto source) {
        var result = new ProjectSnapshot();
        result.setId(source.getId());
        result.setName(source.getName());
        source.getSteps().forEach(stepSource -> {
            var step = new ProjectStepSnapshot(stepSource.getDescription(), stepSource.getDaysToProjectDeadline(), result);
            step.setId(stepSource.getId());
            result.addStep(step);
        });
        return result;
    }
}
