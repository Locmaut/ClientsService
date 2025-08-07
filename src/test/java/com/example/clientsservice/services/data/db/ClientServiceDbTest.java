package com.example.clientsservice.services.data.db;

import com.example.clientsservice.models.Client;
import com.example.clientsservice.services.data.ClientService;
import com.example.clientsservice.services.data.qualifiers.db.QualifierClientServiceDb;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class) // последовательность запуска тестов с помощю анатаций
public class ClientServiceDbTest {
    @Autowired
    @SuppressWarnings("SpringJavaInjectionPointsAutowiringInspection")
   // @Qualifier("clientServiceDb")
    @QualifierClientServiceDb
    ClientService clientService;
    @Autowired
    Client clientExpected;
    Client clientActual;
    @Autowired
    ArrayList<Client> listExpected;
    List<Client> listActual;
    @Test
    @Order(1)
    void save() {
        //fail("!!!");
        clientActual = clientService.save(clientExpected);
        assertNotNull(clientActual);
        System.err.println(clientActual);
        assertEquals(clientExpected, clientActual); // 1 что мы хотим получить 2 что получили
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
        assertEquals(listExpected.size() + 1, listActual.size());
    }

}
