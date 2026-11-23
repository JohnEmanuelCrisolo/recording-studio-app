
package com.joysistvi.recordingapp.model;

public class Artists {

    private int ID;
    private String name;

    public Artists(String name) {
        this.name = name;
    }

    public Artists(int ID, String name) {
        this.ID = ID;
        this.name = name;
    }

    public int getID() {
        return ID;
    }

    public String getName() {
        return name;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public void setName(String name) {
        this.name = name;
    }
}
