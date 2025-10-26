package com.readbibleapp;

import java.util.List;

public class Chapter {
    private int cnumber;
    private List<Verse> verses;

    public Chapter(int cnumber, List<Verse> verses) {
        this.cnumber = cnumber;
        this.verses = verses;
    }

    public int getCnumber() {
        return cnumber;
    }

    public List<Verse> getVerses() {
        return verses;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder("Chapter " + cnumber + ":\n");
        for (Verse verse : verses) {
            stringBuilder.append(verse).append("\n");
        }
        return stringBuilder.toString();
    }
}
