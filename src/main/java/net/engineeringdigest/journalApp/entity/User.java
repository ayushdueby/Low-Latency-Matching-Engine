package net.engineeringdigest.journalApp.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.List;
import java.util.Map;
@Data
public class User {
    @Id
    private String userId;

    private long cashBalance;
    private Map<String, Long> holdings;
    private List<Long> openOrderIds;
    private long createdAt;
    private long reservedCash;
    private Map<String, Long> reservedHoldings;

}
