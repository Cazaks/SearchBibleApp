//package com.readbibleapp;
//
//import org.junit.jupiter.api.BeforeAll;
//import org.junit.jupiter.api.Test;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//class BibleTest {
//
//    static Bible bible;
//
//    @BeforeAll
//    static void setup() {
//        // Load Bible XML once before all tests
//        String filePath = "C:\\Users\\DELL\\OneDrive\\Desktop\\Semicolon\\JAVA\\Task\\SF_2009-01-23_ENG_KJV_(KING JAMES VERSION)(2).xml";
//        bible = BibleXMLReader.loadBible(filePath);
//        assertNotNull(bible, "Bible should load successfully");
//    }
//
//    @Test
//    void testFindBookExisting() {
//        BibleBook book = bible.findBookByName("John");
//        assertNotNull(book, "Book John should exist");
//        assertEquals("John", book.getTitle());
//    }
//
//    @Test
//    void testFindBookNonExisting() {
//        BibleBook book = bible.findBookByName("FakeBook");
//        assertNull(book, "Non-existing book should return null");
//    }
//
//    @Test
//    void testFindChapterExisting() {
//        Chapter chapter = bible.findChapter("John", 3);
//        assertNotNull(chapter, "Chapter 3 of John should exist");
//        assertEquals(3, chapter.getCnumber());
//    }
//
//    @Test
//    void testFindVerseExisting() {
//        Verse verse = bible.findVerse("John", 3, 16);
//        assertNotNull(verse, "Verse John 3:16 should exist");
//        assertTrue(verse.getText().contains("God"), "Verse should contain 'God'");
//    }
//
//    @Test
//    void testSearchKeyword() {
//        // This is more of a manual check for now
//        bible.searchKeyword("God");
//        // Ideally, you would capture printed output, but even printing to console is fine for now
//    }
//}
