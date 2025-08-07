package com.example.clientsservice.services.data.db;


import com.example.clientsservice.models.User;
import com.example.clientsservice.services.data.UserService;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class UserServiceDbTest {

    @Autowired
    UserService userService;
    @Autowired
    User userExpected;
    User userActual;
    @Autowired
    ArrayList<User> listExpected;
    List<User> listActual;

    @Test
    @Order(1)
    void save() {
        userActual = userService.save(userExpected);
        assertEquals(userExpected, userActual);

    }

    @Test
    @Order(2)
    void saveAll() {
        listActual = userService.saveAll(listExpected);
        System.err.println(listActual);
    }

   /* @Bean
    void test(BCryptPasswordEncoder encoder) {
        String pass = "a";
        pass = encoder.encode(pass);
        System.out.println(encoder.matches("a", pass));
    }*/
}
