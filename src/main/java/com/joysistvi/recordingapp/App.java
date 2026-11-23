package com.joysistvi.recordingapp;

import java.util.Scanner;

import com.joysistvi.recordingapp.config.DbConnection;

import com.joysistvi.recordingapp.model.User;

import com.joysistvi.recordingapp.repository.*;
import com.joysistvi.recordingapp.service.*;
import com.joysistvi.recordingapp.view.*;

public class App {

    private final Scanner scanner;

    private final SongView songView;
    private final ArtistView artistView;
    private final AlbumView albumView;
    private final UserView userView;
    private final PlaylistView playlistView;

    private final UserService userService;

    private User currentUser;

    public App() {

        scanner = new Scanner(System.in);

        DbConnection dbConnection = new DbConnection();

        // Songs
        SongRepository songRepository = new SongRepositoryImpl(dbConnection);
        SongService songService = new SongServiceImpl(songRepository);
        songView = new SongView(songService, scanner);

        // Artists
        ArtistRepository artistRepository = new ArtistRepositoryImpl(dbConnection);
        ArtistService artistService = new ArtistServiceImpl(artistRepository);
        artistView = new ArtistView(artistService, scanner);

        // Albums
        AlbumRepository albumRepository = new AlbumRepositoryImpl(dbConnection);
        AlbumService albumService = new AlbumServiceImpl(albumRepository);
        albumView = new AlbumView(albumService, scanner);

        // Users
        UserRepository userRepository = new UserRepositoryImpl(dbConnection);
        userService = new UserServiceImpl(userRepository);
        userView = new UserView(userService, scanner);

        // Playlists
        PlaylistRepository playlistRepository = new PlaylistRepositoryImpl(dbConnection);
        PlaylistService playlistService = new PlaylistServiceImpl(playlistRepository);
        playlistView = new PlaylistView(playlistService, scanner);
    }

    public static void main(String[] args) {

        App app = new App();
        app.run();
    }

    public void run() {

        while (true) {

            showAuthMenuAndAuthenticate();

            if (currentUser != null) {
                dashboard();
            }
        }
    }

    private void showAuthMenuAndAuthenticate() {

        while (currentUser == null) {

            System.out.println("\n===== Recording Studio Application =====");
            System.out.println("1. Login");
            System.out.println("2. Register");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            int choice = promptForInt();

            switch (choice) {

                case 1:
                    login();
                    break;

                case 2:
                    userView.createUser();
                    break;

                case 0:
                    System.out.println("Exiting application...");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void login() {

        System.out.println("\n----- User Login -----");

        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        if (userService.loginUser(username, password)) {

            currentUser = userService.findUserByUsername(username);
        }
    }

    private void dashboard() {

        while (currentUser != null) {

            System.out.println("\n===== Recording Studio Dashboard =====");
            System.out.println("Logged in as: " + currentUser.getUsername());
            System.out.println("1. Song Management");
            System.out.println("2. Artist Management");
            System.out.println("3. Album Management");
            System.out.println("4. User Management");
            System.out.println("5. Playlist Management");
            System.out.println("0. Logout");
            System.out.print("Enter choice: ");

            int choice = promptForInt();

            switch (choice) {

                case 1:
                    songView.handleMenu();
                    break;

                case 2:
                    artistView.handleMenu();
                    break;

                case 3:
                    albumView.handleMenu();
                    break;

                case 4:
                    userView.handleMenu();
                    break;

                case 5:
                    playlistView.handleMenu();
                    break;

                case 0:
                    currentUser = null;
                    System.out.println("Logged out successfully.");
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