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

/**
 * Controller to administer GraphQL queries and mutations for tasks.
 *
 * @author Yasir Al Muhib
 */
@Controller
public class TaskGraphQLController {

    private final TaskRepository repo;

    /**
     * Constructor for the GraphQL task controller.
     *
     * @param repo Task repository
     */
    public TaskGraphQLController(TaskRepository repo) {
        this.repo = repo;
    }

    /**
     * Retrieves all tasks from the database.
     *
     * @return List of all tasks
     */
    @QueryMapping
    public List<Task> tasks() {
        List<Task> all = new ArrayList<>();
        repo.findAll().forEach(all::add);
        return all;
    }

    /**
     * Retrieves a task using its ID.
     *
     * @param id ID of the task
     * @return Matching task or null if not found
     */
    @QueryMapping
    public Task taskById(@Argument Integer id) {
        Optional<Task> opt = repo.findById(id);
        return opt.orElse(null);
    }

    /**
     * Retrieves tasks matching the specified category.
     *
     * @param category Category to search for
     * @return List of matching tasks
     */
    @QueryMapping
    public List<Task> findByCategory(@Argument String category) {
        return repo.findByCategoryContainingIgnoreCase(category);
    }

    /**
     * Retrieves tasks matching the specified priority.
     *
     * @param priority Priority to search for
     * @return List of matching tasks
     */
    @QueryMapping
    public List<Task> findByPriority(@Argument String priority) {
        return repo.findByPriorityContainingIgnoreCase(priority);
    }

    /**
     * Creates a new task and calculates its priority score.
     *
     * @param input Input containing the new task information
     * @return Saved task
     */
    @MutationMapping
    public Task createTask(@Argument TaskInput input) {
        Task entity = input.toEntity();
        entity.setPriorityScore(TaskBO.calculatePriorityScore(entity));
        return repo.save(entity);
    }

    /**
     * Updates a task and recalculates its priority score.
     *
     * @param id ID of the task to be updated
     * @param input Input containing the updated task information
     * @return Saved task
     */
    @MutationMapping
    public Task updateTask(@Argument Integer id, @Argument TaskInput input) {
        Task entity = input.toEntity();
        entity.setId(id);
        entity.setPriorityScore(TaskBO.calculatePriorityScore(entity));
        return repo.save(entity);
    }

    /**
     * Deletes a task using its ID.
     *
     * @param id ID of the task to be deleted
     * @return true if deleted successfully, otherwise false
     */
    @MutationMapping
    public Boolean deleteTask(@Argument Integer id) {
        if (!repo.existsById(id)) {
            return false;
        }
        repo.deleteById(id);
        return true;
    }
}