package net.engineeringdigest.journalApp.sevice;

import net.engineeringdigest.journalApp.DTO.OrderRequestDTO;
import net.engineeringdigest.journalApp.DTO.OrderResponseDTO;
import net.engineeringdigest.journalApp.Helper.OrderToResponse;
import net.engineeringdigest.journalApp.Validations.OrderValidations;
import net.engineeringdigest.journalApp.entity.Order;
import net.engineeringdigest.journalApp.entity.OrderBook;
import net.engineeringdigest.journalApp.entity.OrderStatus;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.concurrent.atomic.AtomicLong;

@Component
public class OrderService {

    private static final AtomicLong ID_GEN = new AtomicLong(1);

    @Autowired
    private OrderBook orderBook;

    @Autowired
    private OrderToResponse orderToResponse;

    public OrderResponseDTO addOrder(OrderRequestDTO dto, String userId) {

        Order order = new Order();
        order.setId(ID_GEN.getAndIncrement());
        order.setUserId(userId);                  // ownership
        order.setPrice(dto.getPrice());
        order.setQuantity(dto.getQuantity());
        order.setType(dto.getType());
        order.setTimestamp(System.currentTimeMillis());
        order.setOrderStatus(OrderStatus.NEW);

        // HOT PATH: put into matching engine
        orderBook.addOrder(order);

        return orderToResponse.inputObject(order);
    }

    public boolean deleteOrder(long id) {
        return orderBook.deleteOrder(id);
    }
}


