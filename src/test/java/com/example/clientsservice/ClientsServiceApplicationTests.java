package com.example.clientsservice;

import org.junit.jupiter.api.Test;
//юнит тесты - тестируют узку заданаю функцию, четка задача, не связана с другими задачами
//интеграционные тесты - не отдельную задачу, тестируют две разные задачи front (запись текста на странице) -> backend -> запись в базу
//тестиравие между разными модулями, програмами
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest //запус централизировано несколько классов теста, запус все класы в папке джава, пакета, будет сканировать
class ClientsServiceApplicationTests {
    @Autowired
    ClientsServiceApplication clientsServiceApplication;
    @Test //основная роль
    void contextLoads() {
        System.out.println(clientsServiceApplication);
    }
}
