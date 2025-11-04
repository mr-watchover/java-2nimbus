package com.example.bankingsystem;

import com.example.bankingsystem.service.BankingService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import com.example.bankingsystem.config.AppConfig;

public class MainApp {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = 
                new AnnotationConfigApplicationContext(AppConfig.class);

        BankingService service = context.getBean(BankingService.class);

        // Example: Transfer ₹1000 from Account 1 to Account 2
        service.transferMoney(1, 2, 1000);

        context.close();
    }
}
