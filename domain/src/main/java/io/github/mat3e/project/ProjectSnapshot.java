package io.github.mat3e.project;

import java.util.HashSet;
import java.util.Set;

public class ProjectSnapshot {
    private int id;
    private String name;
    private Set<ProjectStepSnapshot> steps = new HashSet<>();

    public ProjectSnapshot() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<ProjectStepSnapshot> getSteps() {
        return steps;
    }

    public void setSteps(Set<ProjectStepSnapshot> steps) {
        this.steps = steps;
    }

    void addStep(ProjectStepSnapshot step) {
        if (steps.contains(step)) {
            return;
        }
        steps.add(step);
        step.setProject(this);
    }

    void removeStep(ProjectStepSnapshot step) {
        if (!steps.contains(step)) {
            return;
        }
        steps.remove(step);
        step.setProject(null);
    }
}