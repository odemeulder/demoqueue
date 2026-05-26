package us.demeulder.demoqueue.handlers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import us.demeulder.psqlqueue.TaskHandler;
import us.demeulder.psqlqueue.TaskQueueService;

@Component
public class OrderPlacedHandler implements TaskHandler {

    @Autowired
    TaskQueueService queueService;

    @Override
    public String getTaskType() {
        return "order.process";
    }

    @Override
    public void handle(String payload) {
        queueService.publishEvent(payload, "send-email", 3);
        queueService.publishEvent(payload, "update-inventory", 3);
    }
    
}
