package com.example.clientsservice.services.data.db;


import com.example.clientsservice.models.Address;
import com.example.clientsservice.services.data.AddressService;
import com.example.clientsservice.services.data.qualifiers.db.QualifierAddressServiceDb;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class AddressServiceDbTest {
    @Autowired
    @SuppressWarnings("SpringJavaInjectionPointsAutowiringInspection")
    @QualifierAddressServiceDb
    AddressService addressService;
    @Autowired
    Address addressExpected;
    Address addressActual;
    @Autowired
    ArrayList<Address> listExpected;
    List<Address> listActual;

    @Test
    @Order(1)
    void save() {
        addressActual = addressService.save(addressExpected);
        assertNotNull(addressActual);
        assertEquals(addressExpected, addressActual);
        System.err.println(addressActual);
    }

    @Test
    @Order(2)
    void findById() {
        addressActual = addressService.findById(addressExpected.getId());
        assertNotNull(addressActual);
        System.err.println(addressActual);
        assertEquals(addressExpected, addressActual);
    }
    @Test
    @Order(3)
    void saveAll() {
        listActual = addressService.saveAll(listExpected);
        assertNotNull(listActual);
        listActual.forEach(System.err::println);
        assertEquals(listExpected, listActual);
    }
    @Test
    @Order(4)
    void findAll() {
        listActual =  addressService.findAll();
        assertNotNull(listActual);
        System.out.println(listActual);
        assertEquals(listExpected.size() + 1, listActual.size());
    }
}
