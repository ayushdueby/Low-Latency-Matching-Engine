package net.engineeringdigest.journalApp.sevice;

import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class UserService {
    @Autowired private UserRepository userRepository;
    public boolean addUser(User user)
    {
        userRepository.insert(user);
        return true;
    }
    public User getUser(String userId)
    {
        return userRepository.findById(userId).orElse(null);
    }
    public void save(User user) {
        userRepository.save(user);
    }
}
