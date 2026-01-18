package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.DTO.TradeResponseDTO;
import net.engineeringdigest.journalApp.Helper.TradeToResponse;
import net.engineeringdigest.journalApp.entity.Trade;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;

@Component
public class TradePublisher {

    private final SimpMessagingTemplate messagingTemplate;
    private final TradeToResponse tradeMapper;

    public TradePublisher(SimpMessagingTemplate messagingTemplate,
                          TradeToResponse tradeMapper) {
        this.messagingTemplate = messagingTemplate;
        this.tradeMapper = tradeMapper;
    }

    public void publishTrade(Trade trade) {
        TradeResponseDTO dto = tradeMapper.map(trade);
        messagingTemplate.convertAndSend("/topic/trades", dto);
    }
}

