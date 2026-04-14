package com.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.entities.User;
import com.repositories.UserRepository;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository repository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        User mgm = new User();
        mgm.setEmail("mgm@mgm.com");
        
        // NUNCA guardes "pedro123" directamente. Se debe encriptar:
        mgm.setPassword(passwordEncoder.encode("test")); 
        mgm.setRole("USER");

        repository.save(mgm);
        System.out.println("Usuario mgm guardado con éxito.");
    }
}