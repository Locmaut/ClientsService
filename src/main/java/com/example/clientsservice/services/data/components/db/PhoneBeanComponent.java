package com.example.clientsservice.services.data.components.db;


import com.example.clientsservice.models.Client;
import com.example.clientsservice.models.Phone;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
public class PhoneBeanComponent {
    @Bean
    public Phone phoneInstance() {
        return new Phone(1, "+3802", null);
    }

    @Bean
    public ArrayList<Phone> phoneList() {
        return new ArrayList<>(List.of(
                new Phone(2, "+3803", null),
                new Phone(3, "+3804", null)
        ));
    }
}
