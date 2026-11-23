
package com.joysistvi.recordingapp.repository;

import com.joysistvi.recordingapp.config.DbConnection;
import com.joysistvi.recordingapp.model.Artists;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ArtistRepositoryImpl implements ArtistRepository {
    // Constructor injection
    // Composition
    private final DbConnection dbConnection;


    public ArtistRepositoryImpl(DbConnection dbConnection) {
        this.dbConnection = dbConnection;
    }

    @Override
    public List<Artists> findAllActive() {
        List<Artists> artists = new ArrayList<>();
        String query = "SELECT id, name FROM artists WHERE is_archived = 0";

        try (Connection connection = dbConnection.connect();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(query)) {

            while (resultSet.next()) {

                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");

                artists.add(new Artists(id, name));
            }

        } catch (SQLException e) {
            System.out.println("Read Artists: " + e.getMessage());
        }
        return artists;
    }

    @Override
    public List<Artists> findAllArchived() {
        List<Artists> artists = new ArrayList<>();
        String query = "SELECT id, name FROM artists WHERE is_archived = 1";

        try (Connection connection = dbConnection.connect();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(query)) {

            while (resultSet.next()) {

                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");

                artists.add(new Artists(id, name));
            }

        } catch (SQLException e) {
            System.out.println("Read Archived Artists: " + e.getMessage());
        }
        return artists;
    }

    @Override
    public boolean save(Artists artists) {

        String cleanKeyword = artists.getName().trim();
        String query = "INSERT INTO artists (name) VALUES (?)";

        try (Connection connection = dbConnection.connect();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, cleanKeyword);

            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("Create Artist: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean update(Artists artists) {

        String cleanKeyword = artists.getName().trim();
        String query = "UPDATE artists SET name = ? WHERE id = ?";

        try (Connection connection = dbConnection.connect();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, cleanKeyword);
            preparedStatement.setInt(2, artists.getID());

            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("Update Artist: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean deleteById(int id) {

        String query = "DELETE FROM artists WHERE id = ?";

        try (Connection connection = dbConnection.connect();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setInt(1, id);

            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("Delete Artist: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean archiveById(int id) {

        String query = "UPDATE artists SET is_archived = 1 WHERE id = ?";

        try (Connection connection = dbConnection.connect();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setInt(1, id);

            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("Archive Artist error: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean restoreById(int id) {

        String query = "UPDATE artists SET is_archived = 0 WHERE id = ?";

        try (Connection connection = dbConnection.connect();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setInt(1, id);

            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.out.println("Restore Artist error: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Artists> searchByName(String keyword) {
        List<Artists> artists = new ArrayList<>();

        String cleanKeyword = keyword.trim();
        String query = "SELECT id, name FROM artists WHERE name LIKE ? AND is_archived = 0";

        try (Connection conn = dbConnection.connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, "%" + cleanKeyword + "%");

            try (ResultSet res = prep.executeQuery()) {

                while (res.next()) {

                    artists.add(new Artists(
                            res.getInt("id"),
                            res.getString("name")
                    ));
                }
            }

        } catch (SQLException e) {
            System.out.println("Search Artist error: " + e.getMessage());
        }
        return artists;
    }

}
