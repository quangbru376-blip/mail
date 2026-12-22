package com.murach.utils;

import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

import java.util.Properties;

/**
 * Gui email qua Brevo SMTP relay (smtp-relay.brevo.com, cong 587 STARTTLS).
 * Dung Jakarta Mail (Tomcat 10.1).
 *
 * Bien moi truong can dat:
 *   BREVO_SMTP_LOGIN - gia tri o muc "Login" trong Settings > SMTP & API
 *   BREVO_SMTP_KEY   - SMTP key (khong phai API key)
 *
 * Luu y: tham so "from" phai la dia chi nguoi gui da xac minh trong Brevo,
 * khong duoc dung SMTP login lam "from".
 */
public class MailUtilGmail {

    public static void sendMail(String to, String from,
                                String subject, String body, boolean bodyIsHTML)
            throws MailSendException {

        String smtpLogin = System.getenv("BREVO_SMTP_LOGIN");
        String smtpKey = System.getenv("BREVO_SMTP_KEY");
        if (smtpLogin == null || smtpLogin.isBlank()
                || smtpKey == null || smtpKey.isBlank()) {
            throw new MailSendException(
                    "Thieu bien moi truong BREVO_SMTP_LOGIN / BREVO_SMTP_KEY");
        }

        // 1 - cau hinh session
        Properties props = new Properties();
        props.put("mail.transport.protocol", "smtp");
        props.put("mail.smtp.host", "smtp-relay.brevo.com");
        props.put("mail.smtp.port", "2525");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        // dat timeout de khong treo neu cong bi chan
        props.put("mail.smtp.connectiontimeout", "10000");
        props.put("mail.smtp.timeout", "10000");
        props.put("mail.smtp.writetimeout", "10000");

        // getInstance (khong dung getDefaultInstance) de doi cau hinh
        // khong bi giu lai tu lan truoc
        Session session = Session.getInstance(props);

        Transport transport = null;
        try {
            // 2 - tao thong diep
            MimeMessage message = new MimeMessage(session);
            message.setSubject(subject, "UTF-8");
            if (bodyIsHTML) {
                message.setContent(body, "text/html; charset=UTF-8");
            } else {
                message.setText(body, "UTF-8");
            }

            // 3 - dia chi
            message.setFrom(new InternetAddress(from));
            message.setRecipient(Message.RecipientType.TO,
                    new InternetAddress(to));

            // 4 - gui (can dang nhap nen dung Transport.connect)
            transport = session.getTransport("smtp");
            transport.connect(smtpLogin, smtpKey);
            transport.sendMessage(message, message.getAllRecipients());
        } catch (MessagingException e) {
            throw new MailSendException(
                    "Loi gui mail qua Brevo SMTP: " + e.getMessage(), e);
        } finally {
            if (transport != null) {
                try {
                    transport.close();
                } catch (MessagingException ignored) {
                    // khong can xu ly
                }
            }
        }
    }
}