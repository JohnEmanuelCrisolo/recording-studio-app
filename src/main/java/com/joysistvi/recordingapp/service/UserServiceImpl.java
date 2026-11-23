
package com.joysistvi.recordingapp.service;

import com.joysistvi.recordingapp.model.User;
import com.joysistvi.recordingapp.repository.UserRepository;

import org.mindrot.jbcrypt.BCrypt;

import java.util.Collections;
import java.util.List;

public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public List<User> getAllActiveUsers() {
        return userRepository.findAllActive();
    }

    @Override
    public List<User> getAllArchivedUsers() {
        return userRepository.findAllArchived();
    }

    @Override
    public boolean createUser(String username, String password, String email) {

        if (username == null || username.trim().isEmpty()) {
            System.out.println("Username cannot be empty.");
            return false;
        }

        if (email == null || email.trim().isEmpty() ||
                !email.contains("@") || !email.contains(".")) {
            System.out.println("Please enter a valid email");
            return false;
        }

        if (password == null || password.length() < 6) {
            System.out.println("Password must be at least 6 characters long.");
            return false;
        }

        String cleanUsername = username.trim();
        String cleanEmail = email.trim();
        String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());

        User user = new User(cleanUsername, hashedPassword, cleanEmail, "user");
        return userRepository.save(user);
    }

    @Override
    public boolean updateUser(int id, String username, String email) {

        if (id <= 0) {
            System.out.println("User ID must be positive.");
            return false;
        }

        if (username == null || username.trim().isEmpty()) {
            System.out.println("Username cannot be empty.");
            return false;
        }

        if (email == null || email.trim().isEmpty() ||
                !email.contains("@") || !email.contains(".")) {
            System.out.println("Please enter a valid email");
            return false;
        }

        User user = new User(id, username.trim(), null, email.trim(), null, false);
        return userRepository.update(user);
    }

    @Override
    public boolean deleteUser(int id) {

        if (id <= 0) {
            System.out.println("Please enter a valid user id (positive)");
            return false;
        }

        return userRepository.deleteById(id);
    }

    @Override
    public boolean archiveUser(int id) {

        if (id <= 0) {
            System.out.println("User ID must be positive.");
            return false;
        }

        return userRepository.archiveById(id);
    }

    @Override
    public boolean restoreUser(int id) {

        if (id <= 0) {
            System.out.println("Please enter a valid user id (positive)");
            return false;
        }

        return userRepository.restoreById(id);
    }

    @Override
    public List<User> searchUsers(String keyword) {

        if (keyword == null || keyword.trim().isEmpty()) {
            System.out.println("Search keyword cannot be empty.");
            return Collections.emptyList();
        }

        return userRepository.searchByUsername(keyword);
    }

    @Override
    public boolean loginUser(String username, String password) {

        if (username == null || username.trim().isEmpty()) {
            System.out.println("Username or Password cannot be empty");
            return false;
        }

        if (password == null || password.isEmpty()) {
            System.out.println("Username or password cannot be empty");
            return false;
        }

        String cleanUsername = username.trim();
        User user = userRepository.findByUsername(cleanUsername);

        if (user == null) {
            System.out.println("Incorrect username or password.");
            return false;
        }

        if (BCrypt.checkpw(password, user.getPassword())) {
            System.out.println("Login successful!");
            return true;
        } else {
            System.out.println("Incorrect username or password.");
            return false;
        }
    }
    @Override
    public User findUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }

}
