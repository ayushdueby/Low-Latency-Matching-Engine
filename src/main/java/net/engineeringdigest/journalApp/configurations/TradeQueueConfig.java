package net.engineeringdigest.journalApp.configurations;

import net.engineeringdigest.journalApp.entity.Trade;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

@Configuration
public class TradeQueueConfig {

    @Bean
    public BlockingQueue<Trade> tradeQueue() {
        return new LinkedBlockingQueue<>();
    }
}
