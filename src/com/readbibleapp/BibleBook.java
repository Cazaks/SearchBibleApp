package com.readbibleapp;

import java.util.List;

public class BibleBook {

    private int bookNumber;
    private String bname;
    private String sname;
    private List<Chapter> chapters;

    public BibleBook(int bookNumber, String bname, String sname, List<Chapter> chapters) {
        this.bookNumber = bookNumber;
        this.bname = bname;
        this.sname = sname;
        this.chapters = chapters;
    }

    public String getTitle() {
        return bname;
    }

    public String getShortName() {
        return sname;
    }

    public List<Chapter> getChapters() {
        return chapters;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder(bname + "\n");
        for (Chapter chapter : chapters) {
            stringBuilder.append(chapter).append("\n");
        }
        return stringBuilder.toString();
    }
}
