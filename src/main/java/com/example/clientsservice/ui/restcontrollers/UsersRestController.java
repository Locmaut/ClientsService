package com.example.clientsservice.ui.restcontrollers;

import com.example.clientsservice.models.User;
import com.example.clientsservice.services.data.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UsersRestController {
    @Autowired
    private UserService userService;

    @PostMapping("/rest/userUpdate")
    public HttpStatus userUpdate(@RequestBody User user) {
        User tmp = userService.findById(user.getId());
        if (user.getStatus() == null) {
            tmp.setRole(user.getRole());
        } else {
            tmp.setStatus(user.getStatus());
        }
        userService.save(tmp);
        return HttpStatus.OK;
    }
}
