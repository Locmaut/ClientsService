package com.example.clientsservice.ui.controllers;

import com.example.clientsservice.models.Address;
import com.example.clientsservice.models.Client;
import com.example.clientsservice.services.data.ClientService;
import com.example.clientsservice.services.data.qualifiers.db.QualifierClientServiceDb;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller // методы обработщики запросов
public class ClientsController {
    @Autowired
    @SuppressWarnings("SpringJavaInjectionPointsAutowiringInspection")
    @QualifierClientServiceDb
    ClientService clientService;

    @GetMapping("/clients")
    String load(Model model) {
       /* List<Client> list = List.of(
                new Client(0,"s","n","p", LocalDate.now(), Client.Gender.MALE,"email", null,null,null),
                new Client(1,"s1","n1","p1", LocalDate.now(), Client.Gender.FEMALE,"email1", null,null,null),
                new Client(2,"s2","n2","p2", LocalDate.now(), Client.Gender.NONE,"email2", null,null,null)
        );*/
        List<Client> list = clientService.findAll();
        model.addAttribute("clients", list); //атрибут в файле мустач(по названию), значении
        //mustach
        //return "/mustache/clients"; //имя возвращаемого шаблона (mustache)
        //th
        return "clients";
    }
    //@PostMapping("addClientForm")
    String addClientForm_1(
            @RequestParam("surname") String surname,
            @RequestParam("name") String name,
            @RequestParam("email") String email
    ) {
        System.out.printf("%s %s %s", surname, name, email);
        //mustach
        //return "/mustache/clients";
        //th
        return "clients";
    }

    @PostMapping("/addClientForm")
    String addClientForm(@ModelAttribute/*("client")*/ Client client){
        System.err.println(client.getAddress());
        clientService.save(client);
        return "redirect:/clients";
    }
    @GetMapping("/openClientUpdateForm")
    ModelAndView openClientUpdateForm(@RequestParam("id") Integer id){
        return new ModelAndView("redirect:/clientUpdate", // перенаправление
                new ModelMap("id", id)); // словарь, команда редиректа
    }

    /*@GetMapping("clientUpdate")
    String clientUpdate(Model model, @RequestParam("id") Integer id) {
        Client client = clientService.findById(id);
        model.addAttribute("client", client); //атрибут в файле мустач(по названию), значении
        //mustach
        return "/mustache/clientUpdate"; //имя возвращаемого шаблона (mustache)
        //th
    }*/


}
