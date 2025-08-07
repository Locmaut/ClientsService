package com.example.clientsservice.services.data.components.db;

import com.example.clientsservice.models.Client;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Component
public class ClientBeanComponent {

    @Bean
    public Client clientInstance(){
        return new Client(1, "s", "n", "p", LocalDate.now(),
                Client.Gender.MALE, "email",null,null,null);
    }
    @Bean
    public ArrayList<Client> clientList(){
        return new ArrayList<>(List.of(
                new Client(2, "s2", "n2", "p2", LocalDate.now(), Client.Gender.NONE,
                        "email2",null,null,null),
                new Client(3, "s3", "n3", "p3", LocalDate.now(), Client.Gender.FEMALE,
                        "email3",null,null,null)
        ));
    }

}
