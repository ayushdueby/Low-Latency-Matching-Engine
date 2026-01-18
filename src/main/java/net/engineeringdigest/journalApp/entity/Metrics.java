package net.engineeringdigest.journalApp.entity;

import lombok.Data;

import java.util.concurrent.atomic.AtomicLong;
@Data
public class Metrics {
    private final AtomicLong totalLatency = new AtomicLong(0);
    private final AtomicLong tradeCount = new AtomicLong(0);
    private final long startTime = System.currentTimeMillis();

    public void recordTrade(long latency) {
        tradeCount.incrementAndGet();
        totalLatency.addAndGet(latency);
    }

    public double getAverageLatency() {
        long count = tradeCount.get();
        return count == 0 ? 0 : (double) totalLatency.get() / count;
    }

    public double getTPS() {
        long elapsedMillis = System.currentTimeMillis() - startTime;
        return elapsedMillis == 0 ? 0 : (tradeCount.get() * 1000.0) / elapsedMillis;
    }

    public long getTradeCount() {
        return tradeCount.get();
    }
}
