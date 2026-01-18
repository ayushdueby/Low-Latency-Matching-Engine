package net.engineeringdigest.journalApp.controller;
import net.engineeringdigest.journalApp.DTO.OrderBookSnapshotDTO;
import net.engineeringdigest.journalApp.DTO.OrderRequestDTO;
import net.engineeringdigest.journalApp.entity.Order;
import net.engineeringdigest.journalApp.entity.OrderBook;
import net.engineeringdigest.journalApp.sevice.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orderbook")
public class OrderBookController {
    @Autowired
    private OrderBook orderBook;

    @GetMapping
    public OrderBookSnapshotDTO getOrderBookSnapshot()
    {
        int depth=10;
        return orderBook.getSnapshot(depth);
    }


}