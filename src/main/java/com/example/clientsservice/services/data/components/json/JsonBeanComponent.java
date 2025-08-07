package com.example.clientsservice.services.data.components.json;

import com.example.clientsservice.services.data.json.adapters.LocalDateAdapter;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class JsonBeanComponent {
    @Bean
    public Gson gsonInstance(){
        return new GsonBuilder().registerTypeAdapter(LocalDate.class, new LocalDateAdapter()).create();
    }
}
