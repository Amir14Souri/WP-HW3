package org.example.wp3;

import org.example.wp3.entity.User;
import org.example.wp3.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    @Autowired
    private UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.count() == 0) {
            userRepository.save(User.builder().username("amir").build());
            userRepository.save(User.builder().username("mahdi").build());
            userRepository.save(User.builder().username("saeed").build());
            System.out.println("Users initialized");
        }
    }
}