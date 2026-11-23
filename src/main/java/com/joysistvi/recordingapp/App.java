package com.joysistvi.recordingapp;

import java.util.Scanner;

import com.joysistvi.recordingapp.config.DbConnection;

import com.joysistvi.recordingapp.repository.*;
import com.joysistvi.recordingapp.service.*;
import com.joysistvi.recordingapp.view.*;

public class App {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        DbConnection dbConnection = new DbConnection();

        // artists
        ArtistRepository artistRepository = new ArtistRepositoryImpl(dbConnection);
        ArtistService artistService = new ArtistServiceImpl(artistRepository);
        ArtistView artistView = new ArtistView(artistService, scanner);

            // albums
        AlbumRepository albumRepository = new AlbumRepositoryImpl(dbConnection);
        AlbumService albumService = new AlbumServiceImpl(albumRepository);
        AlbumView albumView = new AlbumView(albumService, scanner);

        // Users
        UserRepository userRepository = new UserRepositoryImpl(dbConnection);
        UserService userService = new UserServiceImpl(userRepository);
        UserView userView = new UserView(userService, scanner);

        // Table
        artistView.displayAllArtists();
        albumView.displayAllAlbums();
        userView.displayAllUsers();

        // Test
        artistView.createArtist();
        userView.restoreUser();
        artistView.updateArtist();
        albumView.archiveAlbum();
        userView.searchUsers();


    }

}