package ca.hccis.task.rest;

import ca.hccis.task.bo.TaskBO;
import ca.hccis.task.jpa.entity.Task;
import ca.hccis.task.repositories.TaskRepository;
import com.google.gson.Gson;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.info.Info;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Service class for accessing tasks using REST.
 *
 * @author Yasir Al Muhib
 * @since 20261202
 */
@RestController
@OpenAPIDefinition(info =
@Info(title = "Task Service", version = "1",
        description = "Services to work with task data"))
@RequestMapping("/api/TaskService/v1/tasks")
public class TaskService {

    private final TaskRepository repo;

    @Autowired
    public TaskService(TaskRepository repo) {
        this.repo = repo;
    }

    @Operation(summary = "Service to get all the tasks")
    @GetMapping
    public ResponseEntity<List<Task>> getAll() {

        Iterable<Task> tasksIterable = repo.findAll();
        List<Task> tasks = new ArrayList<>();
        tasksIterable.forEach(tasks::add);

        if (tasks.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(tasks);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getById(@PathVariable Integer id) {

        Optional<Task> theTask = repo.findById(id);

        if (theTask.isPresent()) {
            Gson gson = new Gson();
            String taskJson = gson.toJson(theTask.get());

            System.out.println();
            System.out.println(taskJson);
            System.out.println();
        }

        return theTask
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.noContent().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {

        return repo.findById(id)
                .map(entity -> {
                    repo.delete(entity);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.noContent().build());
    }

    /**
     * Creates a task and calculates its priority score.
     *
     * @param obj Task to be created
     * @return Response containing the saved task or bad request
     *         if an error occurs while saving
     */
    @PostMapping
    public ResponseEntity<Task> create(
            @Valid @RequestBody Task obj) {

        obj.setPriorityScore(TaskBO.calculatePriorityScore(obj));

        if (obj.getId() != null && obj.getId().equals(0)) {
            obj.setId(null);
        }

        Task saved = null;
        try {
            saved = repo.save(obj);
        } catch (Exception e) {

            return ResponseEntity
                    .badRequest()
                    .build();
        }

        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Task> update(
            @PathVariable Integer id,
            @Valid @RequestBody Task obj) {

        obj.setId(id);
        obj.setPriorityScore(TaskBO.calculatePriorityScore(obj));

        return ResponseEntity.ok(repo.save(obj));
    }
}
