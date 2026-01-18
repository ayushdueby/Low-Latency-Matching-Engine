package net.engineeringdigest.journalApp.Validations;

import net.engineeringdigest.journalApp.DTO.OrderRequestDTO;
import org.springframework.stereotype.Component;

@Component
public class OrderValidations {

    private static final int MAX_QTY = 1_000_000;      // risk limit
    private static final double MAX_PRICE = 1_000_000; // sanity limit
    private static final double TICK_SIZE = 0.01;      // price step

    public boolean validate(OrderRequestDTO order) {

        // Basic checks
        if (order.getQuantity() <= 0) return false;
        if (order.getPrice() <= 0) return false;

        // NaN / Infinity protection
        if (Double.isNaN(order.getPrice()) || Double.isInfinite(order.getPrice()))
            return false;

        // Max quantity risk check
        if (order.getQuantity() > MAX_QTY)
            return false;

        // Max price sanity check
        if (order.getPrice() > MAX_PRICE)
            return false;

        // Tick size validation (exchange rule)
        double remainder = order.getPrice() % TICK_SIZE;
        if (remainder != 0)
            return false;

        return true; // order is safe to enter matching engine
    }
}
