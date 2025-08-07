package com.example.clientsservice;

import com.example.clientsservice.models.Account;
import com.example.clientsservice.models.Address;
import com.example.clientsservice.models.Client;
import com.example.clientsservice.models.Phone;
import com.example.clientsservice.repositories.AccountRepository;
import com.example.clientsservice.repositories.AddressRepository;
import com.example.clientsservice.repositories.ClientRepository;
import com.example.clientsservice.repositories.PhoneRepository;
import com.example.clientsservice.services.data.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

import java.lang.reflect.AccessibleObject;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;

@SpringBootApplication
@EnableAsync // разрешаем использовать асинк
@EnableScheduling
public class ClientsServiceApplication {
   /* @Autowired // авто создание только те что помечаные анотацией spring
    private ClientRepository clientRepository;
    @Autowired
    private AccountRepository accountRepository;
    @Autowired
    private PhoneRepository phoneRepository;
    @Autowired
    private AddressRepository addressRepository;

    @Autowired
    private ClientService clientService;*/

    public static void main(String[] args) {
        SpringApplication.run(ClientsServiceApplication.class, args); // сканирование базовоого пакета
    }

    /*@EventListener(ApplicationReadyEvent.class) //для всех событий спринг, - событие когда полностю загружено
    public void onLoaded() {
        Client client = new Client(0, "China", "Ilya", "Aborigenovich", LocalDate.now(), Client.Gender.MALE,
                "tubik@gmail.com", null, null, null);
        Phone phone = new Phone(0, "+380995647345", null);
        Address address = new Address(0, "Lviv", "Центр", "Львов", "Пушкина", "3", "45", null);
        Account account = new Account(0L, 2, null);

        client = clientService.save(client);
      *//*address = addressRepository.save(address);
        phone = phoneRepository.save(phone);
        account = accountRepository.save(account);*//*

        System.out.println(client);
      *//*  System.out.println(address);
        System.out.println(phone);
        System.out.println(account);*//*
    }*/
}
