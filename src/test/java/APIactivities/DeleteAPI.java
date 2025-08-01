package APIactivities;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;

import java.io.File;
import java.io.IOException;

public class DeleteAPI{

    // Existing methods...

    /**
     * @Developed by harish
     * Sends a DELETE request and saves the response as response.json inside the provided folder path.
     * @param url The DELETE endpoint
     * @param folderPath Folder path like "src/test/resources/APIresponse"
     */
    public static void saveDeleteResponseToFolder(String url, String folderPath) {
        try {
            // 1. Send DELETE request
            Response response = RestAssured
                    .given()
                    .baseUri(url)
                    .when()
                    .delete();

            System.out.println("Status Code: " + response.getStatusCode());

            // 2. Parse response body (may be empty)
            String responseBody = response.getBody().asString();
            ObjectMapper mapper = new ObjectMapper();
            ObjectWriter writer = mapper.writerWithDefaultPrettyPrinter();

            Object json;
            if (responseBody == null || responseBody.trim().isEmpty()) {
                // If no content, write a message
                json = mapper.createObjectNode().put("message", "No response body from DELETE request");
            } else {
                json = mapper.readValue(responseBody, Object.class);
            }

            // 3. Create directory if it doesn't exist
            File directory = new File(folderPath);
            if (!directory.exists()) {
                boolean created = directory.mkdirs();
                if (created) {
                    System.out.println("📁 Created folder: " + directory.getAbsolutePath());
                }
            }

            // 4. Save to response.json
            File outputFile = new File(directory, "response.json");
            writer.writeValue(outputFile, json);

            System.out.println("✅ DELETE response saved to: " + outputFile.getAbsolutePath());

        } catch (IOException e) {
            System.err.println("❌ Error saving DELETE response: " + e.getMessage());
        }
    }
}
