package work020.test;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import work020.AnswerParser;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class AnswerParserTest {

    private AnswerParser parser;

    @TempDir
    Path tempDir;

    @BeforeEach
    void setUp() {
        parser = new AnswerParser();
    }

    @Test
    void parseValidFileReturnsCorrectMap() throws IOException {
        Path file = tempDir.resolve("answers.txt");
        Files.writeString(file, """
                1 - А
                2- Б
                3 – В
                4 — Г
                5 - A
                6-B
                7 - С
                8 - D
                9 - Е
                10 - Ё
                """, StandardCharsets.UTF_8);

        Map<Integer, String> result = parser.parse(file);

        assertEquals(10, result.size());
        assertEquals("А", result.get(1));
        assertEquals("Б", result.get(2));
        assertEquals("В", result.get(3));
        assertEquals("Г", result.get(4));
        assertEquals("A", result.get(5));
        assertEquals("B", result.get(6));
        assertEquals("С", result.get(7));
        assertEquals("D", result.get(8));
        assertEquals("Е", result.get(9));
        assertEquals("Ё", result.get(10));
    }

    @Test
    void parseSkipsEmptyLines() throws IOException {
        Path file = tempDir.resolve("answers.txt");
        Files.writeString(file, "1 - А\n\n2 - Б\n", StandardCharsets.UTF_8);

        Map<Integer, String> result = parser.parse(file);
        assertEquals(2, result.size());
        assertEquals("А", result.get(1));
        assertEquals("Б", result.get(2));
    }

    @Test
    void parseThrowsOnInvalidFormat() throws IOException {
        Path file = tempDir.resolve("bad.txt");
        Files.writeString(file, "просто текст без номера", StandardCharsets.UTF_8);

        assertThrows(IllegalArgumentException.class, () -> parser.parse(file));
    }

    @Test
    void parseThrowsOnDuplicateTask() throws IOException {
        Path file = tempDir.resolve("dup.txt");
        Files.writeString(file, "1 - А\n1 - Б\n", StandardCharsets.UTF_8);

        assertThrows(IllegalArgumentException.class, () -> parser.parse(file));
    }

    @Test
    void parseThrowsOnOutOfRangeTask() throws IOException {
        Path file = tempDir.resolve("range.txt");
        Files.writeString(file, "11 - А", StandardCharsets.UTF_8);

        assertThrows(IllegalArgumentException.class, () -> parser.parse(file));
    }

    @Test
    void normalizeAnswerTrimsAndUpperCases() {
        assertEquals("А", parser.normalizeAnswer("  а  "));
        assertEquals("B", parser.normalizeAnswer("b"));
        assertEquals("", parser.normalizeAnswer("   "));
        assertEquals("", parser.normalizeAnswer(null));
        assertEquals("Ё", parser.normalizeAnswer("ё"));
    }
}
