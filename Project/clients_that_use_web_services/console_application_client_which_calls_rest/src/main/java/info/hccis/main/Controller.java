package info.hccis.main;

import com.google.gson.Gson;
import info.hccis.model.jpa.Task;
import info.hccis.student.util.CisUtility;
import info.hccis.student.util.UtilityRest;
import org.json.JSONArray;

import java.util.HashMap;

/**
 * Main controller for the To-Do List REST console application.
 * Based on the instructor's console application.
 *
 * @author Yasir Al Muhib
 * @since 20261203
 */
public class Controller {

    final public static String MENU = "\nMain Menu \nA) Add\n"
            + "U) Update\n"
            + "V) View\n"
            + "D) Delete\n"
            + "X) eXit";

    private static final String URL_STRING =
            "http://localhost:8080/api/TaskService/v1/tasks";

    public static void main(String[] args) {

        boolean endProgram = false;

        do {

            String choice = CisUtility.getInputString(MENU);

            Task task;
            String url;

            switch (choice.toUpperCase()) {

                case "A":

                    task = create();

                    url = URL_STRING;

                    System.out.println("Url=" + url);

                    Task taskTemp = (Task) UtilityRest.addUsingRest(
                            url, task);

                    if (taskTemp != null) {
                        System.out.println("Added new entity:"
                                + taskTemp.toString());
                    }

                    break;

                case "U":

                    task = update();

                    if (task != null) {

                        url = URL_STRING + "/" + task.getId();

                        System.out.println("Url=" + url);

                        task = UtilityRest.updateUsingRest(url, task);

                        if (task != null) {
                            task.display();
                        }
                    }

                    break;

                case "D":

                    int id = CisUtility.getInputInt(
                            "Enter id to delete");

                    UtilityRest.deleteUsingRest(URL_STRING, id);

                    break;

                case "V":

                    view(false);

                    break;

                case "X":

                    endProgram = true;

                    break;

                default:

                    System.out.println("INVALID OPTION");
            }

        } while (!endProgram);
    }

    /**
     * Create a task by asking the user for input.
     *
     * @return Task object
     */
    public static Task create() {

        Task task = new Task();

        task.getInformation();

        return task;
    }

    /**
     * Update a task by asking the user for input.
     *
     * @return Updated Task object
     */
    public static Task update() {

        System.out.println("Here are the tasks");

        HashMap<Integer, Task> map = view(true);

        int idToUpdate = CisUtility.getInputInt("Which id?");

        Task task = map.get(idToUpdate);

        if (task == null) {

            System.out.println("Task not found");

            return null;
        }

        task.getInformation();

        return task;
    }

    /**
     * Retrieve and display tasks from the REST web service.
     *
     * @param condensed Display a condensed task list
     * @return HashMap containing tasks
     */
    public static HashMap<Integer, Task> view(boolean condensed) {

        String jsonReturned =
                UtilityRest.getJsonFromRest(URL_STRING);

        // Store the tasks returned from the REST web service
        HashMap<Integer, Task> tasksMap = new HashMap<>();

        if (jsonReturned != null && !jsonReturned.isEmpty()) {

            JSONArray jsonArray = new JSONArray(jsonReturned);

            System.out.println("Here are the tasks");

            Gson gson = new Gson();

            // Loop through each JSON object in the array
            for (int currentIndex = 0;
                 currentIndex < jsonArray.length();
                 currentIndex++) {

                Task current = gson.fromJson(
                        jsonArray.getJSONObject(currentIndex).toString(),
                        Task.class);

                tasksMap.put(current.getId(), current);

                if (condensed) {

                    System.out.println(
                            current.getId() + " "
                                    + current.getTaskName()
                                    + " - Due: "
                                    + current.getDueDate());

                } else {

                    System.out.println(current.toString());
                }
            }
        }

        return tasksMap;
    }
}
