package com.example.clientsservice.repositories;

import com.example.clientsservice.models.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

//@Repository
//JPARepository - работа через сущности, не через запросы к базе
public interface ClientRepository extends JpaRepository<Client, Integer> {

}

