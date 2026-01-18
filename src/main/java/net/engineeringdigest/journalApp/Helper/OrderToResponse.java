package net.engineeringdigest.journalApp.Helper;

import net.engineeringdigest.journalApp.DTO.OrderResponseDTO;
import net.engineeringdigest.journalApp.entity.Order;
import org.springframework.stereotype.Component;

import java.util.concurrent.atomic.AtomicLong;

@Component
public class OrderToResponse {
    private static final AtomicLong ID_GEN = new AtomicLong(1);
    public OrderResponseDTO inputObject(Order order)
    {
        OrderResponseDTO response = new OrderResponseDTO();
        response.setOrderId(order.getId());
        response.setPrice(order.getPrice());
        response.setQuantity(order.getQuantity());
        response.setType(order.getType());
        response.setTimestamp(order.getTimestamp());
        response.setStatus("NEW");

        return response;
    }
}
