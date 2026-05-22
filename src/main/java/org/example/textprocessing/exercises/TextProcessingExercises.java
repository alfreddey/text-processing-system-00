package org.example.textprocessing.exercises;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * Text processing exercises to practice stream operations.
 * Implement each method according to its Javadoc description.
 */
public class TextProcessingExercises {
    private final Pattern WHITESPACES = Pattern.compile("\\s+");
    private final Pattern NON_LETTERS = Pattern.compile("[^a-zA-Z]+");

    /**
     * Problem 1: Lines to Words
     *
     * Given a list of lines of text, split each line by whitespace and return
     * a flat list of all words across all lines.
     *
     * Input:  ["hello world", "foo bar baz"]
     * Output: ["hello", "world", "foo", "bar", "baz"]
     */
    public List<String> toWords(List<String> lines) {
        return lines.stream()
                .flatMap(WHITESPACES::splitAsStream)
                .filter(token -> !token.isEmpty())
                .toList();
    }

    /**
     * Problem 2: Lines to Clean Words
     *
     * Given a list of lines, split each line by whitespace and strip all
     * non-letter characters (punctuation, digits, symbols) from each word.
     * Empty strings after stripping should be removed.
     *
     * Input:  ["hello, world!", "foo... bar!!"]
     * Output: ["hello", "world", "foo", "bar"]
     */
    public List<String> toCleanWords(List<String> lines) {
        return lines.stream()
                .flatMap(WHITESPACES::splitAsStream)
                .map(token -> NON_LETTERS.matcher(token).replaceAll(""))
                .filter(token -> !token.isEmpty())
                .toList();
    }

    /**
     * Problem 3: Word Frequency
     *
     * Given a list of lines, return a map where each key is a word (split by
     * whitespace) and each value is the number of times that word appears
     * across all lines (case-insensitive, all keys lowercased).
     *
     * Input:  ["Hello hello", "world WORLD"]
     * Output: {"hello": 2, "world": 2}
     */
    public Map<String, Long> wordFrequency(List<String> lines) {
        return lines.stream()
                .flatMap(WHITESPACES::splitAsStream)
                .map(String::toLowerCase)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
    }

    /**
     * Problem 4: Lines Containing All Terms
     *
     * Given a list of lines and a list of search terms, return only the lines
     * that contain ALL of the given terms (case-insensitive match within words).
     *
     * Input:  lines = ["The quick brown fox", "jumps over the lazy dog", "quick fox jumps"]
     *         terms = ["quick", "fox"]=
     * Output: ["The quick brown fox", "quick fox jumps"]
     */
    public List<String> linesContainingAllTerms(List<String> lines, List<String> terms) {
        return lines.stream()
                .filter(line -> terms.stream()
                        .allMatch(term -> line.toLowerCase().contains(term.toLowerCase())))
                .toList();
    }

    /**
     * Problem 5: Bigrams
     *
     * Given a list of lines, generate all bigrams (contiguous two-word
     * sequences) separated by a space. Each line is processed independently.
     *
     * Input:  ["the cat sat", "hello world"]
     * Output: ["the cat", "cat sat", "hello world"]
     */
    public List<String> bigrams(List<String> lines) {
        // TODO: implement
        return null;
    }

    /**
     * Problem 6: Replace Whole Words
     *
     * Given a list of lines, a target word, and a replacement word, replace
     * every whole-word occurrence of the target with the replacement.
     *
     * Rules:
     *  - Matching is case-insensitive: "cat", "Cat", and "CAT" all match target "cat".
     *  - The replacement string is inserted exactly as given (casing is NOT preserved).
     *  - Substrings inside other words must NOT be replaced. E.g. with target "cat",
     *    "cats" and "concatenate" must remain unchanged.
     *  - Lines that contain no match must be returned unchanged.
     *  - The order of lines must be preserved.
     *
     * Input:  lines = ["The cat sat on a mat", "concatenate cats", "CAT and cat"]
     *         target = "cat", replacement = "dog"
     * Output: ["The dog sat on a mat", "concatenate cats", "dog and dog"]
     */
    public List<String> replaceWholeWord(List<String> lines, String target, String replacement) {
        // TODO: implement
        return null;
    }
}
