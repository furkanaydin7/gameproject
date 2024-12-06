package com.example.aigs_spring_server.utility;

import com.example.aigs_spring_server.user.User;
import com.example.aigs_spring_server.user.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Initializer {
    private static final Logger log = LoggerFactory.getLogger(Initializer.class);

    @Bean
    CommandLineRunner initDatabase(UserRepository ur) {

        return args -> {
            User brad = new User("Brad", "woof");
            log.info("Preloading " + ur.save(brad));
        };

    }
}
