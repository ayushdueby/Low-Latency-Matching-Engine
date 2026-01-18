package net.engineeringdigest.journalApp.sevice;

import net.engineeringdigest.journalApp.entity.Trade;
import net.engineeringdigest.journalApp.repository.TradeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.concurrent.BlockingQueue;

@Component
public class TradeSaver implements Runnable {

    private final TradeRepository tradeRepository;
    private final BlockingQueue<Trade> tradeQueue;

    @Autowired
    public TradeSaver(TradeRepository tradeRepository,
                      BlockingQueue<Trade> tradeQueue) {
        this.tradeRepository = tradeRepository;
        this.tradeQueue = tradeQueue;
    }

    @Override
    public void run() {
        while (true) {
            try {
                Trade trade = tradeQueue.take();
                tradeRepository.save(trade);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
