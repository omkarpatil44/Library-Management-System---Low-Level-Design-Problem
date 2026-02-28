import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SMSNotifier implements LibraryObserver {
    private static final Logger logger = LoggerFactory.getLogger(SMSNotifier.class);
    
    @Override
    public void update(String event, String message) {
        logger.info("SMS NOTIFICATION - Event: {}, Message: {}", event, message);
        System.out.println("[SMS] " + event + ": " + message);
    }
}
