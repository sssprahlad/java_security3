package org.example.security3.service;

import org.example.security3.entity.UsersData;
import org.example.security3.repository.UserJpaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AdminUserInitializer {

    @Bean
    public CommandLineRunner createAdminUser(UserJpaRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.findByUsername("admin").isEmpty()) {
                UsersData admin = new UsersData();
                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("admin1234"));
                admin.setRole("ROLE_ADMIN");
                userRepository.save(admin);
                System.out.println("Default admin user created!");
            }
            if (userRepository.findByUsername("user").isEmpty()) {
                UsersData user = new UsersData();
                user.setUsername("user");
                user.setPassword(passwordEncoder.encode("user1234"));
                user.setRole("ROLE_USER");
                userRepository.save(user);
                System.out.println("Default user created!");
            }
        };
    }
}
