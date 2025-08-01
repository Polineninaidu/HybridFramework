package APIactivities;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;

import java.io.File;
import java.io.IOException;

public class PutAPI{

    // Existing methods...

    /**
     * @ Developed by harish
     * Sends a PUT request and saves the response as response.json inside the provided folder path.
     * @param url The PUT endpoint
     * @param body JSON body for the PUT request
     * @param folderPath Folder path like "src/test/resources/APIresponse"
     */
    public static void savePutResponseToFolder(String url, String body, String folderPath) {
        try {
            // 1. Send PUT request
            Response response = RestAssured
                    .given()
                    .baseUri(url)
                    .header("Content-Type", "application/json")
                    .body(body)
                    .when()
                    .put();

            System.out.println("Status Code: " + response.getStatusCode());

            // 2. Convert response to pretty JSON
            ObjectMapper mapper = new ObjectMapper();
            Object json = mapper.readValue(response.getBody().asString(), Object.class);
            ObjectWriter writer = mapper.writerWithDefaultPrettyPrinter();

            // 3. Create directory if needed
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

            System.out.println("✅ PUT response saved to: " + outputFile.getAbsolutePath());

        } catch (IOException e) {
            System.err.println("❌ Error saving PUT response: " + e.getMessage());
        }
    }
}
