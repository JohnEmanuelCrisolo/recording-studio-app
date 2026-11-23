package com.joysistvi.recordingapp.model;

public class Playlist {

    private int id;
    private String name;
    private String dateCreated;
    private int userId;
    private String username;
    private boolean archived;

    public Playlist(String name, int userId) {
        this.name = name;
        this.userId = userId;
    }

    public Playlist(int id, String name, String dateCreated, int userId, String username, boolean archived) {
        this.id = id;
        this.name = name;
        this.dateCreated = dateCreated;
        this.userId = userId;
        this.username = username;
        this.archived = archived;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDateCreated() {
        return dateCreated;
    }

    public int getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public boolean isArchived() {
        return archived;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDateCreated(String dateCreated) {
        this.dateCreated = dateCreated;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setArchived(boolean archived) {
        this.archived = archived;
    }
}