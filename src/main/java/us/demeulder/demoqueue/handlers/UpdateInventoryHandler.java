package us.demeulder.demoqueue.handlers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class UpdateInventoryHandler implements us.demeulder.psqlqueue.TaskHandler {

    private static final Logger logger = LoggerFactory.getLogger(UpdateInventoryHandler.class);

    @Override
    public String getTaskType() {
        return "update-inventory";
    }

    @Override
    public void handle(String payload) {
        logger.info("Updating inventory for payload: {}", payload);
    }
    
}
