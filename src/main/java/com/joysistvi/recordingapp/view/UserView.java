
package com.joysistvi.recordingapp.view;

import com.joysistvi.recordingapp.model.User;
import com.joysistvi.recordingapp.service.UserService;

import java.util.List;
import java.util.Scanner;

public class UserView {

    private final UserService userService;
    private final Scanner scanner;

    public UserView(UserService userService, Scanner scanner) {
        this.userService = userService;
        this.scanner = scanner;
    }

    public void displayAllUsers() {

        List<User> users = userService.getAllActiveUsers();

        System.out.println("\n----- Users -----");
        System.out.printf("%-4s %-20s %-30s %-15s%n",
                "ID", "Username", "Email", "Role");

        if (users == null || users.isEmpty()) {
            System.out.println("No active users found... ");
            return;
        }

        for (User user : users) {

            System.out.printf("%-4d %-20s %-30s %-15s%n",
                    user.getId(),
                    user.getUsername(),
                    user.getEmail(),
                    user.getRole());
        }
    }

    private void displayAllArchivedUsers() {

        List<User> users = userService.getAllArchivedUsers();

        System.out.println("\n----- Archived Users -----");
        System.out.printf("%-4s %-20s %-30s %-15s%n",
                "ID", "Username", "Email", "Role");

        if (users == null || users.isEmpty()) {
            System.out.println("No archived users found... ");
            return;
        }

        for (User user : users) {

            System.out.printf("%-4d %-20s %-30s %-15s%n",
                    user.getId(),
                    user.getUsername(),
                    user.getEmail(),
                    user.getRole());
        }
    }

    public void createUser() {

        System.out.println("\n----- Register User -----");

        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        boolean created = userService.createUser(username, password, email);

        if (created) {
            System.out.println("User: " + username.trim() + " created successfully!");
            displayAllUsers();
        } else {
            System.out.println("User creation failed.");
        }
    }

    public void updateUser() {

        displayAllUsers();

        System.out.println("\n----- Update User -----");

        System.out.print("Enter user ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter new username: ");
        String username = scanner.nextLine();

        System.out.print("Enter new email: ");
        String email = scanner.nextLine();

        boolean updated = userService.updateUser(id, username, email);

        if (updated) {
            System.out.println("User ID " + id + " updated successfully!");
            displayAllUsers();
        } else {
            System.out.println("No user found with ID " + id + ".");
        }
    }

    public void deleteUser() {

        displayAllUsers();

        System.out.println("\n----- Delete User -----");
        System.out.print("Enter user ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        boolean deleted = userService.deleteUser(id);

        if (deleted) {
            System.out.println("User ID " + id + " deleted successfully!");
            displayAllUsers();
        } else {
            System.out.println("No user found with ID " + id + ".");
        }
    }

    public void archiveUser() {

        displayAllUsers();

        System.out.println("\n----- Archive User -----");
        System.out.print("Enter user ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        boolean archived = userService.archiveUser(id);

        if (archived) {
            System.out.println("User ID " + id + " archived successfully!");
            displayAllUsers();
        } else {
            System.out.println("No user found with ID " + id + ".");
        }
    }

    public void restoreUser() {

        displayAllArchivedUsers();

        List<User> users = userService.getAllArchivedUsers();

        if (users == null || users.isEmpty()) {
            return;
        }

        System.out.println("\n----- Restore User -----");
        System.out.print("Enter user ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        boolean restored = userService.restoreUser(id);

        if (restored) {
            System.out.println("User ID " + id + " restored successfully!");
            displayAllUsers();
        } else {
            System.out.println("No user found with ID " + id + ".");
        }
    }

    public void searchUsers() {

        System.out.println("\n----- Search Users -----");
        System.out.print("Enter username: ");
        String keyword = scanner.nextLine();

        List<User> users = userService.searchUsers(keyword);

        System.out.println("\n----- Search Users (Keyword: '" +
                keyword.trim() + "') -----");
        System.out.printf("%-4s %-20s %-30s %-15s%n",
                "ID", "Username", "Email", "Role");

        if (users.isEmpty()) {
            System.out.println("No users found.");
            return;
        }

        for (User user : users) {

            System.out.printf("%-4d %-20s %-30s %-15s%n",
                    user.getId(),
                    user.getUsername(),
                    user.getEmail(),
                    user.getRole());
        }
    }

    public void loginUser() {

        System.out.println("\n----- User Login -----");

        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        userService.loginUser(username, password);
    }
    public void handleMenu() {

        while (true) {

            System.out.println("\n===== User Management =====");
            System.out.println("1. View Users");
            System.out.println("2. Create User");
            System.out.println("3. Update User");
            System.out.println("4. Search User");
            System.out.println("5. Archive User");
            System.out.println("6. Restore User");
            System.out.println("7. Delete User");
            System.out.println("0. Back");
            System.out.print("Enter choice: ");

            int choice = promptForInt();

            switch (choice) {
                case 1:
                    displayAllUsers();
                    break;
                case 2:
                    createUser();
                    break;
                case 3:
                    updateUser();
                    break;
                case 4:
                    searchUsers();
                    break;
                case 5:
                    archiveUser();
                    break;
                case 6:
                    restoreUser();
                    break;
                case 7:
                    deleteUser();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private int promptForInt() {

        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number.");
            scanner.nextLine();
            System.out.print("Try again: ");
        }

        int number = scanner.nextInt();
        scanner.nextLine();

        return number;
    }

}
