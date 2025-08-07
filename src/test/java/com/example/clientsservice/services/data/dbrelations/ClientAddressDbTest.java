package com.example.clientsservice.services.data.dbrelations;

import com.example.clientsservice.models.Address;
import com.example.clientsservice.models.Client;
import com.example.clientsservice.services.data.AddressService;
import com.example.clientsservice.services.data.ClientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

@SpringBootTest
public class ClientAddressDbTest {
    @Autowired
    @Qualifier("clientServiceDb")
    ClientService clientService;
    @Autowired
    @Qualifier("addressServiceDb")
    AddressService addressService;
    static Client client = new Client(0, "s", "n", "p",
            LocalDate.now(), Client.Gender.FEMALE, "e", null, null, null);
    static Address address = new Address(0, "r", "d", "c", "s", "h", "a", null);

    @Test
    void save() {
        client = clientService.save(client);
        address = addressService.save(address);
        client.setAddress(address);
        clientService.save(client);
    }
}
