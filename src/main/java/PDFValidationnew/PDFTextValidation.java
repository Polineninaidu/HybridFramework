package PDFValidationnew;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

import java.io.File;
import java.io.IOException;

public class PDFTextValidation {

    public static boolean isTextPresentInPDF(String pdfFilePath, String expectedText) {
        try (PDDocument document = PDDocument.load(new File(pdfFilePath))) {
            PDFTextStripper pdfStripper = new PDFTextStripper();
            String pdfText = pdfStripper.getText(document);
            return pdfText.contains(expectedText);
        } catch (IOException e) {
           // System.out.println(e.printStackTrace());
            e.printStackTrace();
            return false;
        }
    }
    public static void validateTextInPDF(String filePath, String expectedText) {
        try (PDDocument document = PDDocument.load(new File(filePath))) {
            PDFTextStripper stripper = new PDFTextStripper();
            String pdfText = stripper.getText(document);

            if (pdfText.contains(expectedText)) {
                System.out.println("✅ PDF validation passed. Found expected text: " + expectedText);
            } else {
                System.out.println("❌ PDF validation failed. Text not found: " + expectedText);
                //("Expected text not found in PDF: " + expectedText);
            }

        } catch (IOException e) {
            System.out.println("❌ Error reading PDF file: " + e.getMessage());
            //Assert.fail("Exception while reading PDF: " + e.getMessage());
        }
    }
}
