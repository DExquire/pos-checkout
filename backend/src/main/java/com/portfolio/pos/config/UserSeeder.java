package com.portfolio.pos.config;

import com.portfolio.pos.model.AppUser;
import com.portfolio.pos.model.Role;
import com.portfolio.pos.repo.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

/** Seeds default accounts (both profiles). Passwords are BCrypt-encoded at startup.
 *  Demo credentials:  admin / admin123  (ADMIN),  cashier / cashier123  (USER). */
@Configuration
public class UserSeeder {

    @Bean
    CommandLineRunner seedUsers(UserRepository users, PasswordEncoder encoder) {
        return args -> {
            if (users.count() > 0) return;
            users.save(new AppUser("admin", encoder.encode("admin123"), Role.ADMIN));
            users.save(new AppUser("cashier", encoder.encode("cashier123"), Role.USER));
        };
    }
}
