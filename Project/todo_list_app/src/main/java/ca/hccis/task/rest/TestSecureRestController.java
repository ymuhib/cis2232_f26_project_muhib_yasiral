package ca.hccis.task.rest;

import ca.hccis.task.jpa.entity.Task;
import ca.hccis.task.repositories.TaskRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * Controller to administer secure REST services for tasks
 * using OAuth authentication.
 *
 * @author Yasir Al Muhib
 */
@RestController
@RequestMapping("/apisecure/v1")
public class TestSecureRestController {

    private final TaskRepository taskRepository;

    public TestSecureRestController(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @GetMapping("/user-profile")
    @PreAuthorize("@securityHelper.hasAllowedEmail(authentication.principal)")
    public Map<String, Object> getUserProfile(@AuthenticationPrincipal Jwt jwt) {

        String googleId = jwt.getSubject();
        String email = jwt.getClaimAsString("email");
        String name = jwt.getClaimAsString("name");
        String picture = jwt.getClaimAsString("picture");

        return Map.of(
                "status", "Authenticated via Google!",
                "googleId", googleId,
                "email", email,
                "name", name,
                "avatar", picture
        );
    }

    /**
     * Retrieves all tasks using OAuth authentication.
     *  @return Response containing all tasks
     */
    @GetMapping("/tasks")
    @PreAuthorize("@securityHelper.hasAllowedEmail(authentication.principal)")
    public ResponseEntity<Iterable<Task>> getAllTasks() {

        Iterable<Task> tasks = taskRepository.findAll();

        return ResponseEntity.ok(tasks);
    }
}