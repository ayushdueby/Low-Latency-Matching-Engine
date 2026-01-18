package net.engineeringdigest.journalApp.DTO;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;
@Data
public class OrderBookSnapshotDTO {
    private List<OrderResponseDTO> bids;
    private List<OrderResponseDTO> asks;
}
