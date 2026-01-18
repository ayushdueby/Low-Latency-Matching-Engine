package net.engineeringdigest.journalApp.Validations;

import org.springframework.stereotype.Component;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Component
public class RiskValidations {

    private static final int MAX_ORDERS_PER_SECOND = 100;

    private final ConcurrentHashMap<String, AtomicInteger> counters = new ConcurrentHashMap<>();
    private volatile long currentSecond = System.currentTimeMillis() / 1000;

    public boolean validate(String userId) {
        long now = System.currentTimeMillis() / 1000;

        if (now != currentSecond) {
            counters.clear();           // new time window
            currentSecond = now;
        }

        counters.putIfAbsent(userId, new AtomicInteger(0));
        return counters.get(userId).incrementAndGet() <= MAX_ORDERS_PER_SECOND;
    }
}
