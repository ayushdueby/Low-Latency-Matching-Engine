package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.DTO.OrderRequestDTO;
import net.engineeringdigest.journalApp.DTO.OrderResponseDTO;
import net.engineeringdigest.journalApp.Validations.BalanceValidations;
import net.engineeringdigest.journalApp.Validations.OrderValidations;
import net.engineeringdigest.journalApp.Validations.RiskValidations;
import net.engineeringdigest.journalApp.entity.Order;
import net.engineeringdigest.journalApp.entity.OrderBook;
import net.engineeringdigest.journalApp.sevice.OrderService;
import net.engineeringdigest.journalApp.sevice.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired private OrderService orderService;
    @Autowired private OrderValidations orderValidations;
    @Autowired private RiskValidations riskValidations;
    @Autowired private BalanceValidations balanceValidations;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/{userId}")
    public OrderResponseDTO placeOrder(@RequestBody OrderRequestDTO dto,
                                       @PathVariable String userId) {

        if (!orderValidations.validate(dto))
            throw new IllegalArgumentException("Invalid order fields");

        if (!riskValidations.validate(userId))
            throw new IllegalArgumentException("Rate limit exceeded");

        if (!balanceValidations.validate(userId,dto))
            throw new IllegalArgumentException("Rate limit exceeded");

        return orderService.addOrder(dto);
    }
}
