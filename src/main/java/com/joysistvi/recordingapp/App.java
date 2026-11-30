package com.joysistvi.recordingapp;
import java.util.NoSuchElementException;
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
        playlistView = new PlaylistView(playlistService, scanner, songView);
    }

    public static void main(String[] args) {

        App app = new App();
        app.run();
    }

    public void run() {
        try {
            while (true) {
                showAuthMenuAndAuthenticate();

                if (currentUser != null) {
                    clearScreen();
                    dashboard();
                }
            }
        } catch (NoSuchElementException e) {
            System.out.println("\nInput ended. Closing application.");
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
                    if (currentUser == null) {
                        clearScreen();
                    }
                    break;

                case 2:
                    userView.createUser();
                    clearScreen();
                    break;

                case 0:
                    System.out.println("Exiting application...");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
                    clearScreen();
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

            currentUser = userService.findUserByUsername(username.trim());
        }
    }

    private void dashboard() {

        while (currentUser != null) {

            boolean admin = isAdmin();
            boolean user = isUser();

            if (!admin && !user) {
                System.out.println("Unknown role. Please log in again.");
                currentUser = null;
                clearScreen();
                return;
            }

            System.out.println(admin ? "\n===== ADMIN DASHBOARD =====" : "\n===== USER DASHBOARD =====");
            System.out.println("Logged in as: " + currentUser.getUsername()
                    + " (" + currentUser.getRole().trim().toUpperCase() + ")");

            if (admin) {
                System.out.println("1. Manage Artists");
                System.out.println("2. Manage Albums");
                System.out.println("3. Manage Songs");
                System.out.println("4. Manage Users");
            } else {
                System.out.println("1. Browse Artists, Albums, Songs");
                System.out.println("2. Search Songs");
                System.out.println("3. Manage Playlist");
                System.out.println("4. Add / Remove Songs in Playlist");
            }

            System.out.println("0. Logout");
            System.out.print("Enter choice: ");

            int choice = promptForInt();

            switch (choice) {

                case 1:
                    if (admin) {
                        artistView.handleMenu();
                    } else {
                        browseCatalog();
                    }
                    break;

                case 2:
                    if (admin) {
                        albumView.handleMenu();
                    } else {
                        songView.searchSongs();
                    }
                    break;

                case 3:
                    if (admin) {
                        songView.handleMenu();
                    } else {
                        playlistView.handleMenu();
                    }
                    break;

                case 4:
                    if (admin) {
                        userView.handleMenu();
                    } else {
                        playlistView.managePlaylistSongs();
                    }
                    break;

                case 0:
                    currentUser = null;
                    System.out.println("Logged out successfully.");
                    clearScreen();
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

            clearScreen();
        }
    }

    private void browseCatalog() {

        while (true) {
            System.out.println("\n===== Browse Catalog =====");
            System.out.println("1. Browse Artists");
            System.out.println("2. Browse Albums");
            System.out.println("3. Browse Songs");
            System.out.println("0. Back");
            System.out.print("Enter choice: ");

            int choice = promptForInt();

            switch (choice) {
                case 1:
                    artistView.displayAllArtists();
                    break;
                case 2:
                    albumView.displayAllAlbums();
                    break;
                case 3:
                    songView.displayAllSongs();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

            clearScreen();
        }
    }

    private boolean isAdmin() {
        return currentUser != null
                && currentUser.getRole() != null
                && currentUser.getRole().trim().equalsIgnoreCase("admin");
    }

    private boolean isUser() {
        return currentUser != null
                && currentUser.getRole() != null
                && currentUser.getRole().trim().equalsIgnoreCase("user");
    }

    private void clearScreen() {
        ConsoleUtil.clearScreen(scanner);
    }

    private int promptForInt() {
        while (true) {
            if (!scanner.hasNextLine()) {
                throw new NoSuchElementException("Input ended");
            }

            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                System.out.print("Try again: ");
            }
        }
    }

}
