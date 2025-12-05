package com.example.feedbackapp;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final UserRepository userRepo;
    private final ProductRepository productRepo;
    private final OrderRepository orderRepo;

    public DataLoader(UserRepository userRepo, ProductRepository productRepo, OrderRepository orderRepo) {
        this.userRepo = userRepo;
        this.productRepo = productRepo;
        this.orderRepo = orderRepo;
    }

    @Override
    public void run(String... args) {

        // 1. Create Address
        Address addr = new Address();
        addr.setCity("Mumbai");
        addr.setState("MH");

        // 2. Create User
        User user = new User();
        user.setName("Noor");
        user.setAddress(addr);
        userRepo.save(user);

        // 3. Create Products
        Product p1 = new Product();
        p1.setName("Pizza");
        p1.setPrice(300);

        Product p2 = new Product();
        p2.setName("Burger");
        p2.setPrice(150);

        productRepo.saveAll(List.of(p1, p2));

        // 4. Create Order (One-to-Many & Many-to-Many)
        Order order = new Order();
        order.setOrderNumber("ORD-1001");
        order.setUser(user);  // MANY-TO-ONE
        order.setProducts(List.of(p1, p2)); // MANY-TO-MANY

        orderRepo.save(order);

        System.out.println("✔ Sample data inserted successfully!");
    }
}
