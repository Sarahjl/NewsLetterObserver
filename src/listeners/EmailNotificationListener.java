package listeners;

import java.io.File;

public class EmailNotificationListener implements EventListener {
    private String email;

    public EmailNotificationListener(String email) {
        this.email = email;
    }

    @Override
    public void update(String eventType, File file) {
        System.out.println("Enviando email para " + email + ": alguém utilizou a operacao de " + eventType + " no arquivo: " + file.getName());
    }
}