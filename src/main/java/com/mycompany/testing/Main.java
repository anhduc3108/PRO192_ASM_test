package com.mycompany.testing;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Dictionary dictionary = new Dictionary();
        FileManager fileManager = new FileManager();
        String fileName = "dictionary.txt";

        fileManager.loadDictionaryFromFile(fileName, dictionary);

        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("Choose an option (1-8): ");
            String input = scanner.nextLine().trim();

            switch (input) {
                case "1":
                    addWord(scanner, dictionary, fileManager, fileName);
                    break;
                case "2":
                    searchWord(scanner, dictionary);
                    break;
                case "3":
                    searchWordsByPrefix(scanner, dictionary);
                    break;
                case "4":
                    updateWord(scanner, dictionary, fileManager, fileName);
                    break;
                case "5":
                    deleteWord(scanner, dictionary, fileManager, fileName);
                    break;
                case "6":
                    dictionary.showAllWords();
                    break;
                case "7":
                    showStatistics(dictionary);
                    break;
                case "8":
                    fileManager.saveDictionaryToFile(fileName, dictionary);
                    System.out.println("Data saved to " + fileName);
                    System.out.println("Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid input. Please choose from 1 to 8.");
            }
            System.out.println();
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("===== Dictionary System =====");
        System.out.println("1. Add word");
        System.out.println("2. Search word");
        System.out.println("3. Search words by prefix");
        System.out.println("4. Update word");
        System.out.println("5. Delete word");
        System.out.println("6. Show all words");
        System.out.println("7. Statistics (total words)");
        System.out.println("8. Exit");
    }

    private static void addWord(Scanner scanner, Dictionary dictionary, FileManager fileManager, String fileName) {
        System.out.print("Enter word: ");
        String word = scanner.nextLine().trim();
        if (word.isEmpty()) {
            System.out.println("Word cannot be empty.");
            return;
        }

        System.out.print("Enter meaning: ");
        String meaning = scanner.nextLine().trim();
        if (meaning.isEmpty()) {
            System.out.println("Meaning cannot be empty.");
            return;
        }

        boolean success = dictionary.addWord(word, meaning);
        if (success) {
            fileManager.saveDictionaryToFile(fileName, dictionary);
            System.out.println("Word added successfully.");
        } else {
            System.out.println("Duplicate word. Cannot add.");
        }
    }

    private static void searchWord(Scanner scanner, Dictionary dictionary) {
        System.out.print("Enter word to search: ");
        String word = scanner.nextLine().trim();
        if (word.isEmpty()) {
            System.out.println("Word cannot be empty.");
            return;
        }

        Word found = dictionary.searchWord(word);
        if (found == null) {
            System.out.println("Word not found");
        } else {
            System.out.println("Meaning: " + found.getMeaning());
        }
    }

    private static void searchWordsByPrefix(Scanner scanner, Dictionary dictionary) {
        System.out.print("Enter prefix to search: ");
        String prefix = scanner.nextLine().trim();
        if (prefix.isEmpty()) {
            System.out.println("Prefix cannot be empty.");
            return;
        }

        List<Word> foundWords = dictionary.searchWordsByPrefix(prefix);
        if (foundWords.isEmpty()) {
            System.out.println("No words found with this prefix.");
            return;
        }

        System.out.println("Words found:");
        for (Word w : foundWords) {
            System.out.println(w.getWord() + ": " + w.getMeaning());
        }
    }

    private static void updateWord(Scanner scanner, Dictionary dictionary, FileManager fileManager, String fileName) {
        System.out.print("Enter word to update: ");
        String word = scanner.nextLine().trim();
        if (word.isEmpty()) {
            System.out.println("Word cannot be empty.");
            return;
        }

        Word found = dictionary.searchWord(word);
        if (found == null) {
            System.out.println("Word not found");
            return;
        }

        System.out.println("Current meaning: " + found.getMeaning());
        System.out.print("Enter new meaning: ");
        String newMeaning = scanner.nextLine().trim();
        if (newMeaning.isEmpty()) {
            System.out.println("Meaning cannot be empty.");
            return;
        }

        boolean success = dictionary.updateWord(word, newMeaning);
        if (success) {
            fileManager.saveDictionaryToFile(fileName, dictionary);
            System.out.println("Word updated successfully.");
        } else {
            System.out.println("Word not found");
        }
    }

    private static void deleteWord(Scanner scanner, Dictionary dictionary, FileManager fileManager, String fileName) {
        System.out.print("Enter word to delete: ");
        String word = scanner.nextLine().trim();
        if (word.isEmpty()) {
            System.out.println("Word cannot be empty.");
            return;
        }

        boolean success = dictionary.deleteWord(word);
        if (success) {
            fileManager.saveDictionaryToFile(fileName, dictionary);
            System.out.println("Word deleted successfully.");
        } else {
            System.out.println("Word not found");
        }
    }

    private static void showStatistics(Dictionary dictionary) {
        System.out.println("Total words: " + dictionary.getTotalWords());
    }
}
