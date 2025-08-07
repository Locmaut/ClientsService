package com.example.clientsservice.services.data.db;

import com.example.clientsservice.models.Account;
import com.example.clientsservice.models.Client;
import com.example.clientsservice.services.data.AccountService;
import com.example.clientsservice.services.data.ClientService;
import com.example.clientsservice.services.data.qualifiers.db.QualifierAccountServiceDb;
import com.example.clientsservice.services.data.qualifiers.db.QualifierClientServiceDb;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class AccountServiceDbTest {
    @Autowired
    @SuppressWarnings("SpringJavaInjectionPointsAutowiringInspection")
    @QualifierAccountServiceDb
    AccountService accountService;
    @Autowired
    @SuppressWarnings("SpringJavaInjectionPointsAutowiringInspection")
    @QualifierClientServiceDb
    ClientService clientService;
    @Autowired
    Account accountExpected;
    Account accountActual;
    @Autowired
    ArrayList<Account> listExpected;
    List<Account> listActual;
    @Autowired
    ArrayList<Client> clientsExpected;

    @Test
    @Order(1)
    void save() {
        System.out.println(accountExpected);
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
        assertEquals(listExpected.size() + 1, listActual.size());
    }

    @Test
    @Order(5)
    void saveAccountsClients(){
        List<Client> clients = clientService.saveAll(clientsExpected);
        List<Account> accounts = accountService.saveAll(listExpected);
        clients.get(0).setAccounts(Collections.singleton(accounts.get(0)));
        clients.get(1).setAccounts(new HashSet<>(accounts));
        clientService.saveAll(clients);

    }
}
