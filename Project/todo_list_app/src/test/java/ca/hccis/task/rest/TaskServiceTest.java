package ca.hccis.task.rest;

import ca.hccis.task.jpa.entity.Task;
import ca.hccis.task.repositories.TaskRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    private TaskRepository repo;

    @InjectMocks
    private TaskService service;

    @Test
    void create_calculatesPriorityScoreAndReturnsSavedTask() {
        Task input = new Task();
        input.setTaskName("Complete Java Assignment");
        input.setDescription("Testing REST service");
        input.setDueDate("2026-12-10");
        input.setEstimatedTime(60);
        input.setStatus("Undone");
        input.setNotes("Unit testing");
        input.setCategory("School");
        input.setPriority("High");

        when(repo.save(any(Task.class))).thenAnswer(invocation -> {
            Task saved = invocation.getArgument(0);
            saved.setId(1);
            return saved;
        });

        ResponseEntity<Task> response = service.create(input);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().getId());
        assertEquals(180, response.getBody().getPriorityScore());
        assertEquals("Complete Java Assignment",
                response.getBody().getTaskName());

        ArgumentCaptor<Task> captor =
                ArgumentCaptor.forClass(Task.class);

        verify(repo).save(captor.capture());
        assertEquals(180, captor.getValue().getPriorityScore());
    }

    @Test
    void testGetTaskById() {
        Task task = new Task();
        task.setId(1);
        task.setTaskName("Complete Java Assignment");

        when(repo.findById(1))
                .thenReturn(Optional.of(task));

        ResponseEntity<Task> response = service.getById(1);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("Complete Java Assignment",
                response.getBody().getTaskName());
    }

    @Test
    void testGetTaskByIdNotFound() {
        when(repo.findById(999))
                .thenReturn(Optional.empty());

        ResponseEntity<Task> response = service.getById(999);

        assertEquals(HttpStatus.NO_CONTENT,
                response.getStatusCode());
        assertNull(response.getBody());
    }
}
