package com.example.clientsservice.services.data.json;

import com.example.clientsservice.models.Address;
import com.example.clientsservice.models.Phone;
import com.example.clientsservice.services.data.AddressService;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.List;

@Service
public class AddressServiceJson implements AddressService {

    private String fileName = "addresses.json";
    @Autowired
    private Gson gson;

    @Override
    public Address save(Address address) {
        List<Address> list = findAll();
        if (list == null)
            list = new ArrayList<>();
        list.add(address);
        address.setId(list.size());
        saveAll(list);
        return address;
    }

    @Override
    public Address findById(Integer id) {
        List<Address> list = findAll();
        if (id <= 0 || (list.size() < id))
            return null;
        return list.get(id - 1);
    }

    @Override
    public List<Address> findAll() {
        File file = new File(fileName);
        List<Address> addressList = null;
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
            addressList = gson.fromJson(json, new TypeToken<List<Address>>() {
            }.getType());
        } catch (IOException e) {
            e.printStackTrace();
        }
        return addressList;
    }

    @Override
    public List<Address> saveAll(List<Address> addresses) {
        String json = gson.toJson(addresses);
        try {
            Files.write(Paths.get(fileName), json.getBytes());
        } catch (IOException e) {
            e.printStackTrace();
        }
        return addresses;
    }

}
