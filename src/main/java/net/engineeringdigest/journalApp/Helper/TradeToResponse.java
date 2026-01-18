package net.engineeringdigest.journalApp.Helper;

import net.engineeringdigest.journalApp.DTO.TradeResponseDTO;
import net.engineeringdigest.journalApp.entity.Trade;
import org.springframework.stereotype.Component;

@Component
public class TradeToResponse {
    public TradeResponseDTO map(Trade trade)
    {
        TradeResponseDTO tradeResponseDTO=new TradeResponseDTO();
        tradeResponseDTO.setTradeId(trade.getId());
        tradeResponseDTO.setBuyOrderId(trade.getBuyOrderId());
        tradeResponseDTO.setSellOrderId(trade.getSellOrderId());
        tradeResponseDTO.setTimestamp(trade.getTimestamp());
        tradeResponseDTO.setQuantity(trade.getQuantity());
        tradeResponseDTO.setPrice(trade.getPrice());

        return tradeResponseDTO;
    }
}
