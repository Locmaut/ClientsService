package com.example.clientsservice.services.data.json;

import com.example.clientsservice.models.Client;
import com.example.clientsservice.services.data.ClientService;
import com.example.clientsservice.services.data.json.adapters.LocalDateAdapter;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.List;

@Service
public class ClientServiceJson implements ClientService {
    private String fileName = "clients.json";
    @Autowired
    private Gson gson;

    @Override
    public Client save(Client client) {
        List<Client> list = findAll();
        if (list == null)
            list = new ArrayList<>();
        list.add(client);
        client.setId(list.size());
        saveAll(list);
        return client;
    }

    @Override
    public Client findById(Integer id) {
        List<Client> list = findAll();
        if (id <= 0 || (list.size() < id))
            return null;
        return list.get(id - 1);
    }

    @Override
    public List<Client> findAll() {
        File file = new File(fileName);
        List<Client> clientList = null;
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
            clientList = gson.fromJson(json, new TypeToken<List<Client>>() {
            }.getType());
        } catch (IOException e) {
            e.printStackTrace();
        }
        return clientList;
    }

    @Override
    public List<Client> saveAll(List<Client> clients) {
        String json = gson.toJson(clients);
        try {
            Files.write(Paths.get(fileName), json.getBytes());
        } catch (IOException e) {
            e.printStackTrace();
        }
        return clients;
    }
}
