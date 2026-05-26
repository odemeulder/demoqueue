package us.demeulder.demoqueue.handlers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import us.demeulder.psqlqueue.TaskHandler;

@Component
public class SendEmailHandler implements TaskHandler {

    private static final Logger logger = LoggerFactory.getLogger(SendEmailHandler.class);

    @Override
    public String getTaskType() {
        return "send-email";
    }

    @Override
    public void handle(String payload) {
        logger.info("Sending email for payload: {}", payload);
    }
    
}
