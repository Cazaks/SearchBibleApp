package com.readbibleapp;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
import java.util.ArrayList;

public class BibleXMLReader {

    public static Bible loadBible(String filePath) {
        Bible bible = new Bible(new ArrayList<>());

        try {
            DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder documentBuilder = documentBuilderFactory.newDocumentBuilder();

            Document document = documentBuilder.parse(new File(filePath));
            document.getDocumentElement().normalize();
            System.out.println("Root Element: " + document.getDocumentElement().getNodeName());

            NodeList bibleBooks = document.getElementsByTagName("BIBLEBOOK");

            for (int bookCounter = 0; bookCounter < bibleBooks.getLength(); bookCounter++) {
                Node bookNode = bibleBooks.item(bookCounter);

                if (bookNode.getNodeType() == Node.ELEMENT_NODE) {
                    Element bookElement = (Element) bookNode;

                    int bookNumber = Integer.parseInt(bookElement.getAttribute("bnumber"));
                    String bookName = bookElement.getAttribute("bname");
                    String bookShortName = bookElement.getAttribute("bsname");

                    BibleBook book = new BibleBook(bookNumber, bookName, bookShortName, new ArrayList<>());

                    NodeList bibleChapters = bookElement.getElementsByTagName("CHAPTER");

                    for (int chapterCounter = 0; chapterCounter < bibleChapters.getLength(); chapterCounter++) {
                        Node chapterNode = bibleChapters.item(chapterCounter);

                        if (chapterNode.getNodeType() == Node.ELEMENT_NODE) {
                            Element chapterElement = (Element) chapterNode;
                            int chapterNumber = Integer.parseInt(chapterElement.getAttribute("cnumber"));

                            Chapter chapter = new Chapter(chapterNumber, new ArrayList<>());

                            NodeList bibleVerses = chapterElement.getElementsByTagName("VERS");

                            for (int verseCounter = 0; verseCounter < bibleVerses.getLength(); verseCounter++) {
                                Node verseNode = bibleVerses.item(verseCounter);

                                if (verseNode.getNodeType() == Node.ELEMENT_NODE) {
                                    Element verseElement = (Element) verseNode;
                                    int verseNumber = Integer.parseInt(verseElement.getAttribute("vnumber"));
                                    String verseText = verseElement.getTextContent().trim();

                                    Verse verse = new Verse(verseNumber, verseText);
                                    chapter.getVerses().add(verse);
                                }
                            }
                            book.getChapters().add(chapter);
                        }
                    }

                    bible.getBooks().add(book);
//                    System.out.println("Loaded Book " + bookNumber + ": " + bookName);
                }
            }

//            System.out.println("✅ Bible XML loaded successfully!");
            return bible;

        } catch (Exception e) {
//            System.out.println("❌ Failed to load Bible XML file.");
            e.printStackTrace();
        }

        return null;
    }
}
