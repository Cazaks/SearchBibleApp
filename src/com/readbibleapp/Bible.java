package com.readbibleapp;

import java.util.List;

public class Bible {

    private List<BibleBook> books;

    public Bible(List<BibleBook> books) {
        this.books = books;
    }

    public List<BibleBook> getBooks() {
        return books;
    }

    public BibleBook findBookByName(String name) {
        for (BibleBook book : books) {
            if (book.getTitle().equalsIgnoreCase(name)) {
                return book;
            }
        }
        return null;
    }

    public Chapter findChapter(String bookName, int chapterNumber) {
        BibleBook book = findBookByName(bookName);
        if (book != null) {
            for (Chapter chapter : book.getChapters()) {
                if (chapter.getCnumber() == chapterNumber) {
                    return chapter;
                }
            }
        }
        return null;
    }

    public Verse findVerse(String bookName, int chapterNumber, int verseNumber) {
        Chapter chapter = findChapter(bookName, chapterNumber);
        if (chapter != null) {
            for (Verse verse : chapter.getVerses()) {
                if (verse.getVnumber() == verseNumber) {
                    return verse;
                }
            }
        }
        return null;
    }

    public void searchKeyword(String keyword) {
        for (BibleBook book : books) {
            for (Chapter chapter : book.getChapters()) {
                for (Verse verse : chapter.getVerses()) {
                    if (verse.getText().toLowerCase().contains(keyword.toLowerCase())) {
                        System.out.println(
                                book.getTitle() + " " +
                                        chapter.getCnumber() + ":" +
                                        verse.getVnumber() + " - " +
                                        verse.getText());
                    }
                }
            }
        }
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        for (BibleBook book : books) {
            stringBuilder.append(book).append("\n");
        }
        return stringBuilder.toString();
    }
}
