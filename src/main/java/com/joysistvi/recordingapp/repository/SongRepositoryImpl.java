package com.joysistvi.recordingapp.repository;

import com.joysistvi.recordingapp.config.DbConnection;
import com.joysistvi.recordingapp.model.Song;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SongRepositoryImpl implements SongRepository {

    // Constructor injection
    // Composition
    private final DbConnection dbConnection;

    public SongRepositoryImpl(DbConnection dbConnection) {
        this.dbConnection = dbConnection;
    }

    @Override
    public List<Song> findAllActive() {

        List<Song> songs = new ArrayList<>();

        String query = "SELECT songs.id, songs.title, songs.genre, songs.length, songs.album_id, albums.name AS album_name, songs.is_archived" +
                " FROM songs" +
                " JOIN albums ON songs.album_id = albums.id" +
                " WHERE songs.is_archived = 0";

        try (Connection connection = dbConnection.connect();
             PreparedStatement preparedStatement = connection.prepareStatement(query);
             ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {

                songs.add(new Song(
                        resultSet.getInt("id"),
                        resultSet.getString("title"),
                        resultSet.getString("genre"),
                        resultSet.getString("length"),
                        resultSet.getInt("album_id"),
                        resultSet.getString("album_name"),
                        resultSet.getBoolean("is_archived")
                ));
            }

        } catch (SQLException e) {
            System.out.println("Read Songs: " + e.getMessage());
        }

        return songs;
    }

    @Override
    public List<Song> findAllArchived() {

        List<Song> songs = new ArrayList<>();

        String query = "SELECT songs.id, songs.title, songs.genre, songs.length, songs.album_id, albums.name AS album_name, songs.is_archived" +
                " FROM songs" +
                " JOIN albums ON songs.album_id = albums.id" +
                " WHERE songs.is_archived = 1";

        try (Connection connection = dbConnection.connect();
             PreparedStatement preparedStatement = connection.prepareStatement(query);
             ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {

                songs.add(new Song(
                        resultSet.getInt("id"),
                        resultSet.getString("title"),
                        resultSet.getString("genre"),
                        resultSet.getString("length"),
                        resultSet.getInt("album_id"),
                        resultSet.getString("album_name"),
                        resultSet.getBoolean("is_archived")
                ));
            }

        } catch (SQLException e) {
            System.out.println("Read Archived Songs: " + e.getMessage());
        }

        return songs;
    }

    @Override
    public boolean save(Song song) {

        String cleanKeyword = song.getTitle().trim();

        String query = "INSERT INTO songs (title, genre, length, album_id)" +
                " VALUES (?, ?, ?, ?)";

        try (Connection connection = dbConnection.connect();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, cleanKeyword);
            preparedStatement.setString(2, song.getGenre().trim());
            preparedStatement.setString(3, song.getLength().trim());
            preparedStatement.setInt(4, song.getAlbumId());

            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("Create Song: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean update(Song song) {

        String cleanKeyword = song.getTitle().trim();

        String query = "UPDATE songs SET title = ?, genre = ?, length = ?, album_id = ? WHERE id = ?";

        try (Connection connection = dbConnection.connect();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, cleanKeyword);
            preparedStatement.setString(2, song.getGenre().trim());
            preparedStatement.setString(3, song.getLength().trim());
            preparedStatement.setInt(4, song.getAlbumId());
            preparedStatement.setInt(5, song.getId());

            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("Update Song: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean deleteById(int id) {

        String query = "DELETE FROM songs WHERE id = ?";

        try (Connection connection = dbConnection.connect();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setInt(1, id);

            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("Delete Song: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean archiveById(int id) {

        String query = "UPDATE songs SET is_archived = 1 WHERE id = ?";

        try (Connection connection = dbConnection.connect();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setInt(1, id);

            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("Archive Song: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean restoreById(int id) {

        String query = "UPDATE songs SET is_archived = 0 WHERE id = ?";

        try (Connection connection = dbConnection.connect();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setInt(1, id);

            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("Restore Song: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Song> searchByTitle(String keyword) {

        List<Song> songs = new ArrayList<>();

        String cleanKeyword = keyword.trim();

        String query = "SELECT songs.id, songs.title, songs.genre, songs.length, songs.album_id, albums.name AS album_name, songs.is_archived" +
                " FROM songs" +
                " JOIN albums ON songs.album_id = albums.id" +
                " WHERE songs.title LIKE ? AND songs.is_archived = 0";

        try (Connection connection = dbConnection.connect();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, "%" + cleanKeyword + "%");

            try (ResultSet resultSet = preparedStatement.executeQuery()) {

                while (resultSet.next()) {

                    songs.add(new Song(
                            resultSet.getInt("id"),
                            resultSet.getString("title"),
                            resultSet.getString("genre"),
                            resultSet.getString("length"),
                            resultSet.getInt("album_id"),
                            resultSet.getString("album_name"),
                            resultSet.getBoolean("is_archived")
                    ));
                }
            }

        } catch (SQLException e) {
            System.out.println("Search Song: " + e.getMessage());
        }

        return songs;
    }

}