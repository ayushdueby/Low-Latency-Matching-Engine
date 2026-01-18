package net.engineeringdigest.journalApp.DTO;

import lombok.Data;

@Data
public class MetricsResponseDTO {
    private double tps;
    private double avgLatencyMs;
    private long totalTrades;
    private long engineUpTime;
}
