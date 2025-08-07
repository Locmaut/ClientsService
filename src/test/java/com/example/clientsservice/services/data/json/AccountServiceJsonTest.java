package com.example.clientsservice.services.data.json;

import com.example.clientsservice.models.Account;
import com.example.clientsservice.services.data.AccountService;
import com.example.clientsservice.services.data.qualifiers.json.QualifierAccountServiceJson;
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
public class AccountServiceJsonTest  {
    @Autowired
    @SuppressWarnings("SpringJavaInjectionPointsAutowiringInspection")
    @QualifierAccountServiceJson
    private AccountService accountService;
    @Autowired
    private Account accountExpected;
    private Account accountActual;
    @Autowired
    private ArrayList<Account> listExpected;
    private List<Account> listActual;


    /*@Autowired
    Account accountExpected;
    Account accountActual;
    @Autowired
    ArrayList<Account> listExpected;
    ArrayList<Account> listActual;*/
    @Test
    @Order(1)
    void save() {
        accountActual = accountService.save(accountExpected);
        assertNotNull(accountActual);
        System.out.println(accountActual);
        assertEquals(accountExpected, accountActual);
    }

    @Test
    @Order(2)
    void findById() {
        accountActual = accountService.findById(accountExpected.getId());
        assertNotNull(accountActual);
        System.out.println(accountActual);
        assertEquals(accountExpected, accountActual);
    }

    @Test
    @Order(3)
    void saveAll() {

        listActual = accountService.saveAll(listExpected);
        assertNotNull(listActual);
        listActual.forEach(System.err::println);
        assertEquals(listExpected, listActual);
    }

    @Test
    @Order(4)
    void findAll() {
        listActual = accountService.findAll();
        assertNotNull(listActual);
        System.out.println(listActual);
        assertEquals(listExpected.size(), listActual.size());
    }

}
