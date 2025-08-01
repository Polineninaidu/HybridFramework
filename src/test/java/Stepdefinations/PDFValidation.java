package Stepdefinations;

import PDFValidationnew.PDFTextValidation;
import UtilsActivities.ConfigReader;
import io.cucumber.java.en.When;

public class PDFValidation {
    public static String PDFpath = "PDFDocuments/HareeshHarish_ApplicationForm.pdf";
    public static String ExpectedResult = "harshsrav@gmail.com";
    @When("User on PDF Validation")
    public void PDFValidation(){
        String PDFpath = ConfigReader.get("pdfpath.new");
        PDFTextValidation.validateTextInPDF(PDFpath, ExpectedResult);
    }
}
