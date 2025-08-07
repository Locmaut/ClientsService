package com.example.clientsservice.services.data;

import com.example.clientsservice.models.User;

import java.util.List;
import java.util.List;

public interface UserService {
    User save(User user);
    User findById(Integer id);
    List<User> findAll();
    List<User> saveAll(List<User> listExpected);
}
