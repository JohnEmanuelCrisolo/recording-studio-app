package com.joysistvi.recordingapp.view;

import com.joysistvi.recordingapp.model.Playlist;
import com.joysistvi.recordingapp.model.Song;
import com.joysistvi.recordingapp.service.PlaylistService;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class PlaylistView {

    private final PlaylistService playlistService;
    private final Scanner scanner;
    private final SongView songView;

    public PlaylistView(PlaylistService playlistService, Scanner scanner, SongView songView) {
        this.playlistService = playlistService;
        this.scanner = scanner;
        this.songView = songView;
    }

    public void displayAllPlaylists() {

        List<Playlist> playlists = playlistService.getAllActivePlaylists();

        System.out.println("\n----- Playlists -----");
        TableFormatter.printBorder(4, 25, 25, 20);
        TableFormatter.printRow(new int[]{4, 25, 25, 20},
                "ID", "Name", "Date Created", "Username");
        TableFormatter.printBorder(4, 25, 25, 20);

        if (playlists == null || playlists.isEmpty()) {
            System.out.println("No active playlists found...");
            TableFormatter.printBorder(4, 25, 25, 20);
            return;
        }

        for (Playlist playlist : playlists) {

            TableFormatter.printRow(new int[]{4, 25, 25, 20},
                    playlist.getId(),
                    playlist.getName(),
                    playlist.getDateCreated(),
                    playlist.getUsername());
        }

        TableFormatter.printBorder(4, 25, 25, 20);
    }

    private void displayAllArchivedPlaylists() {

        List<Playlist> playlists = playlistService.getAllArchivedPlaylists();

        System.out.println("\n----- Archived Playlists -----");
        TableFormatter.printBorder(4, 25, 25, 20);
        TableFormatter.printRow(new int[]{4, 25, 25, 20},
                "ID", "Name", "Date Created", "Username");
        TableFormatter.printBorder(4, 25, 25, 20);

        if (playlists == null || playlists.isEmpty()) {
            System.out.println("No archived playlists found...");
            TableFormatter.printBorder(4, 25, 25, 20);
            return;
        }

        for (Playlist playlist : playlists) {

            TableFormatter.printRow(new int[]{4, 25, 25, 20},
                    playlist.getId(),
                    playlist.getName(),
                    playlist.getDateCreated(),
                    playlist.getUsername());
        }

        TableFormatter.printBorder(4, 25, 25, 20);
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

        TableFormatter.printBorder(4, 25, 25, 20);
        TableFormatter.printRow(new int[]{4, 25, 25, 20},
                "ID", "Name", "Date Created", "Username");
        TableFormatter.printBorder(4, 25, 25, 20);

        if (playlists.isEmpty()) {
            System.out.println("No playlists found.");
            TableFormatter.printBorder(4, 25, 25, 20);
            return;
        }

        for (Playlist playlist : playlists) {

            TableFormatter.printRow(new int[]{4, 25, 25, 20},
                    playlist.getId(),
                    playlist.getName(),
                    playlist.getDateCreated(),
                    playlist.getUsername());
        }

        TableFormatter.printBorder(4, 25, 25, 20);
    }

    public void managePlaylistSongs() {

        while (true) {
            System.out.println("\n===== Playlist Songs =====");
            System.out.println("1. Add Song to Playlist");
            System.out.println("2. Remove Song from Playlist");
            System.out.println("0. Back");
            System.out.print("Enter choice: ");

            int choice = promptForInt();

            switch (choice) {
                case 1:
                    addSongToPlaylist();
                    break;
                case 2:
                    removeSongFromPlaylist();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

            ConsoleUtil.clearScreen(scanner);
        }
    }

    private void addSongToPlaylist() {

        displayAllPlaylists();
        System.out.print("Enter playlist ID: ");
        int playlistId = promptForInt();

        songView.displayAllSongs();
        System.out.print("Enter song ID to add: ");
        int songId = promptForInt();

        boolean added = playlistService.addSongToPlaylist(playlistId, songId);

        if (added) {
            System.out.println("Song added to playlist successfully!");
            displayPlaylistSongs(playlistId);
        } else {
            System.out.println("Song or playlist was not found, or the song is already in that playlist.");
        }
    }

    private void removeSongFromPlaylist() {

        displayAllPlaylists();
        System.out.print("Enter playlist ID: ");
        int playlistId = promptForInt();

        List<Song> songs = playlistService.getSongsInPlaylist(playlistId);

        if (songs.isEmpty()) {
            System.out.println("No songs found in that playlist.");
            return;
        }

        displayPlaylistSongs(playlistId);
        System.out.print("Enter song ID to remove: ");
        int songId = promptForInt();

        boolean removed = playlistService.removeSongFromPlaylist(playlistId, songId);

        if (removed) {
            System.out.println("Song removed from playlist successfully!");
            displayPlaylistSongs(playlistId);
        } else {
            System.out.println("That song was not found in the playlist.");
        }
    }

    private void displayPlaylistSongs(int playlistId) {

        List<Song> songs = playlistService.getSongsInPlaylist(playlistId);

        System.out.println("\n----- Songs in Playlist ID " + playlistId + " -----");
        TableFormatter.printBorder(4, 25, 15, 20);
        TableFormatter.printRow(new int[]{4, 25, 15, 20}, "ID", "Title", "Genre", "Album");
        TableFormatter.printBorder(4, 25, 15, 20);

        if (songs.isEmpty()) {
            System.out.println("No songs found in this playlist.");
            TableFormatter.printBorder(4, 25, 15, 20);
            return;
        }

        for (Song song : songs) {
            TableFormatter.printRow(new int[]{4, 25, 15, 20},
                    song.getId(), song.getTitle(), song.getGenre(), song.getAlbumName());
        }

        TableFormatter.printBorder(4, 25, 15, 20);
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

            ConsoleUtil.clearScreen(scanner);
        }
    }

}
