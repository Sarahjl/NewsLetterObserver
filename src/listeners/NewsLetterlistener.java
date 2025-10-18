package listeners;

import java.io.File;

public class NewsLetterlistener implements EventListener {
    private String email;

    public NewsLetterlistener(String email) {
        this.email = email;
    }

    @Override
    public void update(String eventType, File file) {
        System.out.println("Nova News Letter Publicada " + file.getName());
    }
}
