package com.example.clientsservice.ui.errorcontrollers;

import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.RequestDispatcher;
import javax.servlet.http.HttpServletRequest;
import java.time.LocalDate;
import java.time.LocalDateTime;

import static javax.servlet.RequestDispatcher.*;

@Controller
public class ErrController implements ErrorController {
    @RequestMapping(value = "/error") //адрес
    public ModelAndView errorHandle(HttpServletRequest request){
        Integer attr  = (Integer) request.getAttribute(ERROR_STATUS_CODE); //code error
        return new ModelAndView("error", new ModelMap() // страница куда переходим, передаем даные
                .addAttribute("timestamp", LocalDateTime.now())
                .addAttribute("error", request.getAttribute(ERROR_EXCEPTION))
                .addAttribute("status", attr)
                .addAttribute("message", request.getAttribute(ERROR_MESSAGE))
                .addAttribute("path", ERROR_REQUEST_URI)
        );
    }
}
