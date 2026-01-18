package net.engineeringdigest.journalApp.entity;

import net.engineeringdigest.journalApp.DTO.OrderBookSnapshotDTO;
import net.engineeringdigest.journalApp.DTO.OrderResponseDTO;
import net.engineeringdigest.journalApp.Helper.OrderToResponse;
import net.engineeringdigest.journalApp.controller.TradePublisher;
import net.engineeringdigest.journalApp.sevice.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.aggregation.BooleanOperators;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

@Component
public class OrderBook {

    private final PriorityQueue<Order> buy;
    private final PriorityQueue<Order> sell;
    @Autowired
    private final BlockingQueue<Trade> tradeQueue;
    @Autowired
    private BlockingQueue<User> userQueue;
    private final ReentrantLock lock = new ReentrantLock();
    private final Condition newOrderArrived = lock.newCondition();
    @Autowired
    private TradePublisher tradePublisher;
    @Autowired
    private OrderToResponse orderToResponse;
    @Autowired
    private UserService userService;

    public OrderBook(BlockingQueue<Trade> tradeQueue, BlockingQueue<User> userQueue) {
        this.tradeQueue = tradeQueue;
        this.userQueue = userQueue;

        buy = new PriorityQueue<>((a, b) -> {
            if (b.getPrice() != a.getPrice())
                return Double.compare(b.getPrice(), a.getPrice());
            return Long.compare(a.getTimestamp(), b.getTimestamp());
        });

        sell = new PriorityQueue<>((a, b) -> {
            if (a.getPrice() != b.getPrice())
                return Double.compare(a.getPrice(), b.getPrice());
            return Long.compare(a.getTimestamp(), b.getTimestamp());
        });
    }

    public void addOrder(Order order) {
        lock.lock();
        try {
            if (order.getType() == OrderType.BUY) buy.add(order);
            else sell.add(order);
            newOrderArrived.signalAll();
        } finally {
            lock.unlock();
        }
    }

    public void matchOrders(Metrics metrics) throws InterruptedException {
        lock.lock();
        try {
            while (buy.isEmpty() || sell.isEmpty()) {
                newOrderArrived.await();
            }

            while (!buy.isEmpty() && !sell.isEmpty()
                    && buy.peek().getPrice() >= sell.peek().getPrice()) {

                Order b = buy.peek();
                Order s = sell.peek();

                b.setOrderStatus(OrderStatus.PARTIALLY_FILLED);
                s.setOrderStatus(OrderStatus.PARTIALLY_FILLED);

                int qty = Math.min(b.getQuantity(), s.getQuantity());

                b.setQuantity(b.getQuantity() - qty);
                s.setQuantity(s.getQuantity() - qty);

                if (b.getQuantity() == 0) {
                    buy.poll();
                    b.setOrderStatus(OrderStatus.FILLED);
                } else {
                    b.setOrderStatus(OrderStatus.PARTIALLY_FILLED);
                }
                if (s.getQuantity() == 0) {
                    sell.poll();
                    s.setOrderStatus(OrderStatus.FILLED);
                } else {
                    s.setOrderStatus(OrderStatus.FILLED);
                }
                User userBuy = userService.getUser(b.getUserId());
                User userSell = userService.getUser(s.getUserId());

                long tradeValue = (long) (qty * s.getPrice());

                userBuy.setReservedCash(userBuy.getReservedCash() - tradeValue);
                userSell.setCashBalance(userSell.getCashBalance() + tradeValue);

                userSell.getReservedHoldings().put("DEFAULT",
                        userSell.getReservedHoldings().get("DEFAULT") - qty);
                userBuy.getHoldings().put("DEFAULT",
                        userBuy.getHoldings().getOrDefault("DEFAULT", 0L) + qty);

                userQueue.offer(userBuy);
                userQueue.offer(userSell);


                long latency = System.currentTimeMillis() -
                        Math.max(b.getTimestamp(), s.getTimestamp());

                Trade trade = new Trade();
                trade.setBuyOrderId(b.getId());
                trade.setSellOrderId(s.getId());
                trade.setPrice(s.getPrice());
                trade.setQuantity(qty);
                trade.setTimestamp(System.currentTimeMillis());
                trade.setLatency(latency);

                metrics.recordTrade(latency);
                tradeQueue.offer(trade);
                tradePublisher.publishTrade(trade);
                System.out.println("MATCHED " + qty + " @ " + s.getPrice());
            }
        } finally {
            lock.unlock();
        }
    }

    public OrderBookSnapshotDTO getSnapshot(int depth) {
        lock.lock();
        try {
            List<OrderResponseDTO> bidList = new ArrayList<>();
            List<OrderResponseDTO> askList = new ArrayList<>();

            // Iterate without removing
            PriorityQueue<Order> buyCopy = new PriorityQueue<>(buy);
            PriorityQueue<Order> sellCopy = new PriorityQueue<>(sell);

            for (int i = 0; i < depth && !buyCopy.isEmpty(); i++) {
                bidList.add(orderToResponse.inputObject(buyCopy.poll()));
            }

            for (int i = 0; i < depth && !sellCopy.isEmpty(); i++) {
                askList.add(orderToResponse.inputObject(sellCopy.poll()));
            }


            OrderBookSnapshotDTO snapshot = new OrderBookSnapshotDTO();
            snapshot.setBids(bidList);
            snapshot.setAsks(askList);

            return snapshot;
        } finally {
            lock.unlock();
        }
    }

    public boolean deleteOrder(long id) {
        lock.lock();
        try {
            Order cancelled = null;

            for (Order o : buy) {
                if (o.getId() == id) {
                    cancelled = o;
                    buy.remove(o);
                    break;
                }
            }

            if (cancelled == null) {
                for (Order o : sell) {
                    if (o.getId() == id) {
                        cancelled = o;
                        sell.remove(o);
                        break;
                    }
                }
            }

            if (cancelled == null) return false;

            User user = userService.getUser(cancelled.getUserId());

            long remainingQty = cancelled.getQuantity();
            long value = (long) (remainingQty * cancelled.getPrice());

            if (cancelled.getType() == OrderType.BUY) {
                // release reserved cash
                user.setReservedCash(user.getReservedCash() - value);
                user.setCashBalance(user.getCashBalance() + value);
            } else {
                // release reserved asset
                user.getReservedHoldings().put("DEFAULT",
                        user.getReservedHoldings().get("DEFAULT") - remainingQty);
                user.getHoldings().put("DEFAULT",
                        user.getHoldings().getOrDefault("DEFAULT", 0L) + remainingQty);
            }

            userQueue.offer(user); // async persist
            return true;

        } finally {
            lock.unlock();
        }
    }


}
