package com.mycompany.testing;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Map;

public class FileManager {
    public void loadDictionaryFromFile(String fileName, Dictionary dictionary) {
        File file = new File(fileName);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }

                int index = line.indexOf(":");
                if (index == -1) {
                    continue;
                }

                String word = line.substring(0, index).trim();
                String meaning = line.substring(index + 1).trim();

                if (!word.isEmpty() && !meaning.isEmpty()) {
                    dictionary.addWord(word, meaning);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading file: " + e.getMessage());
        }
    }

    public void saveDictionaryToFile(String fileName, Dictionary dictionary) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {
            for (Map.Entry<String, Word> entry : dictionary.getWords().entrySet()) {
                Word w = entry.getValue();
                bw.write(w.getWord() + ":" + w.getMeaning());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }
}
