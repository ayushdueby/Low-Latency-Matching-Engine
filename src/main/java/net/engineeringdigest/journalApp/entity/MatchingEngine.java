package net.engineeringdigest.journalApp.entity;

import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@Data
public class MatchingEngine implements Runnable {

    private final OrderBook orderBook;
    private final Metrics metrics = new Metrics();

    @Autowired
    public MatchingEngine(OrderBook orderBook) {
        this.orderBook = orderBook;
    }

    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()) {
            try {
                orderBook.matchOrders(metrics);   // hot path
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
