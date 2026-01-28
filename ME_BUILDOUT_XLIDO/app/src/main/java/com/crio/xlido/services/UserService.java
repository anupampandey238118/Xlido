package com.crio.xlido.services;

import com.crio.xlido.repository.UserRepository;

public class UserService {
    private UserRepository userRepository;

    // Constructor to inject UserRepository
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Method to create a user
    public void createUser(String email, String password) {
        int userId = userRepository.createUser(email);
        // Print the User ID after creation
        System.out.println("User ID: " + userId);
    }
    
    public UserRepository getUserRepository() {
        return userRepository;
    }
}
