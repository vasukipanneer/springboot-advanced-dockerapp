package com.example.demo;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository repo;

    public DataInitializer(UserRepository repo) {
        this.repo = repo;
    }

    @Override
    public void run(String... args) {

        if (repo.count() == 0) {
            repo.save(new User("Vasu", "vasu@gmail.com"));
            repo.save(new User("Docker User", "docker@test.com"));
            repo.save(new User("Spring Boot", "spring@test.com"));
        }
    }
}