package com.joysistvi.recordingapp.service;

import com.joysistvi.recordingapp.model.Playlist;
import com.joysistvi.recordingapp.model.Song;
import com.joysistvi.recordingapp.repository.PlaylistRepository;

import java.util.Collections;
import java.util.List;

public class PlaylistServiceImpl implements PlaylistService {

    private final PlaylistRepository playlistRepository;

    public PlaylistServiceImpl(PlaylistRepository playlistRepository) {
        this.playlistRepository = playlistRepository;
    }

    @Override
    public List<Playlist> getAllActivePlaylists() {
        return playlistRepository.findAllActive();
    }

    @Override
    public List<Playlist> getAllArchivedPlaylists() {
        return playlistRepository.findAllArchived();
    }

    @Override
    public boolean createPlaylist(String name, int userId) {

        if (name == null || name.trim().isEmpty()) {
            System.out.println("Playlist name cannot be empty.");
            return false;
        }

        if (userId <= 0) {
            System.out.println("User ID must be positive.");
            return false;
        }

        Playlist playlist = new Playlist(name.trim(), userId);
        return playlistRepository.save(playlist);
    }

    @Override
    public boolean updatePlaylist(int id, String name, int userId) {

        if (id <= 0) {
            System.out.println("Playlist ID must be positive.");
            return false;
        }

        if (name == null || name.trim().isEmpty()) {
            System.out.println("Playlist name cannot be empty.");
            return false;
        }

        if (userId <= 0) {
            System.out.println("User ID must be positive.");
            return false;
        }

        Playlist playlist = new Playlist(name.trim(), userId);
        playlist.setId(id);

        return playlistRepository.update(playlist);
    }

    @Override
    public boolean deletePlaylist(int id) {

        if (id <= 0) {
            System.out.println("Playlist ID must be positive.");
            return false;
        }

        return playlistRepository.deleteById(id);
    }

    @Override
    public boolean archivePlaylist(int id) {

        if (id <= 0) {
            System.out.println("Playlist ID must be positive.");
            return false;
        }

        return playlistRepository.archiveById(id);
    }

    @Override
    public boolean restorePlaylist(int id) {

        if (id <= 0) {
            System.out.println("Playlist ID must be positive.");
            return false;
        }

        return playlistRepository.restoreById(id);
    }

    @Override
    public List<Playlist> searchPlaylists(String keyword) {

        if (keyword == null || keyword.trim().isEmpty()) {
            System.out.println("Search keyword cannot be empty.");
            return Collections.emptyList();
        }

        return playlistRepository.searchByName(keyword);
    }

    @Override
    public List<Song> getSongsInPlaylist(int playlistId) {

        if (playlistId <= 0) {
            return Collections.emptyList();
        }

        return playlistRepository.findSongsByPlaylistId(playlistId);
    }

    @Override
    public boolean addSongToPlaylist(int playlistId, int songId) {

        if (playlistId <= 0 || songId <= 0) {
            System.out.println("Playlist ID and song ID must be positive.");
            return false;
        }

        return playlistRepository.addSongToPlaylist(playlistId, songId);
    }

    @Override
    public boolean removeSongFromPlaylist(int playlistId, int songId) {

        if (playlistId <= 0 || songId <= 0) {
            System.out.println("Playlist ID and song ID must be positive.");
            return false;
        }

        return playlistRepository.removeSongFromPlaylist(playlistId, songId);
    }

}
