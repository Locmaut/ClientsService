package com.example.clientsservice.services.data;

import com.example.clientsservice.models.Address;

import java.util.ArrayList;
import java.util.List;

public interface AddressService {

    Address save(Address address);

    Address findById(Integer id);

    List<Address> saveAll(List<Address> addresses);

    List<Address> findAll();

}
