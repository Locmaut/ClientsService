package com.example.clientsservice.services.data;

import com.example.clientsservice.models.Phone;

import java.util.List;
import java.util.List;

public interface PhoneService {
    Phone save(Phone phone);

    Phone findById(Integer id);

    List<Phone> saveAll(List<Phone> phones);

    List<Phone> findAll();
}
