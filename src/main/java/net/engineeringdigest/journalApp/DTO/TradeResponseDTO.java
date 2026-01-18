package net.engineeringdigest.journalApp.DTO;

import lombok.Data;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;

@Data
public class TradeResponseDTO {
    @Id
    private ObjectId tradeId;

    private long buyOrderId;
    private long sellOrderId;
    private double price;
    private int quantity;
    private long timestamp;
}
