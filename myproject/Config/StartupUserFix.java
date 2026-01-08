package com.myproject.Config;
import com.myproject.model.User;
import com.myproject.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class StartupUserFix {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @EventListener(ApplicationReadyEvent.class)
    public void updateNullPasswords() {
        List<User> users = userRepository.findAll();
        for (User user : users) {
            if (user.getPassword() == null) {
                user.setPassword(passwordEncoder.encode("changeme123"));
                userRepository.save(user);
                System.out.println("✅ Temporary password set for user: " + user.getUsername());
            }
        }
    }
}
