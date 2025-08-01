package APIactivities;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;

import java.io.File;
import java.io.IOException;

public class ApiUtils {

    /**
     * @ Developed by Harish Polineni
     */
    public static void saveGetResponseToFolder(String url, String folderPath) {
        try {
            // Send GET request
            Response response = RestAssured
                    .given()
                    .baseUri(url)
                    .when()
                    .get();

            System.out.println("Status Code: " + response.getStatusCode());

            // Convert response to pretty JSON
            ObjectMapper mapper = new ObjectMapper();
            Object json = mapper.readValue(response.getBody().asString(), Object.class);
            ObjectWriter writer = mapper.writerWithDefaultPrettyPrinter();

            // Create directory if it doesn't exist
            File directory = new File(folderPath);
            if (!directory.exists()) {
                boolean created = directory.mkdirs();
                if (created) {
                    System.out.println("📁 Created folder: " + directory.getAbsolutePath());
                }
            }

            // Define full path to response.json
            File outputFile = new File(directory, "response.json");

            // Write the response to response.json
            writer.writeValue(outputFile, json);

            System.out.println("✅ Response saved to: " + outputFile.getAbsolutePath());

        } catch (IOException e) {
            System.err.println("❌ Failed to save response: " + e.getMessage());
        }
    }
    public static void savePostResponseToFolder(String url, String body, String folderPath) {
        try {
            // Send POST request with body
            Response response = RestAssured
                    .given()
                    .baseUri(url)
                    .header("Content-Type", "application/json")  // Assuming it's a JSON API
                    .body(body)  // POST request body
                    .when()
                    .post();

            System.out.println("Status Code: " + response.getStatusCode());

            // Convert response to pretty JSON
            ObjectMapper mapper = new ObjectMapper();
            Object json = mapper.readValue(response.getBody().asString(), Object.class);
            ObjectWriter writer = mapper.writerWithDefaultPrettyPrinter();

            // Create directory if it doesn't exist
            File directory = new File(folderPath);
            if (!directory.exists()) {
                boolean created = directory.mkdirs();
                if (created) {
                    System.out.println("📁 Created folder: " + directory.getAbsolutePath());
                }
            }

            // Define full path to response.json
            File outputFile = new File(directory, "response.json");

            // Write the response to response.json
            writer.writeValue(outputFile, json);

            System.out.println("✅ Response saved to: " + outputFile.getAbsolutePath());

        } catch (IOException e) {
            System.err.println("❌ Failed to save response: " + e.getMessage());
        }
    }
}

