
package com.joysistvi.recordingapp.view;

import com.joysistvi.recordingapp.model.Album;
import com.joysistvi.recordingapp.service.AlbumService;

import java.util.List;
import java.util.Scanner;

public class AlbumView {

    private final AlbumService albumService;
    private final Scanner scanner;

    public AlbumView(AlbumService albumService, Scanner scanner) {
        this.albumService = albumService;
        this.scanner = scanner;
    }

    public void displayAllAlbums() {

        List<Album> albums = albumService.getAllActiveAlbums();

        System.out.println("\n----- Albums -----");
        System.out.printf("%-4s %-20s %-8s %-20s%n", "ID", "Name", "Year", "Artist");

        if (albums == null || albums.isEmpty()) {
            System.out.println("No active albums found... ");
            return;
        }

        for (Album album : albums) {

            System.out.printf("%-4d %-20s %-8d %-20s%n",
                    album.getId(),
                    album.getName(),
                    album.getYear(),
                    album.getArtistName());
        }
    }

    private void displayAllArchivedAlbums() {

        List<Album> albums = albumService.getAllArchivedAlbums();

        System.out.println("\n----- Archived Albums -----");
        System.out.printf("%-4s %-20s %-8s %-20s%n", "ID", "Name", "Year", "Artist");

        if (albums == null || albums.isEmpty()) {
            System.out.println("No archived albums found... ");
            return;
        }

        for (Album album : albums) {

            System.out.printf("%-4d %-20s %-8d %-20s%n",
                    album.getId(),
                    album.getName(),
                    album.getYear(),
                    album.getArtistName());
        }
    }

    public void createAlbum() {

        System.out.println("\n----- Create new album -----");

        System.out.print("Enter album name: ");
        String name = scanner.nextLine();

        System.out.print("Enter release year: ");
        int year = scanner.nextInt();

        System.out.print("Enter artist ID: ");
        int artistId = scanner.nextInt();
        scanner.nextLine();

        boolean created = albumService.createAlbum(name, year, artistId);

        if (created) {
            System.out.println("Album: " + name.trim() + " created successfully!");
            displayAllAlbums();
        } else {
            System.out.println("Album creation failed.");
        }
    }

    public void updateAlbum() {

        displayAllAlbums();

        System.out.println("\n----- Update Album -----");

        System.out.print("Enter album ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter new album name: ");
        String name = scanner.nextLine();

        System.out.print("Enter new release year: ");
        int year = scanner.nextInt();

        System.out.print("Enter new artist ID: ");
        int artistId = scanner.nextInt();
        scanner.nextLine();

        boolean updated = albumService.updateAlbum(id, name, year, artistId);

        if (updated) {
            System.out.println("Album ID " + id + " updated successfully!");
            displayAllAlbums();
        } else {
            System.out.println("No album found with ID " + id + ".");
        }
    }

    public void deleteAlbum() {

        displayAllAlbums();

        System.out.println("\n----- Delete Album -----");
        System.out.print("Enter album ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        boolean deleted = albumService.deleteAlbum(id);

        if (deleted) {
            System.out.println("Album ID " + id + " deleted successfully!");
            displayAllAlbums();
        } else {
            System.out.println("No album found with ID " + id + ".");
        }
    }

    public void archiveAlbum() {

        displayAllAlbums();

        System.out.println("\n----- Archive Album -----");
        System.out.print("Enter album ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        boolean archived = albumService.archiveAlbum(id);

        if (archived) {
            System.out.println("Album ID " + id + " archived successfully!");
            displayAllAlbums();
        } else {
            System.out.println("No album found with ID " + id + ".");
        }
    }

    public void restoreAlbum() {

        displayAllArchivedAlbums();

        List<Album> albums = albumService.getAllArchivedAlbums();

        if (albums == null || albums.isEmpty()) {
            return;
        }

        System.out.println("\n----- Restore Album -----");
        System.out.print("Enter album ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        boolean restored = albumService.restoreAlbum(id);

        if (restored) {
            System.out.println("Album ID " + id + " restored successfully!");
            displayAllAlbums();
        } else {
            System.out.println("No album found with ID " + id + ".");
        }
    }

    public void searchAlbums() {

        System.out.println("\n----- Search Albums -----");
        System.out.print("Enter album name: ");
        String keyword = scanner.nextLine();

        List<Album> albums = albumService.searchAlbums(keyword);

        System.out.println("\n----- Search Album (Keyword: '" +
                keyword.trim() + "') -----");
        System.out.printf("%-4s %-20s %-8s %-20s%n", "ID", "Album Name", "Year", "Artist");

        if (albums.isEmpty()) {
            System.out.println("No album found.");
            return;
        }

        for (Album album : albums) {

            System.out.printf("%-4d %-20s %-8d %-20s%n",
                    album.getId(),
                    album.getName(),
                    album.getYear(),
                    album.getArtistName());
        }
    }
    public void handleMenu() {

        while (true) {

            System.out.println("\n===== Album Management =====");
            System.out.println("1. View Albums");
            System.out.println("2. Create Album");
            System.out.println("3. Update Album");
            System.out.println("4. Search Album");
            System.out.println("5. Archive Album");
            System.out.println("6. Restore Album");
            System.out.println("7. Delete Album");
            System.out.println("0. Back");
            System.out.print("Enter choice: ");

            int choice = forInt();

            switch (choice) {
                case 1:
                    displayAllAlbums();
                    break;
                case 2:
                    createAlbum();
                    break;
                case 3:
                    updateAlbum();
                    break;
                case 4:
                    searchAlbums();
                    break;
                case 5:
                    archiveAlbum();
                    break;
                case 6:
                    restoreAlbum();
                    break;
                case 7:
                    deleteAlbum();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private int forInt() {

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
