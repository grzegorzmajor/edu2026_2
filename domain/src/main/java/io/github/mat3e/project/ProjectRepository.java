package io.github.mat3e.project;

import java.util.Optional;

interface ProjectRepository {
    <S extends ProjectSnapshot> S save(S entity);

    Optional<ProjectSnapshot> findById(Integer id);
}
