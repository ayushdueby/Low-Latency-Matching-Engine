package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.entity.Trade;
import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.sevice.UserSaver;
import net.engineeringdigest.journalApp.sevice.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.BlockingQueue;

@RestController
@RequestMapping("/api/deposit")
public class FundController {

    @Autowired private UserService userService;
    @Autowired private BlockingQueue<User> userQueue;
    @PostMapping("{userId}")
    public boolean addUser(@RequestBody long fund,@PathVariable String userId)
    {
        User user=userService.getUser(userId);
        if(user!=null)
        {
            synchronized (user)
            {
                user.setCashBalance(user.getCashBalance() + fund);
            }
            userQueue.offer(user);
            return true;

        }
        else return false;
    }
}