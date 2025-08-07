package com.example.clientsservice.services.data.db;

import com.example.clientsservice.models.Phone;
import com.example.clientsservice.services.data.PhoneService;
import com.example.clientsservice.services.data.qualifiers.db.QualifierPhoneServiceDb;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class PhoneServiceDbTest {
    @Autowired
    @SuppressWarnings("SpringJavaInjectionPointsAutowiringInspection")
    @QualifierPhoneServiceDb
    PhoneService phoneService;

    @Autowired
    Phone phoneExpected;
    Phone phoneActual;

    @Autowired
    ArrayList<Phone> listExpected;
    List<Phone> listActual;

    @Test
    @Order(1)
    void save() {
        phoneActual = phoneService.save(phoneExpected);
        assertNotNull(phoneActual);
        System.err.println(phoneActual);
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
    void findAll(){
        listActual =  phoneService.findAll();
        assertNotNull(listActual);
        listActual.forEach(System.err::println);
        assertEquals(listExpected.size() + 1, listActual.size());
    }
}
