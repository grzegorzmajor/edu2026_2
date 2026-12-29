package io.github.mat3e.project;

import javax.validation.constraints.NotNull;

public class ProjectStepSnapshot {
    private int id;
    @NotNull
    private String description;
    private int daysToProjectDeadline;
    private ProjectSnapshot project;

    public ProjectStepSnapshot() {
    }

    ProjectStepSnapshot(@NotNull String description, int daysToProjectDeadline, ProjectSnapshot project) {
        this.description = description;
        this.daysToProjectDeadline = daysToProjectDeadline;
        this.project = project;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getDaysToProjectDeadline() {
        return daysToProjectDeadline;
    }

    public void setDaysToProjectDeadline(int daysToProjectDeadline) {
        this.daysToProjectDeadline = daysToProjectDeadline;
    }

    public ProjectSnapshot getProject() {
        return project;
    }

    public void setProject(ProjectSnapshot project) {
        this.project = project;
    }
}