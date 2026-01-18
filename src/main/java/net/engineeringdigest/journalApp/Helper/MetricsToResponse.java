package net.engineeringdigest.journalApp.Helper;

import net.engineeringdigest.journalApp.DTO.MetricsResponseDTO;
import net.engineeringdigest.journalApp.entity.Metrics;
import org.springframework.stereotype.Component;

@Component
public class MetricsToResponse {
    public MetricsResponseDTO map(Metrics metrics)
    {
        MetricsResponseDTO metricsResponseDTO=new MetricsResponseDTO();

        metricsResponseDTO.setTps(metrics.getTPS());
        metricsResponseDTO.setAvgLatencyMs(metrics.getAverageLatency());
        metricsResponseDTO.setTotalTrades(metrics.getTradeCount());
        long uptimeSeconds = (System.currentTimeMillis() - metrics.getStartTime()) / 1000;
        metricsResponseDTO.setEngineUpTime(uptimeSeconds);

        return metricsResponseDTO;
    }
}
