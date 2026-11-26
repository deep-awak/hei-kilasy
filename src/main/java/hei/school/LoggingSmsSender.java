package hei.school;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component 
public class LoggingSmsSender {
    private static final Logger log = LoggerFactory.getLogger(LoggingSmsSender.class);

    public void send(String phoneNumber, String message){
        log.info("[SMS] {} : {}", phoneNumber, message);
    }
}
