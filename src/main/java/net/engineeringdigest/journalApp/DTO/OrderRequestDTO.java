package net.engineeringdigest.journalApp.DTO;

import net.engineeringdigest.journalApp.entity.OrderType;
import lombok.Data;

@Data
public class OrderRequestDTO {
    private double price;
    private int quantity;
    private OrderType type;
}
