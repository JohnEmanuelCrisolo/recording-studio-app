package com.joysistvi.recordingapp.repository;

import com.joysistvi.recordingapp.model.Playlist;
import com.joysistvi.recordingapp.model.Song;
import java.util.List;

public interface PlaylistRepository {

    public List<Playlist> findAllActive();
    public List<Playlist> findAllArchived();
    public boolean save(Playlist playlist);
    public boolean update(Playlist playlist);
    public boolean deleteById(int id);
    public boolean archiveById(int id);
    public boolean restoreById(int id);
    public List<Playlist> searchByName(String keyword);
    public List<Song> findSongsByPlaylistId(int playlistId);
    public boolean addSongToPlaylist(int playlistId, int songId);
    public boolean removeSongFromPlaylist(int playlistId, int songId);

}
