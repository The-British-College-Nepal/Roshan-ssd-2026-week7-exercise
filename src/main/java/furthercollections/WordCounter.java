
package furthercollections;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Unique Word counter using a HashMap.
 *
 * Task 2 (Issue #2):
 * Complete addWord(), addSentence(), and outputResults().
 *
 * @author mdixon (adapted for SSD 2026 by Sudan Pudasaini)
 */
public class WordCounter {

    /**
     * Maps words to their occurrence count.
     */
    private final Map<String, Integer> wordMap = new HashMap<>();

    /**
     * Adds the given word to the occurrence count map.
     *
     * @param word the word to record
     */
    private void addWord(String word) {

        // Ignore null or empty words
        if (word == null || word.isEmpty()) {
            return;
        }

        // Increment existing count or add the word with count 1
        wordMap.put(word, wordMap.getOrDefault(word, 0) + 1);
    }

    /**
     * Adds each word in the given sentence to the occurrence count map.
     *
     * @param sentence the input sentence
     */
    public void addSentence(String sentence) {

        // Ignore null or empty sentences
        if (sentence == null || sentence.trim().isEmpty()) {
            return;
        }

        // Split sentence on spaces
        String[] words = sentence.split(" ");

        // Add each word to the map
        for (String word : words) {
            addWord(word);
        }
    }

    /**
     * Returns an unmodifiable view of the word frequency map.
     *
     * @return map of word -> count
     */
    public Map<String, Integer> getWordMap() {
        return Collections.unmodifiableMap(wordMap);
    }

    /**
     * Outputs the results of the word count to System.out.
     */
    public void outputResults() {

        for (Map.Entry<String, Integer> entry : wordMap.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}
