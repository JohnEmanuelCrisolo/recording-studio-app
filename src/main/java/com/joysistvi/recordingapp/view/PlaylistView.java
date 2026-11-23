package com.joysistvi.recordingapp.view;

import com.joysistvi.recordingapp.model.Playlist;
import com.joysistvi.recordingapp.service.PlaylistService;

import java.util.List;
import java.util.Scanner;

public class PlaylistView {

    private final PlaylistService playlistService;
    private final Scanner scanner;

    public PlaylistView(PlaylistService playlistService, Scanner scanner) {
        this.playlistService = playlistService;
        this.scanner = scanner;
    }

    public void displayAllPlaylists() {

        List<Playlist> playlists = playlistService.getAllActivePlaylists();

        System.out.println("\n----- Playlists -----");
        System.out.printf("%-4s %-25s %-25s %-20s%n",
                "ID", "Name", "Date Created", "Username");

        if (playlists == null || playlists.isEmpty()) {
            System.out.println("No active playlists found...");
            return;
        }

        for (Playlist playlist : playlists) {

            System.out.printf("%-4d %-25s %-25s %-20s%n",
                    playlist.getId(),
                    playlist.getName(),
                    playlist.getDateCreated(),
                    playlist.getUsername());
        }
    }

    private void displayAllArchivedPlaylists() {

        List<Playlist> playlists = playlistService.getAllArchivedPlaylists();

        System.out.println("\n----- Archived Playlists -----");
        System.out.printf("%-4s %-25s %-25s %-20s%n",
                "ID", "Name", "Date Created", "Username");

        if (playlists == null || playlists.isEmpty()) {
            System.out.println("No archived playlists found...");
            return;
        }

        for (Playlist playlist : playlists) {

            System.out.printf("%-4d %-25s %-25s %-20s%n",
                    playlist.getId(),
                    playlist.getName(),
                    playlist.getDateCreated(),
                    playlist.getUsername());
        }
    }

    public void createPlaylist() {

        System.out.println("\n----- Create New Playlist -----");

        System.out.print("Enter playlist name: ");
        String name = scanner.nextLine();

        System.out.print("Enter user ID: ");
        int userId = promptForInt();

        boolean created = playlistService.createPlaylist(name, userId);

        if (created) {
            System.out.println("Playlist: " + name.trim() + " created successfully!");
            displayAllPlaylists();
        } else {
            System.out.println("Playlist creation failed.");
        }
    }

    public void updatePlaylist() {

        displayAllPlaylists();

        System.out.println("\n----- Update Playlist -----");

        System.out.print("Enter playlist ID: ");
        int id = promptForInt();

        System.out.print("Enter new playlist name: ");
        String name = scanner.nextLine();

        System.out.print("Enter new user ID: ");
        int userId = promptForInt();

        boolean updated = playlistService.updatePlaylist(id, name, userId);

        if (updated) {
            System.out.println("Playlist ID " + id + " updated successfully!");
            displayAllPlaylists();
        } else {
            System.out.println("No playlist found with ID " + id + ".");
        }
    }

    public void deletePlaylist() {

        displayAllPlaylists();

        System.out.println("\n----- Delete Playlist -----");

        System.out.print("Enter playlist ID: ");
        int id = promptForInt();

        boolean deleted = playlistService.deletePlaylist(id);

        if (deleted) {
            System.out.println("Playlist ID " + id + " deleted successfully!");
            displayAllPlaylists();
        } else {
            System.out.println("No playlist found with ID " + id + ".");
        }
    }

    public void archivePlaylist() {

        displayAllPlaylists();

        System.out.println("\n----- Archive Playlist -----");

        System.out.print("Enter playlist ID: ");
        int id = promptForInt();

        boolean archived = playlistService.archivePlaylist(id);

        if (archived) {
            System.out.println("Playlist ID " + id + " archived successfully!");
            displayAllPlaylists();
        } else {
            System.out.println("No playlist found with ID " + id + ".");
        }
    }

    public void restorePlaylist() {

        displayAllArchivedPlaylists();

        List<Playlist> playlists = playlistService.getAllArchivedPlaylists();

        if (playlists == null || playlists.isEmpty()) {
            return;
        }

        System.out.println("\n----- Restore Playlist -----");

        System.out.print("Enter playlist ID: ");
        int id = promptForInt();

        boolean restored = playlistService.restorePlaylist(id);

        if (restored) {
            System.out.println("Playlist ID " + id + " restored successfully!");
            displayAllPlaylists();
        } else {
            System.out.println("No archived playlist found with ID " + id + ".");
        }
    }

    public void searchPlaylists() {

        System.out.println("\n----- Search Playlists -----");

        System.out.print("Enter playlist name: ");
        String keyword = scanner.nextLine();

        List<Playlist> playlists = playlistService.searchPlaylists(keyword);

        System.out.println("\n----- Search Playlists (Keyword: '" +
                keyword.trim() + "') -----");

        System.out.printf("%-4s %-25s %-25s %-20s%n",
                "ID", "Name", "Date Created", "Username");

        if (playlists.isEmpty()) {
            System.out.println("No playlists found.");
            return;
        }

        for (Playlist playlist : playlists) {

            System.out.printf("%-4d %-25s %-25s %-20s%n",
                    playlist.getId(),
                    playlist.getName(),
                    playlist.getDateCreated(),
                    playlist.getUsername());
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

    public void handleMenu() {

        while (true) {

            System.out.println("\n===== Playlist Management =====");
            System.out.println("1. View Playlists");
            System.out.println("2. Create Playlist");
            System.out.println("3. Update Playlist");
            System.out.println("4. Search Playlist");
            System.out.println("5. Archive Playlist");
            System.out.println("6. Restore Playlist");
            System.out.println("7. Delete Playlist");
            System.out.println("0. Back");
            System.out.print("Enter choice: ");

            int choice = promptForInt();

            switch (choice) {
                case 1:
                    displayAllPlaylists();
                    break;
                case 2:
                    createPlaylist();
                    break;
                case 3:
                    updatePlaylist();
                    break;
                case 4:
                    searchPlaylists();
                    break;
                case 5:
                    archivePlaylist();
                    break;
                case 6:
                    restorePlaylist();
                    break;
                case 7:
                    deletePlaylist();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

}