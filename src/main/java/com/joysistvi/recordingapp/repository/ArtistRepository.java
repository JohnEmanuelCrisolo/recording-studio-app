
package com.joysistvi.recordingapp.repository;

import com.joysistvi.recordingapp.model.Artists;

import java.util.List;

public interface ArtistRepository {

    public List<Artists> findAllActive();
    public List<Artists> findAllArchived();
    public boolean save(Artists artists);
    public boolean update(Artists artists);
    public boolean deleteById(int id);
    public boolean archiveById(int id);
    public boolean restoreById(int id);
    public List<Artists> searchByName(String keyword);

}
