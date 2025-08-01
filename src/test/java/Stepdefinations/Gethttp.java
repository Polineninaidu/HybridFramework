package Stepdefinations;

import APIactivities.ApiUtils;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class Gethttp {
    @Given("Sent Get request to server")
    public void Apirest() throws Exception {
      ApiUtils.saveGetResponseToFolder("https://api.restful-api.dev/objects", "src/test/resources/APIresponse");

    }


}
