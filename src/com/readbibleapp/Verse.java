package com.readbibleapp;

public class Verse {

    private int vnumber;
    private String text;

    public Verse(int vnumber, String text) {
        this.vnumber = vnumber;
        this.text = text;
    }

    public int getVnumber() {
        return vnumber;
    }

    public String getText() {
        return text;
    }

    @Override
    public String toString() {
        return vnumber + ": " + text;
    }
}
