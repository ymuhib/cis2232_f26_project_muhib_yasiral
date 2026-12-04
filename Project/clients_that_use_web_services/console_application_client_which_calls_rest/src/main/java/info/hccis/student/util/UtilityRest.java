package info.hccis.student.util;

import com.google.gson.Gson;
import info.hccis.model.jpa.Task;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.StandardCharsets;

/**
 * Utility class for accessing the Task REST web service.
 *
 */
public class UtilityRest {

    /**
     * This method will call the REST web service
     * and return the JSON.
     */
    public static String getJsonFromRest(String urlString) {

        String content = "";

        try {

            URL url = new URL(urlString);
            HttpURLConnection conn =
                    (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("GET");
            conn.setRequestProperty("Accept", "application/json");

            if (conn.getResponseCode() == 204) {
                System.out.println("No data found");
                conn.disconnect();
                return content;

            } else if (conn.getResponseCode() != 200) {

                System.out.println("Failed : HTTP error code : "
                        + conn.getResponseCode());

                conn.disconnect();
                return content;
            }

            BufferedReader br = new BufferedReader(
                    new InputStreamReader(
                            conn.getInputStream(),
                            StandardCharsets.UTF_8));

            String output;

            while ((output = br.readLine()) != null) {
                content += output;
            }

            br.close();
            conn.disconnect();

        } catch (MalformedURLException e) {
            e.printStackTrace();

        } catch (IOException e) {
            e.printStackTrace();
        }

        return content;
    }

    /**
     * This method will access the REST web service
     * to add a new task.
     */
    public static Object addUsingRest(String urlIn, Object objectIn) {

        Gson gson = new Gson();

        // Convert the object to a JSON string
        String temp = gson.toJson(objectIn);

        Object objectReturned = null;

        try {

            URL url = new URL(urlIn);

            HttpURLConnection conn =
                    (HttpURLConnection) url.openConnection();

            conn.setDoOutput(true);
            conn.setRequestMethod("POST");

            conn.setRequestProperty(
                    "Content-Type", "application/json;charset=utf-8");

            String input = temp;

            // Write the JSON to the output stream
            OutputStream os = conn.getOutputStream();

            os.write(input.getBytes(StandardCharsets.UTF_8));
            os.flush();
            os.close();

            if (conn.getResponseCode() != HttpURLConnection.HTTP_CREATED
                    && conn.getResponseCode() != HttpURLConnection.HTTP_OK) {

                System.out.println("Failed : HTTP error code : "
                        + conn.getResponseCode()
                        + " " + conn.getResponseMessage());

            } else {

                BufferedReader br = new BufferedReader(
                        new InputStreamReader(
                                conn.getInputStream(),
                                StandardCharsets.UTF_8));

                String output;
                String content = "";

                while ((output = br.readLine()) != null) {
                    content += output;
                }

                objectReturned = gson.fromJson(
                        content, objectIn.getClass());

                br.close();
            }

            conn.disconnect();

        } catch (MalformedURLException e) {
            e.printStackTrace();

        } catch (IOException e) {
            e.printStackTrace();
        }

        return objectReturned;
    }

    /**
     * This method will access the REST web service
     * to update an existing task.
     */
    public static Task updateUsingRest(String urlIn, Task task) {

        Gson gson = new Gson();

        // Convert the task to a JSON string
        String temp = gson.toJson(task);

        Task taskReturned = null;

        try {

            URL url = new URL(urlIn);

            HttpURLConnection conn =
                    (HttpURLConnection) url.openConnection();

            conn.setDoOutput(true);
            conn.setRequestMethod("PUT");

            conn.setRequestProperty(
                    "Content-Type", "application/json;charset=utf-8");

            String input = temp;

            // Write the JSON to the output stream
            OutputStream os = conn.getOutputStream();

            os.write(input.getBytes(StandardCharsets.UTF_8));
            os.flush();
            os.close();

            int responseCode = conn.getResponseCode();

            if (responseCode != HttpURLConnection.HTTP_CREATED
                    && responseCode != HttpURLConnection.HTTP_OK) {

                System.out.println("Failed : HTTP error code : "
                        + responseCode
                        + " " + conn.getResponseMessage());

            } else {

                BufferedReader br = new BufferedReader(
                        new InputStreamReader(
                                conn.getInputStream(),
                                StandardCharsets.UTF_8));

                String output;
                String content = "";

                while ((output = br.readLine()) != null) {
                    content += output;
                }

                taskReturned = gson.fromJson(content, Task.class);

                br.close();

                if (taskReturned != null) {
                    System.out.println("Success : Updated task ("
                            + taskReturned.getId() + ")\n");
                }
            }

            conn.disconnect();

        } catch (MalformedURLException e) {
            e.printStackTrace();

        } catch (IOException e) {
            e.printStackTrace();
        }

        return taskReturned;
    }

    /**
     * This method will access the REST web service
     * to delete a task.
     */
    public static void deleteUsingRest(String urlIn, int id) {

        try {

            URL url = new URL(urlIn + "/" + id);

            System.out.println(url);

            HttpURLConnection conn =
                    (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("DELETE");

            conn.setRequestProperty(
                    "Content-Type", "application/json;charset=utf-8");

            if (conn.getResponseCode() == 204) {

                System.out.println("Task not found");

            } else if (conn.getResponseCode() != HttpURLConnection.HTTP_OK) {

                System.out.println("Failed : HTTP error code : "
                        + conn.getResponseCode()
                        + " " + conn.getResponseMessage());

            } else {

                System.out.println("Success : Deleted task ("
                        + id + ")\n");
            }

            conn.disconnect();

        } catch (MalformedURLException e) {
            e.printStackTrace();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
