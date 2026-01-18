package net.engineeringdigest.journalApp.sevice;

import lombok.Data;
import net.engineeringdigest.journalApp.entity.Trade;
import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.repository.TradeRepository;
import net.engineeringdigest.journalApp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.concurrent.BlockingQueue;

@Component
@Data
public class UserSaver implements Runnable {

    private final UserRepository userRepository;
    private final BlockingQueue<User> userQueue;

    @Autowired
    public UserSaver(UserRepository userRepository,
                      BlockingQueue<User> userQueue) {
        this.userRepository = userRepository;
        this.userQueue = userQueue;
    }

    @Override
    public void run() {
        while (true) {
            try {
                User user = userQueue.take();
                userRepository.save(user);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
