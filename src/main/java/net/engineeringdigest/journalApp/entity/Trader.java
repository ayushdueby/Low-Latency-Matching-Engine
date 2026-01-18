package net.engineeringdigest.journalApp.entity;

import net.engineeringdigest.journalApp.sevice.UserService;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Random;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicLong;

public class Trader implements Runnable {

    private static final AtomicLong ID_GEN = new AtomicLong(1);
    private final OrderBook orderBook;
    private final Random random = new Random();
    @Autowired private UserService userService;
    @Autowired private BlockingQueue<User> userQueue;

    public Trader(OrderBook orderBook) {
        this.orderBook = orderBook;
    }

    @Override
    public void run() {
        while (true) {
            Order order = new Order();
            order.setId((int) ID_GEN.getAndIncrement());
            order.setPrice(90 + random.nextInt(20));
            order.setQuantity(1 + random.nextInt(10));
            order.setType(random.nextBoolean() ? OrderType.BUY : OrderType.SELL);
            order.setTimestamp(System.currentTimeMillis());

            User user = userService.getUser(order.getUserId());

            if (order.getType() == OrderType.BUY) {
                long amount = (long)(order.getPrice() * order.getQuantity());
                user.setCashBalance(user.getCashBalance() - amount);
                user.setReservedCash(user.getReservedCash() + amount);
            }

            if (order.getType() == OrderType.SELL) {
                long qty = order.getQuantity();
                user.getHoldings().put("DEFAULT",
                        user.getHoldings().get("DEFAULT") - qty);
                user.getReservedHoldings().put("DEFAULT",
                        user.getReservedHoldings().get("DEFAULT") + qty);
            }

            userQueue.offer(user);   // async persist

            orderBook.addOrder(order);

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
