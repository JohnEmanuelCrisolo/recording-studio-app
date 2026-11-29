package com.joysistvi.recordingapp.repository;

import com.joysistvi.recordingapp.config.DbConnection;
import com.joysistvi.recordingapp.model.Playlist;
import com.joysistvi.recordingapp.model.Song;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlaylistRepositoryImpl implements PlaylistRepository {

    // Constructor injection
    // Composition
    private final DbConnection dbConnection;

    public PlaylistRepositoryImpl(DbConnection dbConnection) {
        this.dbConnection = dbConnection;
    }

    @Override
    public List<Playlist> findAllActive() {

        List<Playlist> playlists = new ArrayList<>();

        String query = "SELECT playlists.id, playlists.name, playlists.date_created, playlists.user_id, users.username, playlists.is_archived " +
                "FROM playlists " +
                "JOIN users ON playlists.user_id = users.id " +
                "WHERE playlists.is_archived = 0";

        try (Connection connection = dbConnection.connect();
             PreparedStatement preparedStatement = connection.prepareStatement(query);
             ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                playlists.add(new Playlist(
                        resultSet.getInt("id"),
                        resultSet.getString("name"),
                        resultSet.getString("date_created"),
                        resultSet.getInt("user_id"),
                        resultSet.getString("username"),
                        resultSet.getBoolean("is_archived")
                ));
            }

        } catch (SQLException e) {
            System.out.println("Read Playlists: " + e.getMessage());
        }

        return playlists;
    }

    @Override
    public List<Playlist> findAllArchived() {

        List<Playlist> playlists = new ArrayList<>();

        String query = "SELECT playlists.id, playlists.name, playlists.date_created, playlists.user_id, users.username, playlists.is_archived " +
                "FROM playlists " +
                "JOIN users ON playlists.user_id = users.id " +
                "WHERE playlists.is_archived = 1";

        try (Connection connection = dbConnection.connect();
             PreparedStatement preparedStatement = connection.prepareStatement(query);
             ResultSet resultSet = preparedStatement.executeQuery()) {

            while (resultSet.next()) {
                playlists.add(new Playlist(
                        resultSet.getInt("id"),
                        resultSet.getString("name"),
                        resultSet.getString("date_created"),
                        resultSet.getInt("user_id"),
                        resultSet.getString("username"),
                        resultSet.getBoolean("is_archived")
                ));
            }

        } catch (SQLException e) {
            System.out.println("Read Archived Playlists: " + e.getMessage());
        }

        return playlists;
    }

    @Override
    public boolean save(Playlist playlist) {

        String cleanKeyword = playlist.getName().trim();

        String query = "INSERT INTO playlists (name, user_id, is_archived) VALUES (?, ?, 0)";

        try (Connection connection = dbConnection.connect();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, cleanKeyword);
            preparedStatement.setInt(2, playlist.getUserId());

            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("Create Playlist: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean update(Playlist playlist) {

        String cleanKeyword = playlist.getName().trim();

        String query = "UPDATE playlists SET name = ?, user_id = ? WHERE id = ?";

        try (Connection connection = dbConnection.connect();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, cleanKeyword);
            preparedStatement.setInt(2, playlist.getUserId());
            preparedStatement.setInt(3, playlist.getId());

            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("Update Playlist: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean deleteById(int id) {

        String query = "DELETE FROM playlists WHERE id = ?";

        try (Connection connection = dbConnection.connect();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setInt(1, id);

            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("Delete Playlist: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean archiveById(int id) {

        String query = "UPDATE playlists SET is_archived = 1 WHERE id = ?";

        try (Connection connection = dbConnection.connect();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setInt(1, id);

            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("Archive Playlist: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean restoreById(int id) {

        String query = "UPDATE playlists SET is_archived = 0 WHERE id = ?";

        try (Connection connection = dbConnection.connect();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setInt(1, id);

            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("Restore Playlist: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Playlist> searchByName(String keyword) {

        List<Playlist> playlists = new ArrayList<>();

        String cleanKeyword = keyword.trim();

        String query = "SELECT playlists.id, playlists.name, playlists.date_created, playlists.user_id, users.username, playlists.is_archived" +
                " FROM playlists" +
                " JOIN users ON playlists.user_id = users.id" +
                " WHERE playlists.name LIKE ? AND playlists.is_archived = 0";

        try (Connection connection = dbConnection.connect();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, "%" + cleanKeyword + "%");

            try (ResultSet resultSet = preparedStatement.executeQuery()) {

                while (resultSet.next()) {

                    playlists.add(new Playlist(
                            resultSet.getInt("id"),
                            resultSet.getString("name"),
                            resultSet.getString("date_created"),
                            resultSet.getInt("user_id"),
                            resultSet.getString("username"),
                            resultSet.getBoolean("is_archived")
                    ));
                }
            }

        } catch (SQLException e) {
            System.out.println("Search Playlist: " + e.getMessage());
        }

        return playlists;
    }

    @Override
    public List<Song> findSongsByPlaylistId(int playlistId) {

        List<Song> songs = new ArrayList<>();

        String query = "SELECT songs.id, songs.title, songs.genre, songs.length, songs.album_id, " +
                "albums.name AS album_name, songs.is_archived " +
                "FROM playlist_songs " +
                "JOIN songs ON playlist_songs.song_id = songs.id " +
                "LEFT JOIN albums ON songs.album_id = albums.id " +
                "WHERE playlist_songs.playlist_id = ? AND songs.is_archived = 0";

        try (Connection connection = dbConnection.connect()) {
            ensurePlaylistSongsTable(connection);

            try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
                preparedStatement.setInt(1, playlistId);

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
            }

        } catch (SQLException e) {
            System.out.println("Read Playlist Songs: " + e.getMessage());
        }

        return songs;
    }

    @Override
    public boolean addSongToPlaylist(int playlistId, int songId) {

        String query = "INSERT INTO playlist_songs (playlist_id, song_id) " +
                "SELECT playlists.id, songs.id FROM playlists CROSS JOIN songs " +
                "WHERE playlists.id = ? AND playlists.is_archived = 0 " +
                "AND songs.id = ? AND songs.is_archived = 0";

        try (Connection connection = dbConnection.connect()) {
            ensurePlaylistSongsTable(connection);

            try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
                preparedStatement.setInt(1, playlistId);
                preparedStatement.setInt(2, songId);

                int rowsAffected = preparedStatement.executeUpdate();
                return rowsAffected > 0;
            }

        } catch (SQLException e) {
            System.out.println("Add Song to Playlist: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean removeSongFromPlaylist(int playlistId, int songId) {

        String query = "DELETE FROM playlist_songs WHERE playlist_id = ? AND song_id = ?";

        try (Connection connection = dbConnection.connect()) {
            ensurePlaylistSongsTable(connection);

            try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
                preparedStatement.setInt(1, playlistId);
                preparedStatement.setInt(2, songId);

                int rowsAffected = preparedStatement.executeUpdate();
                return rowsAffected > 0;
            }

        } catch (SQLException e) {
            System.out.println("Remove Song from Playlist: " + e.getMessage());
            return false;
        }
    }

    private void ensurePlaylistSongsTable(Connection connection) throws SQLException {

        String query = "CREATE TABLE IF NOT EXISTS playlist_songs (" +
                "playlist_id INT NOT NULL, " +
                "song_id INT NOT NULL, " +
                "PRIMARY KEY (playlist_id, song_id))";

        try (Statement statement = connection.createStatement()) {
            statement.executeUpdate(query);
        }
    }

}
