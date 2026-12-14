package ca.hccis.task.bo;

import ca.hccis.task.jpa.entity.Task;

import java.util.ArrayList;

public class TaskValidationBO {

    /**
     * Validates the business rules for a task.
     *
     * @param task Task to be validated
     * @return List of business validation errors
     * @author Yasir Al Muhib
     */
    public static ArrayList<String> validate(Task task) {

        ArrayList<String> errors = new ArrayList<>();

        if ("Undone".equalsIgnoreCase(task.getStatus())
                && task.getEstimatedTime() != null
                && task.getEstimatedTime() == 0) {

            errors.add("Estimated time must be greater than zero for unfinished tasks");
        }

        return errors;
    }
}
