package com.example.clientsservice.ui.restcontrollers;


import com.example.clientsservice.models.Address;
import com.example.clientsservice.models.Client;
import com.example.clientsservice.services.data.ClientService;
import com.example.clientsservice.services.data.qualifiers.db.QualifierClientServiceDb;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

//контролер который работает с асинхронными запросами
@RestController
public class ClientsRestController {
    @SuppressWarnings("SpringJavaInjectionPointsAutowiringInspection")
    @Autowired
    @QualifierClientServiceDb
    ClientService clientService;

    @PostMapping("/rest/addClientForm")
    public ResponseEntity<?> addClientForm(@RequestBody Client client)  {
        clientService.save(client);
        List<Client> list = clientService.findAll();
        //if (false) return new ResponseEntity<>(HttpStatus.NOT_FOUND)
        return new ResponseEntity<>(list, HttpStatus.OK);
    }
}
