
package com.joysistvi.recordingapp.view;

import com.joysistvi.recordingapp.model.Album;
import com.joysistvi.recordingapp.service.AlbumService;

import java.util.List;
import java.util.NoSuchElementException;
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
        TableFormatter.printBorder(4, 20, 8, 20);
        TableFormatter.printRow(new int[]{4, 20, 8, 20}, "ID", "Name", "Year", "Artist");
        TableFormatter.printBorder(4, 20, 8, 20);

        if (albums == null || albums.isEmpty()) {
            System.out.println("No active albums found... ");
            TableFormatter.printBorder(4, 20, 8, 20);
            return;
        }

        for (Album album : albums) {

            TableFormatter.printRow(new int[]{4, 20, 8, 20},
                    album.getId(),
                    album.getName(),
                    album.getYear(),
                    album.getArtistName());
        }

        TableFormatter.printBorder(4, 20, 8, 20);
    }

    private void displayAllArchivedAlbums() {

        List<Album> albums = albumService.getAllArchivedAlbums();

        System.out.println("\n----- Archived Albums -----");
        TableFormatter.printBorder(4, 20, 8, 20);
        TableFormatter.printRow(new int[]{4, 20, 8, 20}, "ID", "Name", "Year", "Artist");
        TableFormatter.printBorder(4, 20, 8, 20);

        if (albums == null || albums.isEmpty()) {
            System.out.println("No archived albums found... ");
            TableFormatter.printBorder(4, 20, 8, 20);
            return;
        }

        for (Album album : albums) {

            TableFormatter.printRow(new int[]{4, 20, 8, 20},
                    album.getId(),
                    album.getName(),
                    album.getYear(),
                    album.getArtistName());
        }

        TableFormatter.printBorder(4, 20, 8, 20);
    }

    public void createAlbum() {

        System.out.println("\n----- Create new album -----");

        System.out.print("Enter album name: ");
        String name = scanner.nextLine();

        System.out.print("Enter release year: ");
        int year = promptForInt();

        System.out.print("Enter artist ID: ");
        int artistId = promptForInt();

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
        int id = promptForInt();

        System.out.print("Enter new album name: ");
        String name = scanner.nextLine();

        System.out.print("Enter new release year: ");
        int year = promptForInt();

        System.out.print("Enter new artist ID: ");
        int artistId = promptForInt();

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
        int id = promptForInt();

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
        int id = promptForInt();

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
        int id = promptForInt();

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
        TableFormatter.printBorder(4, 20, 8, 20);
        TableFormatter.printRow(new int[]{4, 20, 8, 20}, "ID", "Album Name", "Year", "Artist");
        TableFormatter.printBorder(4, 20, 8, 20);

        if (albums.isEmpty()) {
            System.out.println("No album found.");
            TableFormatter.printBorder(4, 20, 8, 20);
            return;
        }

        for (Album album : albums) {

            TableFormatter.printRow(new int[]{4, 20, 8, 20},
                    album.getId(),
                    album.getName(),
                    album.getYear(),
                    album.getArtistName());
        }

        TableFormatter.printBorder(4, 20, 8, 20);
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

            int choice = promptForInt();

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

            ConsoleUtil.clearScreen(scanner);
        }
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
