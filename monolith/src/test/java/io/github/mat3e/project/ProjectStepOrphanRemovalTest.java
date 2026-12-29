package io.github.mat3e.project;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
class ProjectStepOrphanRemovalTest {
    @Autowired
    private ProjectRepository projectRepository;
    @Autowired
    private JdbcTemplate jdbcTemplate;
    @PersistenceContext
    private EntityManager entityManager;

    @Test
    void removesStepsDetachedFromProject() {
        Project project = projectRepository.save(Project.restore(new ProjectSnapshot(
                0,
                "Orphan removal test",
                Set.of(
                        new ProjectStepSnapshot(0, "Keep", 1),
                        new ProjectStepSnapshot(0, "Remove", 2)
                )
        )));
        ProjectSnapshot savedSnapshot = project.getSnapshot();
        int keptStepId = savedSnapshot.getSteps().stream()
                .filter(step -> step.getDescription().equals("Keep"))
                .findFirst()
                .orElseThrow(AssertionError::new)
                .getId();
        int removedStepId = savedSnapshot.getSteps().stream()
                .filter(step -> step.getDescription().equals("Remove"))
                .findFirst()
                .orElseThrow(AssertionError::new)
                .getId();

        Project updatedProject = projectRepository.save(Project.restore(new ProjectSnapshot(
                savedSnapshot.getId(),
                savedSnapshot.getName(),
                Set.of(
                        new ProjectStepSnapshot(keptStepId, "Updated", 3),
                        new ProjectStepSnapshot(0, "Added", 4)
                )
        )));
        entityManager.flush();

        ProjectSnapshot updatedSnapshot = updatedProject.getSnapshot();
        Integer removedStepCount = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM project_steps WHERE id = ?",
                Integer.class,
                removedStepId
        );
        assertThat(removedStepCount).isZero();
        assertThat(updatedSnapshot.getSteps()).hasSize(2);
        assertThat(updatedSnapshot.getSteps()).anySatisfy(step -> {
            assertThat(step.getId()).isEqualTo(keptStepId);
            assertThat(step.getDescription()).isEqualTo("Updated");
            assertThat(step.getDaysToProjectDeadline()).isEqualTo(3);
        });
        assertThat(updatedSnapshot.getSteps()).anySatisfy(step -> {
            assertThat(step.getId()).isNotZero();
            assertThat(step.getDescription()).isEqualTo("Added");
            assertThat(step.getDaysToProjectDeadline()).isEqualTo(4);
        });
    }
}