
package com.joysistvi.recordingapp.service;

import com.joysistvi.recordingapp.model.Artists;
import com.joysistvi.recordingapp.repository.ArtistRepository;

import java.util.Collections;
import java.util.List;

public class ArtistServiceImpl implements ArtistService {

    private final ArtistRepository artistRepository;

    public ArtistServiceImpl(ArtistRepository artistRepository) {
        this.artistRepository = artistRepository;
    }

    @Override
    public List<Artists> getAllActiveArtists() {
        return artistRepository.findAllActive();
    }

    @Override
    public List<Artists> getAllArchivedArtists() {
        return artistRepository.findAllArchived();
    }

    @Override
    public boolean createArtist(String name) {

        if (name == null || name.trim().isEmpty()) {
            System.out.println("Artist name cannot be empty.");
            return false;
        }

        Artists artists = new Artists(name.trim());
        return artistRepository.save(artists);
    }

    @Override
    public boolean updateArtist(int id, String name) {

        if (id <= 0) {
            System.out.println("Artist ID must be positive.");
            return false;
        }

        if (name == null || name.trim().isEmpty()) {
            System.out.println("Artist name cannot be empty.");
            return false;
        }

        Artists artists = new Artists(id, name.trim());
        return artistRepository.update(artists);
    }

    @Override
    public boolean deleteArtist(int id) {

        if (id <= 0) {
            System.out.println("Please enter a valid artist id (positive)");
            return false;
        }

        return artistRepository.deleteById(id);
    }

    @Override
    public boolean archiveArtist(int id) {

        if (id <= 0) {
            System.out.println("Artist ID must be positive.");
            return false;
        }

        return artistRepository.archiveById(id);
    }

    @Override
    public boolean restoreArtist(int id) {

        if (id <= 0) {
            System.out.println("Please enter a valid artist id (positive)");
            return false;
        }

        return artistRepository.restoreById(id);
    }

    @Override
    public List<Artists> searchArtists(String keyword) {

        if (keyword == null || keyword.trim().isEmpty()) {
            System.out.println("Search keyword cannot be empty.");
            return Collections.emptyList();
        }

        return artistRepository.searchByName(keyword);
    }

}
