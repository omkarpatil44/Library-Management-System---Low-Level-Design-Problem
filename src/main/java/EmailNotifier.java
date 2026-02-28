import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EmailNotifier implements LibraryObserver {
    private static final Logger logger = LoggerFactory.getLogger(EmailNotifier.class);
    
    @Override
    public void update(String event, String message) {
        logger.info("EMAIL NOTIFICATION - Event: {}, Message: {}", event, message);
        System.out.println("[EMAIL] " + event + ": " + message);
    }
}
