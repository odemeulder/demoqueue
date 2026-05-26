package us.demeulder.demoqueue;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {
    
    @Autowired
    OrderService orderService;

    @PostMapping("/placeOrder")
    public String placeOrder(Order order) {
        // Logic to place an order
        orderService.processOrder(order);
        return "Order placed successfully!";
    }

}
