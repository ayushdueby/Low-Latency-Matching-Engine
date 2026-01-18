package net.engineeringdigest.journalApp.configurations;

import net.engineeringdigest.journalApp.entity.User;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

@Configuration
public class UserQueueConfig {

    @Bean
    public BlockingQueue<User> userQueue() {
        return new LinkedBlockingQueue<>();
    }
}

