package com.example.clientsservice.services.data.json;

import com.example.clientsservice.models.Client;
import com.example.clientsservice.models.Phone;
import com.example.clientsservice.services.data.PhoneService;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.List;

@Service
public class PhoneServiceJson implements PhoneService {
    private String fileName = "phones.json";
    @Autowired
    private Gson gson;

    @Override
    public Phone save(Phone phone) {
        List<Phone> list = findAll();
        if (list == null)
            list = new ArrayList<>();
        list.add(phone);
        phone.setId(list.size());
        saveAll(list);
        return phone;
    }

    @Override
    public Phone findById(Integer id) {
        List<Phone> list = findAll();
        if (id <= 0 || (list.size() < id))
            return null;
        return list.get(id - 1);
    }

    @Override
    public List<Phone> findAll() {
        File file = new File(fileName);
        List<Phone> phoneList = null;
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
            phoneList = gson.fromJson(json, new TypeToken<List<Phone>>() {
            }.getType());
        } catch (IOException e) {
            e.printStackTrace();
        }
        return phoneList;
    }

    @Override
    public List<Phone> saveAll(List<Phone> phones) {
        String json = gson.toJson(phones);
        try {
            Files.write(Paths.get(fileName), json.getBytes());
        } catch (IOException e) {
            e.printStackTrace();
        }
        return phones;
    }
}
