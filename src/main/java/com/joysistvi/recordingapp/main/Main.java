
package com.joysistvi.recordingapp.main;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.*;

import org.mindrot.jbcrypt.BCrypt;
import com.joysistvi.recordingapp.view.TableFormatter;

public class Main {
    static String url = "jdbc:mysql://localhost:3306/recording_studio_db";
    static String username = "root";
    static String password = "";

    public static void main(String[] args) {


        archiveArtist(0);
        restoreArtists(0);
        archiveAlbum(0);
        restoreAlbums(0);
        createAlbum("", 2020, 10);
        createAlbum("test", 1700, 10);
        updateAlbum(1, "blablalba", 1600, 0);
        createUser("testuser", "password123", "testuser@gmail.com");
        loginUser("testuser", "password123");


        searchArtist("");
        searchAlbum(" ");

    }

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }

    // Select all from albums
    public static void viewAllAlbums() {
        String query = "SELECT albums.id, albums.name, albums.year, artists.name AS artist_name" +
                " FROM albums" +
                " JOIN artists ON albums.artist_id = artists.id" +
                " WHERE albums.is_archived = 1";

        try (Connection connection = connect();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(query)) {

            System.out.println("\n----- Albums -----");
            TableFormatter.printBorder(4, 20, 8, 20);
            TableFormatter.printRow(new int[]{4, 20, 8, 20}, "ID", "Name", "Year", "Artist");
            TableFormatter.printBorder(4, 20, 8, 20);

            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                int year = resultSet.getInt("year");
                String artistName = resultSet.getString("artist_name");

                TableFormatter.printRow(new int[]{4, 20, 8, 20}, id, name, year, artistName);
            }

            TableFormatter.printBorder(4, 20, 8, 20);

        } catch (SQLException e) {
            System.out.println("Read Albums: " + e.getMessage());
        }
    }

    public static void createAlbum(String name, int year, int artistId) {

        if (name == null || name.trim().isEmpty()) {
            System.out.println("Album name cannot be empty.");
            return;
        }

        if (year < 1900 || year > 2100) {
            System.out.println("Invalid album release year.");
            return;
        }

        if (artistId <= 0) {
            System.out.println("Please enter a valid artist id (positive)");
            return;
        }

        String cleanKeyword = name.trim();
        String query = "INSERT INTO albums (name, year, artist_id)" + " VALUES (?, ?, ?)"; //anti sql injection

        try (Connection connection = connect();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, cleanKeyword);
            preparedStatement.setInt(2, year);
            preparedStatement.setInt(3, artistId);

            preparedStatement.executeUpdate();

            System.out.println("Album: " + cleanKeyword + " created successfully!");
            viewAllAlbums();

        } catch (SQLException e) {
            System.out.println("Create Album: " + e.getMessage());
        }
    }

    public static void updateAlbum(int id, String name, int year, int artistId) {

        if (id <= 0) {
            System.out.println("Album ID must be positive.");
            return;
        }

        if (name == null || name.trim().isEmpty()) {
            System.out.println("Album name cannot be empty.");
            return;
        }

        if (year < 1900 || year > 2100) {
            System.out.println("Invalid album release year.");
            return;
        }

        if (artistId <= 0) {
            System.out.println("Artist ID must be positive.");
            return;
        }

        String cleanKeyword = name.trim();
        String query = "UPDATE albums SET name = ?, year = ?, artist_id = ? WHERE id = ?";

        try (Connection connection = connect();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, cleanKeyword);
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

    public static void deleteAlbum(int id) {

        if (id <= 0) {
            System.out.println("Please enter a avlid album id (positive)");
            return;
        }

        String query = "DELETE FROM albums WHERE id = ?";

        try (Connection connection = connect();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setInt(1, id);

            int rowsAffected = preparedStatement.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Album ID " + id + " deleted successfully!");
                viewAllAlbums();
            } else {
                System.out.println("No album found with ID " + id + ".");
            }

        } catch (SQLException e) {
            System.out.println("Delete Album: " + e.getMessage());
        }
    }

    // Select
    public static void viewAllArtists() {
        String query = "SELECT id, name FROM artists WHERE is_archived = 0";

        try (Connection connection = connect();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(query)) {

            System.out.println("\n----- Artists -----");
            TableFormatter.printBorder(4, 25);
            TableFormatter.printRow(new int[]{4, 25}, "ID", "Artist Name");
            TableFormatter.printBorder(4, 25);

            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");

                TableFormatter.printRow(new int[]{4, 25}, id, name);
            }

            TableFormatter.printBorder(4, 25);

        } catch (SQLException e) {
            System.out.println("Read Artists: " + e.getMessage());
        }
    }

    // Insert values on artist table
    public static void createArtist(String name) {

        if (name == null || name.trim().isEmpty()) {
            System.out.println("Artist name cannot be empty.");
            return;
        }

        String cleanKeyword = name.trim();
        String query = "INSERT INTO artists (name) VALUES (?)";

        try (Connection connection = connect();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, cleanKeyword);

            preparedStatement.executeUpdate();

            System.out.println("Artist: " + cleanKeyword + " created successfully!");
            viewAllArtists();

        } catch (SQLException e) {
            System.out.println("Create Artist: " + e.getMessage());
        }
    }

    public static void updateArtist(int id, String name) {

        if (id <= 0) {
            System.out.println("Artist ID must be positive.");
            return;
        }

        if (name == null || name.trim().isEmpty()) {
            System.out.println("Artist name cannot be empty.");
            return;
        }

        String cleanKeyword = name.trim();
        String query = "UPDATE artists SET name = ? WHERE id = ?";

        try (Connection connection = connect();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, cleanKeyword);
            preparedStatement.setInt(2, id);

            int rowsAffected = preparedStatement.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Artist ID " + id + " updated successfully!");
                viewAllArtists();
            } else {
                System.out.println("No artist found with ID " + id + ".");
            }

        } catch (SQLException e) {
            System.out.println("Update Artist: " + e.getMessage());
        }
    }

    public static void deleteArtist(int id) {

        if (id <= 0) {
            System.out.println("Please enter a valid artist id (positive)");
            return;
        }

        String query = "DELETE FROM artists WHERE id = ?";

        try (Connection connection = connect();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setInt(1, id);

            int rowsAffected = preparedStatement.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Artist ID " + id + " deleted successfully!");
                viewAllArtists();
            } else {
                System.out.println("No artist found with ID " + id + ".");
            }

        } catch (SQLException e) {
            System.out.println("Delete Artist: " + e.getMessage());
        }
    }

    // soft delete
    public static void archiveArtist(int id) {

        if (id <= 0) {
            System.out.println("Artist ID must be positive.");
            return;
        }

        String query = "UPDATE artists SET is_archived = 1 WHERE id = ?";

        try (Connection connection = connect();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setInt(1, id);

            int rowsAffected = preparedStatement.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Artist ID " + id + " archived  successfully!");
                viewAllArtists();
            } else {
                System.out.println("No artist found with ID " + id + ".");
            }

        } catch (SQLException e) {
            System.out.println("Archive Artist error: " + e.getMessage());
        }
    }

    public static void restoreArtists(int id) {

        if (id <= 0) {
            System.out.println("Please enter a valid artist id (positive)");
            return;
        }

        String query = "UPDATE artists SET is_archived = 0 WHERE id = ?";

        try (Connection connection = connect();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setInt(1, id);

            int rowsAffected = preparedStatement.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Artist ID " + id + " restored  successfully!");
                viewAllArtists();
            } else {
                System.out.println("No artist found with ID " + id + ".");
            }

        } catch (SQLException e) {
            System.out.println("Restore Artist error: " + e.getMessage());
        }
    }

    public static void searchArtist(String keyword) {

        if (keyword == null || keyword.trim().isEmpty()) {
            System.out.println("Search keyword cannot be empty.");
            return;
        }

        String cleanKeyword = keyword.trim();
        String query = "SELECT id, name FROM artists WHERE name LIKE ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, "%" + cleanKeyword + "%");

            try (ResultSet res = prep.executeQuery()) {
                System.out.println("\n----- Search Artists (Keyword: '" +
                        cleanKeyword + "') -----");
                TableFormatter.printBorder(4, 25);
                TableFormatter.printRow(new int[]{4, 25}, "ID", "Artist Name");
                TableFormatter.printBorder(4, 25);

                boolean found = false;

                while (res.next()) {
                    found = true;
                    TableFormatter.printRow(new int[]{4, 25},
                            res.getInt("id"),
                            res.getString("name"));
                }

                TableFormatter.printBorder(4, 25);

                if (!found) {
                    System.out.println("No artists found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Search Artist error: " + e.getMessage());
        }
    }

    public static void searchAlbum(String keyword) {

        if (keyword == null || keyword.trim().isEmpty()) {
            System.out.println("Search keyword cannot be empty.");
            return;
        }

        String cleanKeyword = keyword.trim();
        String query = "SELECT id, name FROM albums WHERE name LIKE ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, "%" + cleanKeyword + "%");

            try (ResultSet res = prep.executeQuery()) {
                System.out.println("\n----- Search Album (Keyword: '" +
                        cleanKeyword + "') -----");
                TableFormatter.printBorder(4, 20);
                TableFormatter.printRow(new int[]{4, 20}, "ID", "Album Name");
                TableFormatter.printBorder(4, 20);

                boolean found = false;

                while (res.next()) {
                    found = true;
                    TableFormatter.printRow(new int[]{4, 20},
                            res.getInt("id"),
                            res.getString("name"));
                }

                TableFormatter.printBorder(4, 20);

                if (!found) {
                    System.out.println("No album found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Search Artist error: " + e.getMessage());
        }
    }

    public static void archiveAlbum(int id) {

        if (id <= 0) {
            System.out.println("Album ID must be positive.");
            return;
        }

        String query = "UPDATE albums SET is_archived = 1 WHERE id = ?";

        try (Connection connection = connect();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setInt(1, id);

            int rowsAffected = preparedStatement.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Album ID " + id + " archived  successfully!");
                viewAllAlbums();
            } else {
                System.out.println("No albu, found with ID " + id + ".");
            }

        } catch (SQLException e) {
            System.out.println("Archive album error: " + e.getMessage());
        }
    }

    public static void restoreAlbums(int id) {

        if (id <= 0) {
            System.out.println("Please enter a valid albums id (positive)");
            return;
        }

        String query = "UPDATE albums SET is_archived = 0 WHERE id = ?";

        try (Connection connection = connect();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setInt(1, id);

            int rowsAffected = preparedStatement.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Album ID " + id + " restored  successfully!");
                viewAllAlbums();
            } else {
                System.out.println("No album found with ID " + id + ".");
            }

        } catch (SQLException e) {
            System.out.println("Restore Album error: " + e.getMessage());
        }
    }

    public static void createUser(String uname, String rawPassword, String email) {

        if (uname == null || uname.trim().isEmpty()) {
            System.out.println("Username cannot be empty.");
            return;
        }

        if (email == null || email.trim().isEmpty() ||
                !email.contains("@") || !email.contains(".")) {
            System.out.println("Please enter a valid email");
            return;
        }

        if (rawPassword == null || rawPassword.length() < 6) {
            System.out.println("Password must be at least 6 characters long.");
            return;
        }

        String cleanUsername = uname.trim();
        String cleanEmail = email.trim();
        String hashedPassword = BCrypt.hashpw(rawPassword, BCrypt.gensalt());

        String query = "INSERT INTO users (username, password, email) VALUES (?, ?, ?)";

        try (Connection connection = connect();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, cleanUsername);
            preparedStatement.setString(2, hashedPassword);
            preparedStatement.setString(3, cleanEmail);

            preparedStatement.executeUpdate();

            System.out.println("User: " + cleanUsername + " created successfully!");

        } catch (SQLException e) {
            System.out.println("Create User: " + e.getMessage());
        }
    }

    public static void loginUser(String uname, String candidatePassword) {

        if (uname == null || uname.trim().isEmpty()) {
            System.out.println("Username or Password cannot be empty");

        }

        if (candidatePassword == null || candidatePassword.isEmpty()) {
            System.out.println("Username or password cannot be empty");

        }

        String cleanUsername = uname.trim();
        String query = "SELECT password FROM users WHERE username = ?";

        try (Connection connection = connect();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, cleanUsername);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {

                if (resultSet.next()) {

                    String hashedPassword = resultSet.getString("password");

                    if (BCrypt.checkpw(candidatePassword, hashedPassword)) {
                        System.out.println("Login successful!");

                    } else {
                        System.out.println("Incorrect username or password.");
                    }

                }
            }

        } catch (SQLException e) {
            System.out.println("Login User: " + e.getMessage());

        }


    }
}
