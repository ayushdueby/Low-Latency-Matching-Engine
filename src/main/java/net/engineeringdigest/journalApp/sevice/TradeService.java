package net.engineeringdigest.journalApp.sevice;

import net.engineeringdigest.journalApp.DTO.TradeResponseDTO;
import net.engineeringdigest.journalApp.Helper.TradeToResponse;
import net.engineeringdigest.journalApp.entity.Trade;
import net.engineeringdigest.journalApp.repository.TradeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class TradeService {

    @Autowired private TradeRepository tradeRepository;
    @Autowired private TradeToResponse tradeToResponse;

    public List<TradeResponseDTO> getRecentTrades(int limit) {
        Pageable pageable = PageRequest.of(0, limit, Sort.by("timestamp").descending());
        List<Trade>tradeList=tradeRepository.findAll(pageable).getContent();
        List<TradeResponseDTO>tradeResponseDTOList=new ArrayList<>();

        for(Trade trade:tradeList)
        {
            tradeResponseDTOList.add(tradeToResponse.map(trade));
        }
        return tradeResponseDTOList;
    }
}

