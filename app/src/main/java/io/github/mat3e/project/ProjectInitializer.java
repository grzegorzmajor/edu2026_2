package io.github.mat3e.project;

class ProjectInitializer {
    private final ProjectRepository projectRepository;
    private final ProjectQueryRepository projectQueryRepository;

    ProjectInitializer(final ProjectRepository projectRepository, final ProjectQueryRepository projectQueryRepository) {
        this.projectRepository = projectRepository;
        this.projectQueryRepository = projectQueryRepository;
    }

    void init() {
        if (projectQueryRepository.count() == 0) {
            var project = new ProjectSnapshot();
            project.setName("Example project");
            project.addStep(new ProjectStepSnapshot("First", -3, project));
            project.addStep(new ProjectStepSnapshot("Second", -2, project));
            project.addStep(new ProjectStepSnapshot("Third", 0, project));
            projectRepository.save(project);
        }
    }
}
