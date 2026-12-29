package io.github.mat3e.project;

import io.github.mat3e.project.dto.SimpleProject;
import io.github.mat3e.project.dto.SimpleProjectSnapshot;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import static java.util.function.Function.identity;
import static java.util.stream.Collectors.toMap;
import static java.util.stream.Collectors.toSet;

class Project {
    static Project restore(ProjectSnapshot snapshot) {
        return new Project(snapshot.getId(), snapshot.getName(), snapshot.getSteps());
    }

    private final int id;
    private final String name;
    private final Set<Step> steps = new HashSet<>();

    private Project(final int id, final String name, final Set<ProjectStepSnapshot> steps) {
        this.id = id;
        this.name = name;
        modifySteps(steps);
    }

    ProjectSnapshot getSnapshot() {
        return new ProjectSnapshot(id, name, steps.stream().map(Step::getSnapshot).collect(toSet()));
    }

    SimpleProject toSimpleProject() {
        return SimpleProject.restore(new SimpleProjectSnapshot(id, name));
    }

    void modifySteps(final Set<ProjectStepSnapshot> stepSnapshots) {
        Map<Integer, Step> existingSteps = steps.stream()
                .filter(step -> step.id != 0)
                .collect(toMap(step -> step.id, identity()));
        Set<Step> modifiedSteps = stepSnapshots.stream()
                .map(stepSnapshot -> {
                    Step existingStep = existingSteps.get(stepSnapshot.getId());
                    if (existingStep == null) {
                        return Step.restore(stepSnapshot);
                    }
                    existingStep.modify(stepSnapshot);
                    return existingStep;
                })
                .collect(toSet());
        steps.clear();
        steps.addAll(modifiedSteps);
    }

    static class Step {
        static Step restore(ProjectStepSnapshot snapshot) {
            return new Step(snapshot.getId(), snapshot.getDescription(), snapshot.getDaysToProjectDeadline());
        }

        private int id;
        private String description;
        private int daysToProjectDeadline;

        private Step(final int id, final String description, final int daysToProjectDeadline) {
            this.id = id;
            this.description = description;
            this.daysToProjectDeadline = daysToProjectDeadline;
        }

        ProjectStepSnapshot getSnapshot() {
            return new ProjectStepSnapshot(id, description, daysToProjectDeadline);
        }

        private void modify(ProjectStepSnapshot snapshot) {
            description = snapshot.getDescription();
            daysToProjectDeadline = snapshot.getDaysToProjectDeadline();
        }
    }
}
