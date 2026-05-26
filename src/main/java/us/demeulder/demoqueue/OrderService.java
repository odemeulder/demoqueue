package us.demeulder.demoqueue;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import us.demeulder.psqlqueue.TaskQueueService;

@Component
public class OrderService {

    @Autowired
    TaskQueueService queueService;
    
    public void processOrder(Order order) {

        queueService.publishEvent("Order 123", "order.process", 3);
        // Logic to process the order
        System.out.println("Processing order: 12345" );
    }

}
