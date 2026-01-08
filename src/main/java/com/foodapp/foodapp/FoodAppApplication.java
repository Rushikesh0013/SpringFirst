package com.foodapp.foodapp;

import com.foodapp.foodapp.controller.OrderController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FoodAppApplication implements CommandLineRunner {

    @Autowired
    private OrderController orderController;

    public static void main(String[] args) {
        SpringApplication.run(FoodAppApplication.class, args);
    }

    @Override
    public void run(String... args) {
        orderController.placeOrder();
    }
}
