package com.example.clientsservice.services.data.json;

import com.example.clientsservice.models.Client;
import com.example.clientsservice.services.data.ClientService;
import com.example.clientsservice.services.data.qualifiers.json.QualifierClientServiceJson;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ClientServiceJsonTest {
    @Autowired
    @SuppressWarnings("SpringJavaInjectionPointsAutowiringInspection")
    @QualifierClientServiceJson
    private ClientService clientService;
    @Autowired
    private Client clientExpected;
    private Client clientActual;
    @Autowired
    private ArrayList<Client> listExpected;
    private List<Client> listActual;

    @Test
    @Order(1)
    void save() {
        clientActual = clientService.save(clientExpected);
        assertNotNull(clientActual);
        System.out.println(clientActual);
        assertEquals(clientExpected, clientActual);
    }

    @Test
    @Order(2)
    void findById() {
        clientActual = clientService.findById(clientExpected.getId());
        assertNotNull(clientActual);
        System.out.println(clientActual);
        assertEquals(clientExpected, clientActual);
    }

    @Test
    @Order(3)
    void saveAll() {
        listActual = clientService.saveAll(listExpected);
        assertNotNull(listActual);
        listActual.forEach(System.err::println);
        assertEquals(listExpected, listActual);
    }

    @Test
    @Order(4)
    void findAll() {
        listActual = clientService.findAll();
        assertNotNull(listActual);
        listActual.forEach(System.err::println);
        assertEquals(listExpected.size(), listActual.size());
    }
}
