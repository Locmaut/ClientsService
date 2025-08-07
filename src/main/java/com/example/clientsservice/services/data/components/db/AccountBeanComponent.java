package com.example.clientsservice.services.data.components.db;

import com.example.clientsservice.models.Account;
import com.example.clientsservice.models.Client;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
public class AccountBeanComponent {
    @Bean
    public Account accountInstance(){
        return new Account(1L, 1, LocalDate.now(),null);
    }

    @Bean
    public ArrayList<Account> accountList(){
        return new ArrayList<>(List.of(
                new Account(1L, 10, LocalDate.parse("2023-05-08"),null),
                new Account(2L, 20, LocalDate.parse("2023-04-20"),null),
                new Account(3L, 30, LocalDate.parse("2023-04-21"),null)
        ));
    }
}
