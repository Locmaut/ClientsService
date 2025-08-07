package com.example.clientsservice.services.data.json;

import com.example.clientsservice.models.Address;
import com.example.clientsservice.services.data.AddressService;
import com.example.clientsservice.services.data.qualifiers.json.QualifierAddressServiceJson;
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
public class AddressServiceJsonTest {
    @Autowired
    @SuppressWarnings("SpringJavaInjectionPointsAutowiringInspection")
    @QualifierAddressServiceJson
    private AddressService addressService;

    @Autowired
    private Address addressExpected;
    private Address addressActual;
    @Autowired
    private ArrayList<Address> listExpected;
    private List<Address> listActual;

    @Test
    @Order(1)
    void save() {
        addressActual = addressService.save(addressExpected);
        assertNotNull(addressActual);
        System.out.println(addressActual);
        assertEquals(addressExpected, addressActual);
    }

    @Test
    @Order(2)
    void findById() {
        addressActual = addressService.findById(addressExpected.getId());
        assertNotNull(addressActual);
        System.out.println(addressActual);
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
        listActual = addressService.findAll();
        assertNotNull(listActual);
        listActual.forEach(System.err::println);
        assertEquals(listExpected.size(), listActual.size());
    }
}
