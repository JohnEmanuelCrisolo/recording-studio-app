
package com.joysistvi.recordingapp.view;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

import com.joysistvi.recordingapp.model.Artists;
import com.joysistvi.recordingapp.service.ArtistService;

public class ArtistView {

    private final ArtistService artistService;
    private final Scanner scanner;

    public ArtistView(ArtistService artistService, Scanner scanner) {
        this.artistService = artistService;
        this.scanner = scanner;
    }

    public void displayAllArtists() {

        List<Artists> artists = artistService.getAllActiveArtists();

        System.out.println("\n----- Artists -----");
        TableFormatter.printBorder(4, 25);
        TableFormatter.printRow(new int[]{4, 25}, "ID", "Artist Name");
        TableFormatter.printBorder(4, 25);

        if (artists == null || artists.isEmpty()) {
            System.out.println("No active artists found... ");
            TableFormatter.printBorder(4, 25);
            return;
        }

        for (Artists artist : artists) {

            TableFormatter.printRow(new int[]{4, 25}, artist.getID(), artist.getName());
        }

        TableFormatter.printBorder(4, 25);
    }

    private void displayAllArchivedArtists() {

        List<Artists> artists = artistService.getAllArchivedArtists();

        System.out.println("\n----- Archived Artists -----");
        TableFormatter.printBorder(4, 25);
        TableFormatter.printRow(new int[]{4, 25}, "ID", "Artist Name");
        TableFormatter.printBorder(4, 25);

        if (artists == null || artists.isEmpty()) {
            System.out.println("No archived artists found... ");
            TableFormatter.printBorder(4, 25);
            return;
        }

        for (Artists artist : artists) {

            TableFormatter.printRow(new int[]{4, 25}, artist.getID(), artist.getName());
        }

        TableFormatter.printBorder(4, 25);
    }

    public void createArtist() {

        System.out.println("\n----- Create new artists -----");
        System.out.print("Enter artist name: ");
        String name = scanner.nextLine();

        boolean created = artistService.createArtist(name);

        if (created) {
            System.out.println("Artist " + name.trim() + " is created successfully");
            displayAllArtists();
        } else {
            System.out.println("Artist creation failed");
        }
    }

    public void updateArtist() {

        displayAllArtists();

        System.out.println("\n----- Update Artist -----");
        System.out.print("Enter artist ID: ");
        int id = promptForInt();

        System.out.print("Enter new artist name: ");
        String name = scanner.nextLine();

        boolean updated = artistService.updateArtist(id, name);

        if (updated) {
            System.out.println("Artist ID " + id + " updated successfully!");
            displayAllArtists();
        } else {
            System.out.println("No artist found with ID " + id + ".");
        }
    }

    public void deleteArtist() {

        displayAllArtists();

        System.out.println("\n----- Delete Artist -----");
        System.out.print("Enter artist ID: ");
        int id = promptForInt();

        boolean deleted = artistService.deleteArtist(id);

        if (deleted) {
            System.out.println("Artist ID " + id + " deleted successfully!");
            displayAllArtists();
        } else {
            System.out.println("No artist found with ID " + id + ".");
        }
    }

    public void archiveArtist() {

        displayAllArtists();

        System.out.println("\n----- Archive Artist -----");
        System.out.print("Enter artist ID: ");
        int id = promptForInt();

        boolean archived = artistService.archiveArtist(id);

        if (archived) {
            System.out.println("Artist ID " + id + " archived successfully!");
            displayAllArtists();
        } else {
            System.out.println("No artist found with ID " + id + ".");
        }
    }

    public void restoreArtist() {

        displayAllArchivedArtists();

        List<Artists> artists = artistService.getAllArchivedArtists();

        if (artists == null || artists.isEmpty()) {
            return;
        }

        System.out.println("\n----- Restore Artist -----");
        System.out.print("Enter artist ID: ");
        int id = promptForInt();

        boolean restored = artistService.restoreArtist(id);

        if (restored) {
            System.out.println("Artist ID " + id + " restored successfully!");
            displayAllArtists();
        } else {
            System.out.println("No artist found with ID " + id + ".");
        }
    }

    public void searchArtists() {

        System.out.println("\n----- Search Artists -----");
        System.out.print("Enter artist name: ");
        String keyword = scanner.nextLine();

        List<Artists> artists = artistService.searchArtists(keyword);

        System.out.println("\n----- Search Artists (Keyword: '" +
                keyword.trim() + "') -----");
        TableFormatter.printBorder(4, 25);
        TableFormatter.printRow(new int[]{4, 25}, "ID", "Artist Name");
        TableFormatter.printBorder(4, 25);

        if (artists.isEmpty()) {
            System.out.println("No artists found.");
            TableFormatter.printBorder(4, 25);
            return;
        }

        for (Artists artist : artists) {

            TableFormatter.printRow(new int[]{4, 25}, artist.getID(), artist.getName());
        }

        TableFormatter.printBorder(4, 25);
    }
    public void handleMenu() {

        while (true) {

            System.out.println("\n===== Artist Management =====");
            System.out.println("1. View Artists");
            System.out.println("2. Create Artist");
            System.out.println("3. Update Artist");
            System.out.println("4. Search Artist");
            System.out.println("5. Archive Artist");
            System.out.println("6. Restore Artist");
            System.out.println("7. Delete Artist");
            System.out.println("0. Back");
            System.out.print("Enter choice: ");

            int choice = promptForInt();

            switch (choice) {
                case 1:
                    displayAllArtists();
                    break;
                case 2:
                    createArtist();
                    break;
                case 3:
                    updateArtist();
                    break;
                case 4:
                    searchArtists();
                    break;
                case 5:
                    archiveArtist();
                    break;
                case 6:
                    restoreArtist();
                    break;
                case 7:
                    deleteArtist();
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
