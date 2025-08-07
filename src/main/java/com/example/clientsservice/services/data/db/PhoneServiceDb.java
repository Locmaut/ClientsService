package com.example.clientsservice.services.data.db;

import com.example.clientsservice.models.Phone;
import com.example.clientsservice.repositories.PhoneRepository;
import com.example.clientsservice.services.data.PhoneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
//@Primary // - основая сущность при создание
public class PhoneServiceDb implements PhoneService {
    @Autowired
    PhoneRepository phoneRepository;

    @Override
    public Phone save(Phone phone) {
        return phoneRepository.save(phone);
    }

    @Override
    public Phone findById(Integer id) {
        return phoneRepository.findById(id).orElse(null);
    }

    @Override
    public List<Phone> saveAll(List<Phone> phones) {
        return  phoneRepository.saveAll(phones);
    }

    @Override
    public List<Phone> findAll() {
        return phoneRepository.findAll();
    }
}
