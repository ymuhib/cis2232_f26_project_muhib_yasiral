package ca.hccis.task.repositories;

import ca.hccis.task.jpa.entity.Task;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends CrudRepository<Task, Integer> {
    List<Task> findByCategoryContainingIgnoreCase(String category);

    List<Task> findByPriorityContainingIgnoreCase(String priority);

    List<Task> findByTaskNameContaining(String taskName);
}
