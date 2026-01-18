package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.DTO.TradeResponseDTO;
import net.engineeringdigest.journalApp.entity.Trade;
import net.engineeringdigest.journalApp.sevice.TradeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/trades")
public class TradeController {

    @Autowired
    private TradeService tradeService;

    @GetMapping
    public List<TradeResponseDTO> getTrades(@RequestParam(defaultValue = "100") int limit) {

        return tradeService.getRecentTrades(limit);
    }
}

