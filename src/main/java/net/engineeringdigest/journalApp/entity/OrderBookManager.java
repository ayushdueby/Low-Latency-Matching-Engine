package net.engineeringdigest.journalApp.entity;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;


@Component
public class OrderBookManager {
    private final ConcurrentHashMap<String, OrderBook> books = new ConcurrentHashMap<>();
    private final BlockingQueue<Trade> tradeQueue;
    private final BlockingQueue<User> userQueue;

    @Autowired
    public OrderBookManager(BlockingQueue<Trade> tradeQueue,
                            BlockingQueue<User> userQueue) {
        this.tradeQueue = tradeQueue;
        this.userQueue = userQueue;
    }

    public OrderBook getBook(String symbol) {
        return books.computeIfAbsent(symbol,
                s -> new OrderBook(tradeQueue, userQueue));
    }
}

