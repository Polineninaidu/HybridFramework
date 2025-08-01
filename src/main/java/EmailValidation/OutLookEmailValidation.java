package EmailValidation;
import jakarta.mail.*;
import jakarta.mail.search.SubjectTerm;


import java.io.IOException;
import java.util.Properties;

public class OutLookEmailValidation{

    public static boolean isEmailReceived(String outlookEmail, String password, String subjectKeyword, String fromAddress, int timeoutSeconds) {
        String host = "outlook.office365.com";
        String port = "993";

        try {
            Properties properties = new Properties();
            properties.put("mail.store.protocol", "imaps");
            properties.put("mail.imaps.host", host);
            properties.put("mail.imaps.port", port);
            properties.put("mail.imaps.ssl.enable", "true");

            Session session = Session.getInstance(properties);
            Store store = session.getStore("imaps");
            store.connect(host, outlookEmail, password);

            Folder inbox = store.getFolder("INBOX");
            inbox.open(Folder.READ_ONLY);

            int attempts = 0;
            boolean emailFound = false;

            while (attempts < timeoutSeconds / 5) {
                Message[] messages = inbox.search(new SubjectTerm(subjectKeyword));

                for (Message message : messages) {
                    Address[] froms = message.getFrom();
                    String fromEmail = froms[0].toString();

                    if (fromEmail.contains(fromAddress)) {
                        System.out.println("✅ Email found from: " + fromEmail);
                        emailFound = true;
                        break;
                    }
                }

                if (emailFound) break;

                Thread.sleep(5000); // wait for 5 seconds
                attempts++;
            }

            inbox.close(false);
            store.close();

            return emailFound;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    public static boolean isEmailWithSubjectReceived(
            String outlookEmail,
            String password,
            String expectedSubject,
            int timeoutSeconds
    ) {
        String host = "outlook.office365.com";
        String port = "993";

        try {
            Properties props = new Properties();
            props.put("mail.store.protocol", "imaps");
            props.put("mail.imaps.host", host);
            props.put("mail.imaps.port", port);
            props.put("mail.imaps.ssl.enable", "true");

            Session session = Session.getInstance(props);
            Store store = session.getStore("imaps");
            store.connect(host, outlookEmail, password);

            Folder inbox = store.getFolder("INBOX");
            inbox.open(Folder.READ_ONLY);

            int attempts = 0;
            boolean emailFound = false;

            while (attempts < timeoutSeconds / 5) {
                Message[] messages = inbox.search(new SubjectTerm(expectedSubject));

                for (Message message : messages) {
                    String subject = message.getSubject();
                    if (subject != null && subject.contains(expectedSubject)) {
                        System.out.println("✅ Email found with subject: " + subject);
                        emailFound = true;
                        break;
                    }
                }

                if (emailFound) break;

                Thread.sleep(5000); // Wait 5 seconds before checking again
                attempts++;
            }

            inbox.close(false);
            store.close();

            return emailFound;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    public static boolean isEmailBodyContainsText(
            String outlookEmail,
            String password,
            String expectedSubject,
            String expectedBodyText,
            int timeoutSeconds
    ) {
        String host = "outlook.office365.com";
        String port = "993";

        try {
            Properties props = new Properties();
            props.put("mail.store.protocol", "imaps");
            props.put("mail.imaps.host", host);
            props.put("mail.imaps.port", port);
            props.put("mail.imaps.ssl.enable", "true");

            Session session = Session.getInstance(props);
            Store store = session.getStore("imaps");
            store.connect(host, outlookEmail, password);

            Folder inbox = store.getFolder("INBOX");
            inbox.open(Folder.READ_ONLY);

            int attempts = 0;
            boolean bodyMatched = false;

            while (attempts < timeoutSeconds / 5) {
                Message[] messages = inbox.search(new SubjectTerm(expectedSubject));

                for (Message message : messages) {
                    String body = getTextFromMessage(message);
                    if (body != null && body.contains(expectedBodyText)) {
                        System.out.println("✅ Email body contains expected text.");
                        bodyMatched = true;
                        break;
                    }
                }

                if (bodyMatched) break;

                Thread.sleep(5000); // Wait 5 seconds before next attempt
                attempts++;
            }

            inbox.close(false);
            store.close();

            return bodyMatched;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Helper method to extract email body text
    private static String getTextFromMessage(Message message) throws MessagingException, IOException, IOException {
        if (message.isMimeType("text/plain")) {
            return message.getContent().toString();
        } else if (message.isMimeType("multipart/*")) {
            Multipart multipart = (Multipart) message.getContent();
            for (int i = 0; i < multipart.getCount(); i++) {
                BodyPart bodyPart = multipart.getBodyPart(i);
                if (bodyPart.isMimeType("text/plain")) {
                    return bodyPart.getContent().toString();
                }
            }
        }
        return null;
    }
}
