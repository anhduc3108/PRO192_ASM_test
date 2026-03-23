package com.mycompany.testing;

import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Dictionary {
    private HashMap<String, Word> words;

    public Dictionary() {
        words = new HashMap<String, Word>();
    }

    public boolean addWord(String word, String meaning) {
        String key = word.toLowerCase();
        if (words.containsKey(key)) {
            return false;
        }
        Word newWord = new Word(word, meaning);
        words.put(key, newWord);
        return true;
    }

    public Word searchWord(String word) {
        String key = word.toLowerCase();
        return words.get(key);
    }

    public boolean updateWord(String word, String newMeaning) {
        String key = word.toLowerCase();
        Word existingWord = words.get(key);
        if (existingWord == null) {
            return false;
        }
        existingWord.setMeaning(newMeaning);
        return true;
    }

    public boolean deleteWord(String word) {
        String key = word.toLowerCase();
        return words.remove(key) != null;
    }

    public List<Word> searchWordsByPrefix(String prefix) {
        List<Word> result = new ArrayList<Word>();
        String lowerPrefix = prefix.toLowerCase();

        for (Map.Entry<String, Word> entry : words.entrySet()) {
            if (entry.getKey().startsWith(lowerPrefix)) {
                result.add(entry.getValue());
            }
        }

        return result;
    }

    public int getTotalWords() {
        return words.size();
    }

    public void showAllWords() {
        if (words.isEmpty()) {
            System.out.println("Dictionary is empty.");
            return;
        }

        System.out.println("----- All Words -----");
        for (Map.Entry<String, Word> entry : words.entrySet()) {
            Word w = entry.getValue();
            System.out.println(w.getWord() + ": " + w.getMeaning());
        }
    }

    public HashMap<String, Word> getWords() {
        return words;
    }
}
