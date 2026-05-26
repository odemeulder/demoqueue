package us.demeulder.demoqueue;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import us.demeulder.psqlqueue.TaskQueueService;

@RestController
public class OrderController {
    
    @Autowired
    OrderService orderService;

    @Autowired
    TaskQueueService queueService;

    @PostMapping("/placeOrder")
    public String placeOrder(Order order) {
        // Logic to place an order
        orderService.processOrder(order);
        return "Order placed successfully!";
    }

}
