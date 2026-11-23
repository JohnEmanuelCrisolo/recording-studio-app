package com.joysistvi.recordingapp.repository;

import com.joysistvi.recordingapp.model.Song;
import java.util.List;

public interface SongRepository {

    public List<Song> findAllActive();
    public List<Song> findAllArchived();
    public boolean save(Song song);
    public boolean update(Song song);
    public boolean deleteById(int id);
    public boolean archiveById(int id);
    public boolean restoreById(int id);
    public List<Song> searchByTitle(String keyword);

}