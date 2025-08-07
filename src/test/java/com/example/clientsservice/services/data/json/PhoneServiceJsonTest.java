package com.example.clientsservice.services.data.json;

import com.example.clientsservice.models.Client;
import com.example.clientsservice.models.Phone;
import com.example.clientsservice.services.data.PhoneService;
import com.example.clientsservice.services.data.qualifiers.json.QualifierPhoneServiceJson;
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
public class PhoneServiceJsonTest {
    //@Qualifier("phoneServiceJson")

    @Autowired
    @SuppressWarnings("SpringJavaInjectionPointsAutowiringInspection")
    @QualifierPhoneServiceJson
    private PhoneService phoneService;
    @Autowired
    private Phone phoneExpected;
    private Phone phoneActual;
    @Autowired
    private ArrayList<Phone> listExpected;
    private List<Phone> listActual;

    @Test
    @Order(1)
    void save() {
        phoneActual = phoneService.save(phoneExpected);
        assertNotNull(phoneActual);
        System.out.println(phoneActual);
        assertEquals(phoneExpected, phoneActual);
    }

    @Test
    @Order(2)
    void findById() {
        phoneActual = phoneService.findById(phoneExpected.getId());
        assertNotNull(phoneActual);
        System.out.println(phoneActual);
        assertEquals(phoneExpected, phoneActual);
    }

    @Test
    @Order(3)
    void saveAll() {
        listActual = phoneService.saveAll(listExpected);
        assertNotNull(listActual);
        listActual.forEach(System.err::println);
        assertEquals(listExpected, listActual);
    }

    @Test
    @Order(4)
    void findAll() {
        listActual = phoneService.findAll();
        assertNotNull(listActual);
        listActual.forEach(System.err::println);
        assertEquals(listExpected.size(), listActual.size());
    }
}
