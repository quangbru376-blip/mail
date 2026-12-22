package com.murach.utils;

/**
 * Loi khi gui email that bai (thay cho MessagingException cua JavaMail).
 */
public class MailSendException extends Exception {

    public MailSendException(String message) {
        super(message);
    }

    public MailSendException(String message, Throwable cause) {
        super(message, cause);
    }
}
