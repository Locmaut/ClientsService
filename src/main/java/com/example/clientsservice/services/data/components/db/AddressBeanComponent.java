package com.example.clientsservice.services.data.components.db;

import com.example.clientsservice.models.Account;
import com.example.clientsservice.models.Address;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class AddressBeanComponent {
    @Bean
    public Address addressInstance() {
        return new Address(1, "r", "d",
                "c", "s", "h", "a", null);
    }

    @Bean
    public ArrayList<Address> addressList() {
        return new ArrayList<>(List.of(
                new Address(2, "r2", "d2",
                        "c2", "s2", "h2", "a2", null),
                new Address(3, "r3", "d3",
                        "c3", "s3", "h3", "a3", null)
        ));
    }
}
