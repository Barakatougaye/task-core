package sn.isi.l3gl.core.task_core.services;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sn.isi.l3gl.core.task_core.entities.Task;
import sn.isi.l3gl.core.task_core.repositories.TaskRepository;

import java.util.List;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    // Version 0.0.1-SNAPSHOT - seulement createTask
    public Task createTask(String title, String description) {
        Task task = new Task();
        task.setTitle(title);
        task.setDescription(description);
        task.setStatus(Task.TaskStatus.TODO);
        return taskRepository.save(task);
    }

    // Version 0.1.0-SNAPSHOT
    public List<Task> listTasks() {
        return taskRepository.findAll();
    }


    // Version 0.2.0-SNAPSHOT
    public Task updateStatus(Long id, Task.TaskStatus newStatus) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        task.setStatus(newStatus);
        return taskRepository.save(task);
    }


    // Version 0.3.0-SNAPSHOT
    public long countCompletedTasks() {
        return taskRepository.countByStatus(Task.TaskStatus.DONE);
    }

}
