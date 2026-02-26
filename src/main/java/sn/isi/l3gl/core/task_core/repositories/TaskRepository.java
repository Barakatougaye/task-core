package sn.isi.l3gl.core.task_core.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.isi.l3gl.core.task_core.entities.Task;
import sn.isi.l3gl.core.task_core.entities.Task.TaskStatus;

public interface TaskRepository extends JpaRepository<Task, Long> {
    long countByStatus(TaskStatus status);
}
