package com.example.clientsservice.services.data.db;

import com.example.clientsservice.models.Account;
import com.example.clientsservice.repositories.AccountRepository;
import com.example.clientsservice.services.data.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class AccountServiceDb implements AccountService {
    @Autowired
    AccountRepository accountRepository;

    @Override
    public List<Account> findAllByExpiryDateIsLessThan(LocalDate currentDate) {
        return accountRepository.findAllByExpiryDateIsLessThan(currentDate);
    }

    @Override
    public Account save(Account account) {
        return accountRepository.save(account);
    }

    @Override
    public Account findById(Long id) {
        return accountRepository.findById(id).orElse(null);
    }

    @Override
    public List<Account> saveAll(List<Account> accounts) {
        return accountRepository.saveAll(accounts);
    }

    @Override
    public List<Account> findAll() {
        return accountRepository.findAll();
    }
}
