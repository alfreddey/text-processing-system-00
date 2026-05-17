package org.example.textprocessing.exercises;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class TextProcessingExercisesTest {

    private final TextProcessingExercises exercises = new TextProcessingExercises();

    @Nested
    @DisplayName("Problem 1: toWords")
    class ToWordsTests {

        @Test
        void splitsMultipleLinesIntoFlatWordList() {
            var lines = List.of("hello world", "foo bar baz");
            assertEquals(List.of("hello", "world", "foo", "bar", "baz"), exercises.toWords(lines));
        }

        @Test
        void handlesSingleLine() {
            var lines = List.of("one two three");
            assertEquals(List.of("one", "two", "three"), exercises.toWords(lines));
        }

        @Test
        void handlesEmptyLines() {
            var lines = List.of("", "hello", "");
            assertEquals(List.of("hello"), exercises.toWords(lines));
        }

        @Test
        void handlesEmptyList() {
            assertEquals(List.of(), exercises.toWords(List.of()));
        }

        @Test
        void handlesExtraWhitespaceBetweenWords() {
            var lines = List.of("hello    world");
            assertEquals(List.of("hello", "world"), exercises.toWords(lines));
        }
    }

    @Nested
    @DisplayName("Problem 2: toCleanWords")
    class ToCleanWordsTests {

        @Test
        void stripsPunctuationFromWords() {
            var lines = List.of("hello, world!", "foo... bar!!");
            assertEquals(List.of("hello", "world", "foo", "bar"), exercises.toCleanWords(lines));
        }

        @Test
        void stripsDigitsAndSymbols() {
            var lines = List.of("hello123 world_42");
            assertEquals(List.of("hello", "world"), exercises.toCleanWords(lines));
        }

        @Test
        void removesTokensThatBecomeEmpty() {
            var lines = List.of("123 !!! ,.,.");
            assertEquals(List.of(), exercises.toCleanWords(lines));
        }

        @Test
        void preservesLettersOnly() {
            var lines = List.of("don't can't");
            assertEquals(List.of("dont", "cant"), exercises.toCleanWords(lines));
        }
    }

    @Nested
    @DisplayName("Problem 3: wordFrequency")
    class WordFrequencyTests {

        @Test
        void countsWordsCaseInsensitively() {
            var lines = List.of("Hello hello", "world WORLD");
            assertEquals(Map.of("hello", 2L, "world", 2L), exercises.wordFrequency(lines));
        }

        @Test
        void handlesDistinctWords() {
            var lines = List.of("a b c");
            assertEquals(Map.of("a", 1L, "b", 1L, "c", 1L), exercises.wordFrequency(lines));
        }

        @Test
        void handlesSingleWordRepeated() {
            var lines = List.of("go go go");
            assertEquals(Map.of("go", 3L), exercises.wordFrequency(lines));
        }

        @Test
        void handlesEmptyList() {
            assertEquals(Map.of(), exercises.wordFrequency(List.of()));
        }
    }

    @Nested
    @DisplayName("Problem 4: linesContainingAllTerms")
    class LinesContainingAllTermsTests {

        @Test
        void returnsLinesContainingAllTerms() {
            var lines = List.of("The quick brown fox", "jumps over the lazy dog", "quick fox jumps");
            var terms = List.of("quick", "fox");
            assertEquals(List.of("The quick brown fox", "quick fox jumps"), exercises.linesContainingAllTerms(lines, terms));
        }

        @Test
        void caseInsensitiveMatch() {
            var lines = List.of("Hello World", "Goodbye World");
            var terms = List.of("hello", "world");
            assertEquals(List.of("Hello World"), exercises.linesContainingAllTerms(lines, terms));
        }

        @Test
        void emptyResultWhenNoLineMatches() {
            var lines = List.of("abc", "def");
            var terms = List.of("xyz");
            assertEquals(List.of(), exercises.linesContainingAllTerms(lines, terms));
        }

        @Test
        void singleTerm() {
            var lines = List.of("hello world", "goodbye world");
            var terms = List.of("world");
            assertEquals(List.of("hello world", "goodbye world"), exercises.linesContainingAllTerms(lines, terms));
        }
    }

    @Nested
    @DisplayName("Problem 5: bigrams")
    class BigramsTests {

        @Test
        void generatesBigramsAcrossLines() {
            var lines = List.of("the cat sat", "hello world");
            assertEquals(List.of("the cat", "cat sat", "hello world"), exercises.bigrams(lines));
        }

        @Test
        void singleWordLinesProduceNoBigrams() {
            var lines = List.of("hello", "world");
            assertEquals(List.of(), exercises.bigrams(lines));
        }

        @Test
        void emptyLinesProduceNoBigrams() {
            var lines = List.of("", "a b");
            assertEquals(List.of("a b"), exercises.bigrams(lines));
        }

        @Test
        void handlesEmptyList() {
            assertEquals(List.of(), exercises.bigrams(List.of()));
        }

        @Test
        void threeWordsProducesTwoBigrams() {
            var lines = List.of("a b c");
            assertEquals(List.of("a b", "b c"), exercises.bigrams(lines));
        }
    }
}
