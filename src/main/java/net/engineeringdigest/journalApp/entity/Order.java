package net.engineeringdigest.journalApp.entity;

import lombok.Data;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;

@Data
public class Order {
    private long id;
    private String userId;
    private String symbol;   // e.g. "BTC-INR"
    private double price;
    private int quantity;
    private OrderType type;
    private OrderStatus orderStatus;
    private long timestamp;
}

