
package com.joysistvi.recordingapp.service;

import com.joysistvi.recordingapp.model.Artists;

import java.util.List;

public interface ArtistService {

    public List<Artists> getAllActiveArtists();
    public List<Artists> getAllArchivedArtists();
    public boolean createArtist(String name);
    public boolean updateArtist(int id, String name);
    public boolean deleteArtist(int id);
    public boolean archiveArtist(int id);
    public boolean restoreArtist(int id);
    public List<Artists> searchArtists(String keyword);

}
