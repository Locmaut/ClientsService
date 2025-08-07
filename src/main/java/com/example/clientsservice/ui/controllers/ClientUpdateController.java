package com.example.clientsservice.ui.controllers;

import com.example.clientsservice.models.Address;
import com.example.clientsservice.models.Client;
import com.example.clientsservice.repositories.AddressRepository;
import com.example.clientsservice.services.data.AddressService;
import com.example.clientsservice.services.data.ClientService;
import com.example.clientsservice.services.data.qualifiers.db.QualifierAddressServiceDb;
import com.example.clientsservice.services.data.qualifiers.db.QualifierClientServiceDb;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ClientUpdateController {

    @Autowired
    @SuppressWarnings("SpringJavaInjectionPointsAutowiringInspection")
    @QualifierClientServiceDb
    ClientService clientService;
    @GetMapping("/clientUpdate")
    // @RequestMapping(method = RequestMethod.GET, value = "/clientUpdate") // тип запроса, адрес
    // @RequestMapping(value = "/clientUpdate") // тип запроса, адрес
    public String load(Model model, @RequestParam("id") Integer id) {
        Client client = clientService.findById(id);
        model.addAttribute("client", client);
        return "clientUpdate";
    }
    @PostMapping("/clientUpdateForm")
    String updateClientForm(@ModelAttribute Client client){
        clientService.save(client);
        return "redirect:/clients";
    }
}
