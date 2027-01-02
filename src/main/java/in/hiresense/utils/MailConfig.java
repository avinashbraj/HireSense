package in.hiresense.utils;

import java.util.Properties;

import jakarta.mail.Session;

public class MailConfig {

    public static Session getSession() {
    	Properties prop = new Properties();
        prop.put("mail.smtp.host", env("MAIL_HOST", "smtp.gmail.com"));
        prop.put("mail.smtp.port", env("MAIL_PORT", "465"));
        prop.put("mail.smtp.auth", "true");
        prop.put("mail.smtp.socketFactory.port", env("MAIL_PORT", "465"));
        prop.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");

    	MyAuthenticator myAuth = new MyAuthenticator();
    	Session session = Session.getInstance(prop,myAuth);

        return session;
    }

    private static String env(String name, String fallback) {
        String value = System.getenv(name);
        return value == null || value.isBlank() ? fallback : value;
    }
}