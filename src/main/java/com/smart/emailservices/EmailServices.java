package com.smart.emailservices;

import java.util.Properties;
import org.springframework.stereotype.Service;

import jakarta.mail.*;
import jakarta.mail.internet.*;



@Service
public class EmailServices {
 
    public void sendEmail(String to, String from,
                                        String subject, String message ) {
    	String appPassword = "aoiqkziwwgndjnzb"; // Your Gmail App Password
        String host = "smtp.gmail.com";

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", host);
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(from, appPassword);
            }
        });

        session.setDebug(true);

        try {
            MimeMessage mimeMessage = new MimeMessage(session);
            
            
            mimeMessage.setFrom(new InternetAddress(from));
            mimeMessage.setRecipient(Message.RecipientType.TO, new InternetAddress(to));
            mimeMessage.setSubject(subject);
            mimeMessage.setText(message);
            
            
           Transport.send(mimeMessage);
            System.out.println("✅ Email  sent successfully!");

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("❌ Failed to send email: " + e.getMessage());
        }
    }

}
