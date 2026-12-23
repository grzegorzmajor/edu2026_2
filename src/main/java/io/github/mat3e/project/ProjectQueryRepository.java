package io.github.mat3e.project;

import io.github.mat3e.project.dto.ProjectDto;
import org.springframework.data.repository.Repository;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface ProjectQueryRepository extends Repository<Project, Integer> {

    List<Project> findAll();

    List<ProjectDto> findBy();

    long count();
}
