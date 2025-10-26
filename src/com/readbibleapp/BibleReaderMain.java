package com.readbibleapp;

import java.util.Scanner;

public class BibleReaderMain {
    public static void main(String[] args) {

        String filePath = "C:\\Users\\DELL\\OneDrive\\Desktop\\Semicolon\\JAVA\\Task\\SF_2009-01-23_ENG_KJV_(KING JAMES VERSION)(2).xml";
        Bible bible = BibleXMLReader.loadBible(filePath);

        if (bible == null) {
            System.out.println("❌ Failed to load Bible XML file.");
            return;
        }

        System.out.println("✅ Welcome to Chi Chi Chief Uzor Bible App!\n");

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("""
                What would you like to do?
                1️⃣  Find Book
                2️⃣  Find Chapter
                3️⃣  Find Verse
                4️⃣  Search Keyword
                0️⃣  Exit
                """);

            System.out.print("👉 Enter option: ");
            String choiceInput = scanner.nextLine().trim();
            int choice;

            try {
                choice = Integer.parseInt(choiceInput);
            } catch (NumberFormatException e) {
                System.out.println("⚠️ Invalid option. Enter a number between 0 and 4.\n");
                continue;
            }

            switch (choice) {
                case 1 -> {
                    String bookName;
                    while (true) {
                        System.out.print("Enter book name: ");
                        bookName = scanner.nextLine().trim();

                        if (bible.findBookByName(bookName) != null) {
                            break;
                        } else if (bookName.matches("\\d+")) {
                            System.out.println("⚠️ Book name cannot be a number. Eneter a valid name.");
                        } else {
                            System.out.println("⚠️ Book not found. Try again.");
                        }
                    }
                    BibleBook book = bible.findBookByName(bookName);
                    System.out.println(book);
                }

                case 2 -> {
                    String bookName;
                    while (true) {
                        System.out.print("Enter book name: ");
                        bookName = scanner.nextLine().trim();

                        if (bible.findBookByName(bookName) != null) {
                            break;
                        } else if (bookName.matches("\\d+")) {
                            System.out.println("⚠️ Book name cannot be a number. Eneter a valid name.");
                        } else {
                            System.out.println("⚠️ Book not found. Try again.");
                        }
                    }

                    int chapterNumber;
                    while (true) {
                        System.out.print("Enter chapter number: ");
                        String chapterInput = scanner.nextLine().trim();
                        try {
                            chapterNumber = Integer.parseInt(chapterInput);
                            Chapter chapter = bible.findChapter(bookName, chapterNumber);
                            if (chapter != null) {
                                System.out.println(chapter);
                                break;
                            } else {
                                System.out.println("⚠️ Chapter not found. Try again.");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("⚠️ Invalid chapter number. Enter a valid number.");
                        }
                    }
                }

                case 3 -> {
                    String bookName;
                    while (true) {
                        System.out.print("Enter book name: ");
                        bookName = scanner.nextLine().trim();
                        if (bible.findBookByName(bookName) != null) {
                            break;
                        } else if (bookName.matches("\\d+")) {
                            System.out.println("⚠️ Book name cannot be a number. Enter a valid name.");
                        } else {
                            System.out.println("⚠️ Book not found. Try again.");
                        }
                    }

                    int chapterNumber;
                    while (true) {
                        System.out.print("Enter chapter number: ");
                        String chapterInput = scanner.nextLine().trim();
                        try {
                            chapterNumber = Integer.parseInt(chapterInput);
                            Chapter chapter = bible.findChapter(bookName, chapterNumber);
                            if (chapter != null) {
                                break;
                            } else {
                                System.out.println("⚠️ Chapter not found. Try again.");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("⚠️ Invalid chapter number. Enter a valid number.");
                        }
                    }

                    int verseNumber;
                    while (true) {
                        System.out.print("Enter verse number: ");
                        String verseInput = scanner.nextLine().trim();
                        try {
                            verseNumber = Integer.parseInt(verseInput);
                            Verse verse = bible.findVerse(bookName, chapterNumber, verseNumber);
                            if (verse != null) {
                                System.out.println(verse);
                                break;
                            } else {
                                System.out.println("⚠️ Verse not found. Try again.");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("⚠️ Invalid verse number. Enter a valid number.");
                        }
                    }
                }

                case 4 -> {
                    System.out.print("Enter keyword: ");
                    String keyword = scanner.nextLine();
                    bible.searchKeyword(keyword);
                }

                case 0 -> {
                    System.out.println("👋 Exiting program. Goodbye!");
                    return;
                }

                default -> System.out.println("⚠️ Invalid choice. Enter a number between 0 and 4.");
            }

            System.out.println("\n--------------------------\n");
        }
    }
}
