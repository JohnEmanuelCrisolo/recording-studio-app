package com.joysistvi.recordingapp.view;

import com.joysistvi.recordingapp.model.Song;
import com.joysistvi.recordingapp.service.SongService;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class SongView {

    private final SongService songService;
    private final Scanner scanner;

    public SongView(SongService songService, Scanner scanner) {
        this.songService = songService;
        this.scanner = scanner;
    }

    public void displayAllSongs() {

        List<Song> songs = songService.getAllActiveSongs();

        System.out.println("\n----- Songs -----");
        TableFormatter.printBorder(4, 25, 15, 10, 20);
        TableFormatter.printRow(new int[]{4, 25, 15, 10, 20},
                "ID", "Title", "Genre", "Length", "Album");
        TableFormatter.printBorder(4, 25, 15, 10, 20);

        if (songs == null || songs.isEmpty()) {
            System.out.println("No active songs found...");
            TableFormatter.printBorder(4, 25, 15, 10, 20);
            return;
        }

        for (Song song : songs) {

            TableFormatter.printRow(new int[]{4, 25, 15, 10, 20},
                    song.getId(),
                    song.getTitle(),
                    song.getGenre(),
                    song.getLength(),
                    song.getAlbumName());
        }

        TableFormatter.printBorder(4, 25, 15, 10, 20);
    }

    private void displayAllArchivedSongs() {

        List<Song> songs = songService.getAllArchivedSongs();

        System.out.println("\n----- Archived Songs -----");
        TableFormatter.printBorder(4, 25, 15, 10, 20);
        TableFormatter.printRow(new int[]{4, 25, 15, 10, 20},
                "ID", "Title", "Genre", "Length", "Album");
        TableFormatter.printBorder(4, 25, 15, 10, 20);

        if (songs == null || songs.isEmpty()) {
            System.out.println("No archived songs found...");
            TableFormatter.printBorder(4, 25, 15, 10, 20);
            return;
        }

        for (Song song : songs) {

            TableFormatter.printRow(new int[]{4, 25, 15, 10, 20},
                    song.getId(),
                    song.getTitle(),
                    song.getGenre(),
                    song.getLength(),
                    song.getAlbumName());
        }

        TableFormatter.printBorder(4, 25, 15, 10, 20);
    }

    public void createSong() {

        System.out.println("\n----- Create New Song -----");

        System.out.print("Enter song title: ");
        String title = scanner.nextLine();

        System.out.print("Enter song genre: ");
        String genre = scanner.nextLine();

        System.out.print("Enter song length (mm:ss): ");
        String length = scanner.nextLine();

        System.out.print("Enter album ID: ");
        int albumId = promptForInt();

        boolean created = songService.createSong(title, genre, length, albumId);

        if (created) {
            System.out.println("Song: " + title.trim() + " created successfully!");
            displayAllSongs();
        } else {
            System.out.println("Song creation failed.");
        }
    }

    public void updateSong() {

        displayAllSongs();

        System.out.println("\n----- Update Song -----");

        System.out.print("Enter song ID: ");
        int id = promptForInt();

        System.out.print("Enter new song title: ");
        String title = scanner.nextLine();

        System.out.print("Enter new song genre: ");
        String genre = scanner.nextLine();

        System.out.print("Enter new song length (mm:ss): ");
        String length = scanner.nextLine();

        System.out.print("Enter new album ID: ");
        int albumId = promptForInt();

        boolean updated = songService.updateSong(id, title, genre, length, albumId);

        if (updated) {
            System.out.println("Song ID " + id + " updated successfully!");
            displayAllSongs();
        } else {
            System.out.println("No song found with ID " + id + ".");
        }
    }

    public void deleteSong() {

        displayAllSongs();

        System.out.println("\n----- Delete Song -----");

        System.out.print("Enter song ID: ");
        int id = promptForInt();

        boolean deleted = songService.deleteSong(id);

        if (deleted) {
            System.out.println("Song ID " + id + " deleted successfully!");
            displayAllSongs();
        } else {
            System.out.println("No song found with ID " + id + ".");
        }
    }

    public void archiveSong() {

        displayAllSongs();

        System.out.println("\n----- Archive Song -----");

        System.out.print("Enter song ID: ");
        int id = promptForInt();

        boolean archived = songService.archiveSong(id);

        if (archived) {
            System.out.println("Song ID " + id + " archived successfully!");
            displayAllSongs();
        } else {
            System.out.println("No song found with ID " + id + ".");
        }
    }

    public void restoreSong() {

        displayAllArchivedSongs();

        List<Song> songs = songService.getAllArchivedSongs();

        if (songs == null || songs.isEmpty()) {
            return;
        }

        System.out.println("\n----- Restore Song -----");

        System.out.print("Enter song ID: ");
        int id = promptForInt();

        boolean restored = songService.restoreSong(id);

        if (restored) {
            System.out.println("Song ID " + id + " restored successfully!");
            displayAllSongs();
        } else {
            System.out.println("No archived song found with ID " + id + ".");
        }
    }

    public void searchSongs() {

        System.out.println("\n----- Search Songs -----");

        System.out.print("Enter song title: ");
        String keyword = scanner.nextLine();

        List<Song> songs = songService.searchSongs(keyword);

        System.out.println("\n----- Search Songs (Keyword: '" +
                keyword.trim() + "') -----");

        TableFormatter.printBorder(4, 25, 15, 10, 20);
        TableFormatter.printRow(new int[]{4, 25, 15, 10, 20},
                "ID", "Title", "Genre", "Length", "Album");
        TableFormatter.printBorder(4, 25, 15, 10, 20);

        if (songs.isEmpty()) {
            System.out.println("No songs found.");
            TableFormatter.printBorder(4, 25, 15, 10, 20);
            return;
        }

        for (Song song : songs) {

            TableFormatter.printRow(new int[]{4, 25, 15, 10, 20},
                    song.getId(),
                    song.getTitle(),
                    song.getGenre(),
                    song.getLength(),
                    song.getAlbumName());
        }

        TableFormatter.printBorder(4, 25, 15, 10, 20);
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

    public void handleMenu() {

        while (true) {

            System.out.println("\n===== Song Management =====");
            System.out.println("1. View Songs");
            System.out.println("2. Create Song");
            System.out.println("3. Update Song");
            System.out.println("4. Search Song");
            System.out.println("5. Archive Song");
            System.out.println("6. Restore Song");
            System.out.println("7. Delete Song");
            System.out.println("0. Back");
            System.out.print("Enter choice: ");

            int choice = promptForInt();

            switch (choice) {
                case 1:
                    displayAllSongs();
                    break;
                case 2:
                    createSong();
                    break;
                case 3:
                    updateSong();
                    break;
                case 4:
                    searchSongs();
                    break;
                case 5:
                    archiveSong();
                    break;
                case 6:
                    restoreSong();
                    break;
                case 7:
                    deleteSong();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

            ConsoleUtil.clearScreen(scanner);
        }
    }

}
