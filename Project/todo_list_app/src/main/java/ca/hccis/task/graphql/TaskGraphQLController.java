package ca.hccis.task.graphql;

import ca.hccis.task.jpa.entity.Task;
import ca.hccis.task.repositories.TaskRepository;
import ca.hccis.task.bo.TaskBO;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
public class TaskGraphQLController {

    private final TaskRepository repo;

    public TaskGraphQLController(TaskRepository repo) {
        this.repo = repo;
    }

    @QueryMapping
    public List<Task> tasks() {
        List<Task> all = new ArrayList<>();
        repo.findAll().forEach(all::add);
        return all;
    }

    @QueryMapping
    public Task taskById(@Argument Integer id) {
        Optional<Task> opt = repo.findById(id);
        return opt.orElse(null);
    }

    @QueryMapping
    public List<Task> findByCategory(@Argument String category) {
        return repo.findByCategoryContainingIgnoreCase(category);
    }

    @QueryMapping
    public List<Task> findByPriority(@Argument String priority) {
        return repo.findByPriorityContainingIgnoreCase(priority);
    }

    @MutationMapping
    public Task createTask(@Argument TaskInput input) {
        Task entity = input.toEntity();
        entity.setPriorityScore(TaskBO.calculatePriorityScore(entity));
        return repo.save(entity);
    }

    @MutationMapping
    public Task updateTask(@Argument Integer id, @Argument TaskInput input) {
        Task entity = input.toEntity();
        entity.setId(id);
        entity.setPriorityScore(TaskBO.calculatePriorityScore(entity));
        return repo.save(entity);
    }

    @MutationMapping
    public Boolean deleteTask(@Argument Integer id) {
        if (!repo.existsById(id)) {
            return false;
        }
        repo.deleteById(id);
        return true;
    }
}

