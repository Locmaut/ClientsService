package com.example.clientsservice.services.data.components.db;

import com.example.clientsservice.models.User;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class UserBeanComponent {
    @Bean
    public User userInstance(BCryptPasswordEncoder encoder) {
        String password = encoder.encode("u"); //кодируем
        User user = new User(1, "u1", password, "e");
        user.setStatus(User.Status.ACTIVE);
        return user;
    }

    @Bean
    public ArrayList<User> userList(BCryptPasswordEncoder encoder) {
        return new ArrayList<>(List.of(
                new User(2, "a", encoder.encode("a"), "a@a.com",
                        User.Status.ACTIVE, User.Role.ADMIN),
                new User(3, "u", encoder.encode("u"), "u@u.com",
                        User.Status.ACTIVE, User.Role.USER)
        ));
    }
}
