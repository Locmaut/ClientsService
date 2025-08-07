package com.example.clientsservice.services.data;

import com.example.clientsservice.models.Account;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public interface AccountService {
    List<Account> findAllByExpiryDateIsLessThan(LocalDate currentDate);

    Account save(Account account);

    Account findById(Long id);

    List<Account> saveAll(List<Account> accounts);

    List<Account> findAll();
}
