package ca.hccis.task.bo;

import ca.hccis.task.jpa.entity.Task;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class TaskBOTest {

    @Test
    void calculatePriorityScore_highPriority() {
        Task task = new Task();
        task.setEstimatedTime(60);
        task.setPriority("High");

        int actual = TaskBO.calculatePriorityScore(task);

        Assertions.assertEquals(180, actual);
    }

    @Test
    void calculatePriorityScore_mediumPriority() {
        Task task = new Task();
        task.setEstimatedTime(60);
        task.setPriority("Medium");

        int actual = TaskBO.calculatePriorityScore(task);

        Assertions.assertEquals(120, actual);
    }


    @Test
    void calculatePriorityScore_zeroTimeReturnsZero() {
        Task task = new Task();
        task.setEstimatedTime(0);
        task.setPriority("High");

        int actual = TaskBO.calculatePriorityScore(task);

        Assertions.assertEquals(0, actual);
    }
}
