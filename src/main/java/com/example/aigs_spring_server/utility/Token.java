package com.example.aigs_spring_server.utility;

import com.example.aigs_spring_server.user.User;
import com.example.aigs_spring_server.user.UserController;
import com.example.aigs_spring_server.user.UserRepository;

import java.util.List;

/**
 * A class that provides helper functions for dealing with tokens
 */
public class Token {

    /**
     * Create a token. A token is just a large, secret number.
     */
    public static String generate() {
        long tokenAsLong = (long) (Math.random() * Long.MAX_VALUE);
        return Long.toHexString(tokenAsLong);
    }

    public static boolean validate(String token) {
        boolean valid = false;
        UserRepository repository = UserController.getRepository();
        try {
            Long.parseLong(token, 16);

            List<User> users = repository.findByToken(token); // Should be only one
            valid = (users.size() > 0);

        } catch (NumberFormatException e) {
        }
        return valid;
    }
}
