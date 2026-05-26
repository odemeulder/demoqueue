package us.demeulder.demoqueue;

import org.springframework.stereotype.Component;

@Component
public class OrderService {
    
    public void processOrder(Order order) {
        // Logic to process the order
        System.out.println("Processing order: 12345" );
    }

}
