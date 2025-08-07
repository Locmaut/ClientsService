package com.example.clientsservice.services.timing;

import com.example.clientsservice.models.Account;
import com.example.clientsservice.models.Client;
import com.example.clientsservice.services.data.AccountService;
import com.example.clientsservice.services.data.qualifiers.db.QualifierAccountServiceDb;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.core.task.TaskExecutor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.AsyncResult;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

@Service
public class AccountExpiryService {
    @SuppressWarnings("SpringJavaInjectionPointsAutowiringInspection")
    @Autowired
    @QualifierAccountServiceDb
    AccountService accountService;
    @Autowired
    MailingService mailingService;
    @Bean("getExecutor") // имя по которому будем запрашивать
    public TaskExecutor getExecutor() { //настроить асинхронно
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(20);
        executor.setMaxPoolSize(100);
        executor.setWaitForTasksToCompleteOnShutdown(true);//приложение ждет полностюю выполения задания
        return executor;
    }

    @Async("getExecutor")//вызываем Been
    public Future<List<Map.Entry<String, Long>>> expire() throws InterruptedException {
        List<Account> accounts = accountService.findAllByExpiryDateIsLessThan(LocalDate.now());
        List<Map.Entry<String, Long>> list = new ArrayList<>();
        for (Account account : accounts) {
            for (Client client : account.getClients()) {
                list.add(new AbstractMap.SimpleEntry(client.getEmail(), account.getId())); //ключ значение
            }
        }
        // TimeUnit.SECONDS.sleep(5);
        return new AsyncResult<>(list);
    }

    @Async
    @Scheduled(cron = "*/10 * * * * *", zone = "Europe/Kiev") //выполнять задачу по росписанию, каждые 10 сек
    public void start() {
        try {
            Future<List<Map.Entry<String, Long>>> future = expire();
            while (!future.isDone()) {
                TimeUnit.MICROSECONDS.sleep(10);
            }
            List<Map.Entry<String, Long>> list = future.get();
            //
            System.err.println(LocalDateTime.now());
            list.forEach(System.err::println);
            System.err.println();
            //
           /* list.forEach(entry -> {
                mailingService.sendMail(entry.getKey(), String.valueOf(entry.getValue()));
            });*/
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
