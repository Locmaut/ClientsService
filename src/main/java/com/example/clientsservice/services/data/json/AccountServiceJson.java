package com.example.clientsservice.services.data.json;

import com.example.clientsservice.models.Account;
import com.example.clientsservice.models.Phone;
import com.example.clientsservice.services.data.AccountService;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class AccountServiceJson implements AccountService {
    private String fileName = "accounts.json";
    @Autowired
    private Gson gson;

    @Override
    public List<Account> findAllByExpiryDateIsLessThan(LocalDate currentDate) {
        return null;
    }

    @Override
    public Account save(Account account) {
        List<Account> list = findAll();
        if (list == null)
            list = new ArrayList<>();
        list.add(account);
        account.setId((long) list.size());
        saveAll(list);
        return account;
    }

    @Override
    public Account findById(Long id) {
        List<Account> list = findAll();
        if (id <= 0 || (list.size() < id))
            return null;
        return list.get((int) (id - 1));
    }

    @Override
    public List<Account> findAll() {
        File file = new File(fileName);
        List<Account> accountList = null;
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        try {
            byte[] bytes = Files.readAllBytes(Paths.get(fileName));
            String json = new String(bytes);
            accountList = gson.fromJson(json, new TypeToken<List<Account>>() {
            }.getType());
        } catch (IOException e) {
            e.printStackTrace();
        }
        return accountList;
    }
    @Override
    public List<Account> saveAll(List<Account> accounts) {
        String json = gson.toJson(accounts);
        try {
            Files.write(Paths.get(fileName), json.getBytes());
        } catch (IOException e) {
            e.printStackTrace();
        }
        return accounts;
    }

}
