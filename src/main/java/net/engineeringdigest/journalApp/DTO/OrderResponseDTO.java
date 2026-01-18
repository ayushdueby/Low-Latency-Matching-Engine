package net.engineeringdigest.journalApp.DTO;

import net.engineeringdigest.journalApp.entity.OrderType;
import lombok.Data;

@Data
public class OrderResponseDTO {
    private long orderId;
    private double price;
    private int quantity;
    private OrderType type;
    private long timestamp;
    private String status; // NEW, PARTIALLY_FILLED, FILLED, CANCELLED (future-ready)
}
