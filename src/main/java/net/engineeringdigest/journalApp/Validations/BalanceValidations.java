package net.engineeringdigest.journalApp.Validations;

import net.engineeringdigest.journalApp.DTO.OrderRequestDTO;
import net.engineeringdigest.journalApp.entity.Order;
import net.engineeringdigest.journalApp.entity.OrderType;
import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.sevice.UserService;
import org.springframework.beans.factory.annotation.Autowired;

public class BalanceValidations {
    @Autowired private UserService userService;

    public boolean validate(String userId, OrderRequestDTO order)
    {
        User user=userService.getUser(userId);
        if (user == null) return false;
        if (order.getType() == OrderType.BUY) {
            return order.getPrice() * order.getQuantity() <= user.getCashBalance();
        } else { // SELL
            return user.getHoldings()
                    .getOrDefault("DEFAULT", 0L) >= order.getQuantity();
        }
    }
}
