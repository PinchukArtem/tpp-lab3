package ua.stu.tpp.lab3;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.TimeZone; // 1. Імпорт бібліотеки

@SpringBootApplication
public class Lab3Application {

    public static void main(String[] args) {
        // 2. Цей рядок встановлює час в UTC і вирішує проблему з базою даних
        TimeZone.setDefault(TimeZone.getTimeZone("UTC")); 
        
        SpringApplication.run(Lab3Application.class, args);
    }

}
