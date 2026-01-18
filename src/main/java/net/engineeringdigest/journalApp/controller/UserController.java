package net.engineeringdigest.journalApp.controller;

import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.sevice.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired private UserService userService;
    @GetMapping("{userId}")
    public User getUser(@PathVariable String userId)
    {
        return userService.getUser(userId);
    }
    @PostMapping
    public boolean addUser(@RequestBody User user)
    {
        return userService.addUser(user);
    }
}
