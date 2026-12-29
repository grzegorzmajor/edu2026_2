package io.github.mat3e.project;

import org.springframework.data.repository.Repository;

import java.util.Optional;

interface SqlProjectRepository extends Repository<ProjectSnapshot, Integer> {
    ProjectSnapshot save(ProjectSnapshot entity);

    Optional<ProjectSnapshot> findById(Integer id);
}

interface SqlProjectQueryRepository extends ProjectQueryRepository, Repository<ProjectSnapshot, Integer> {
}

@org.springframework.stereotype.Repository
class ProjectRepositoryImpl implements ProjectRepository {
    private final SqlProjectRepository repository;

    ProjectRepositoryImpl(final SqlProjectRepository repository) {
        this.repository = repository;
    }

    @Override
    public Project save(final Project entity) {
        return Project.restore(repository.save(entity.getSnapshot()));
    }

    @Override
    public Optional<Project> findById(final Integer id) {
        return repository.findById(id).map(Project::restore);
    }
}
