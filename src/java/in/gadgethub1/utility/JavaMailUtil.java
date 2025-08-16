
package in.gadgethub1.utility;

import java.util.Properties;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;


public class JavaMailUtil {

    private static Properties properties;

    static {

        System.out.println("Preparing to send Mail");
        properties = new Properties();
        String host = "smtp.gmail.com";
        properties.put("mail.smtp.host", host);
        properties.put("mail.transport.protocol", "smtp");
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.starttls.enable", "true");
        properties.put("mail.smtp.port", "587");

    }

    protected static void sendMail(String recipient, String subject, String htmlTextMessage) throws MessagingException {
        in.gadgethub1.utility.MyAuthenticator myAuth = new in.gadgethub1.utility.MyAuthenticator(AppInfo.appEmail, AppInfo.appPassword);
        Session session = Session.getInstance(properties, myAuth);
        try {

            Message message = new MimeMessage(session);
            message.setRecipients(
                    Message.RecipientType.TO,
                    InternetAddress.parse(recipient)
            );
            message.setSubject(subject);
            //message.setText("Good Morning!!");
            message.setContent(htmlTextMessage, "text/html");

            Transport.send(message);

            System.out.println("Mail Sent Successfully!");

        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }
}