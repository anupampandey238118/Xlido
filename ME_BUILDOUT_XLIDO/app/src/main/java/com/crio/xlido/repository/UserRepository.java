package com.crio.xlido.repository;

import java.util.ArrayList;
import java.util.List;
import com.crio.xlido.entity.User;

public class UserRepository {
    private List<User> userDatabase = new ArrayList<>();
    private int userIdCounter = 1;

    // Method to create a new user
    public int createUser(String email) {
        // Check if user already exists
        for (User user : userDatabase) {
            if (user.getEmail().equals(email)) {
                throw new RuntimeException("User already exists with this email.");
            }
        }

        // Create a new user and add it to the list
        User newUser = new User(email, userIdCounter);
        userDatabase.add(newUser);
        return userIdCounter++;
    }

    // Method to check if a user exists by ID
    public boolean doesUserExist(int userId) {
        for (User user : userDatabase) {
            if (user.getUserId() == userId) {
                return true;
            }
        }
        return false;
    }   
    
    // Reset the repository by clearing the user data and resetting the userIdCounter
    public void reset() {
        userDatabase.clear();
        userIdCounter = 1;
    }
    
}
