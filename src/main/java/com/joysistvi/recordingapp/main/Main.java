
package com.joysistvi.recordingapp.main;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.*;

public class Main {
    static String url = "jdbc:mysql://localhost:3306/recording_studio_db";
    static String username = "root";
    static String password = "";

    public static void main(String[] args) {
        updateAlbum(5, "Episode Remastered", 2025, 5);

        try (Connection connection = connect()) {
            System.out.println("Connected Successfully! " + connection);
            viewAllAlbums();
        } catch (SQLException e) {
            System.out.println("Connection Failed! " + e.getMessage());
        }

    }

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(url, username, password);

    }

    // Read albums
    public static void viewAllAlbums() {
        String query = "SELECT albums.id, albums.name, albums.year, artists.name AS artist_name" +
                " FROM albums" +
                " JOIN artists ON albums.artist_id = artists.id";

        try (Connection connection = connect();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(query)) {

            System.out.println("\n----- Albums -----");
            System.out.printf("%-4s %-20s %-8s %-20s%n", "ID", "Name", "Year", "Artist");

            // Extract the data
            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                int year = resultSet.getInt("year");
                String artistName = resultSet.getString("artist_name");

                System.out.printf("%-4d %-20s %-8d %-20s%n", id, name, year, artistName);
            }

        } catch (SQLException e) {
            System.out.println("Read Albums: " + e.getMessage());
        }

    }

    public static void createAlbums(String name, int year, int artistId){
        String query = "INSERT INTO albums (name, year, artist_id)" +
                "VALUES (?, ?, ?)"; // Anti sql injection
        try (Connection connection = connect();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, name);
            preparedStatement.setInt(2, year);
            preparedStatement.setInt(3, artistId);

            preparedStatement.executeUpdate();

            System.out.println("Album: " + name + " updated successfully!");
            viewAllAlbums();

        } catch (SQLException e) {
            System.out.println("Update Album: " + e.getMessage());
        }
    }

    public static void updateAlbum(int id, String name, int year, int artistId) {
        String query = "UPDATE albums SET name = ?, year = ?, artist_id = ? WHERE id = ?";

        try (Connection connection = connect();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, name);
            preparedStatement.setInt(2, year);
            preparedStatement.setInt(3, artistId);
            preparedStatement.setInt(4, id);

            int rowsAffected = preparedStatement.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Album ID " + id + " updated successfully!");
                viewAllAlbums();
            } else {
                System.out.println("No album found with ID " + id + ".");
            }

        } catch (SQLException e) {
            System.out.println("Update Album: " + e.getMessage());
        }
    }


    }






