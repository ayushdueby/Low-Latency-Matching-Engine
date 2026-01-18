package net.engineeringdigest.journalApp.entity;

import lombok.Data;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;

@Data
public class Trade {
    @Id
    private ObjectId id;

    private long buyOrderId;
    private long sellOrderId;
    private double price;
    private int quantity;
    private long timestamp;
    private long latency;
}
