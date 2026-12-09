package work020.test;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import work020.AnswerParser;
import work020.ResultsProcessor;
import work020.ScoreConfig;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class ResultsProcessorTest {

    private ResultsProcessor processor;

    @TempDir
    Path tempDir;

    @BeforeEach
    void setUp() {
        ScoreConfig scoreConfig = new ScoreConfig(1, 2, 3);
        processor = new ResultsProcessor(new AnswerParser(), scoreConfig);
    }

    private Path writeFile(String name, String content) throws IOException {
        Path file = tempDir.resolve(name);
        Files.writeString(file, content, StandardCharsets.UTF_8);
        return file;
    }

    @Test
    void calculateTotalScoreAllCorrect() throws IOException {
        Path keys = writeFile("keys.txt", """
                1 - А
                2 - Б
                3 - В
                4 - Г
                5 - Д
                6 - Е
                7 - Ж
                8 - З
                9 - И
                10 - К
                """);
        Path student = writeFile("student.txt", """
                1 - А
                2 - Б
                3 - В
                4 - Г
                5 - Д
                6 - Е
                7 - Ж
                8 - З
                9 - И
                10 - К
                """);

        // 4*1 + 4*2 + 2*3 = 18
        assertEquals(18, processor.calculateTotalScore(keys, student));
    }

    @Test
    void calculateTotalScoreNoneCorrect() throws IOException {
        Path keys = writeFile("keys.txt", """
                1 - А
                2 - Б
                3 - В
                4 - Г
                5 - Д
                6 - Е
                7 - Ж
                8 - З
                9 - И
                10 - К
                """);
        Path student = writeFile("student.txt", """
                1 - Б
                2 - А
                3 - Г
                4 - В
                5 - Е
                6 - Д
                7 - З
                8 - Ж
                9 - К
                10 - И
                """);

        assertEquals(0, processor.calculateTotalScore(keys, student));
    }

    @Test
    void calculateTotalScorePartialCorrect() throws IOException {
        Path keys = writeFile("keys.txt", """
                1 - А
                2 - Б
                3 - В
                4 - Г
                5 - Д
                6 - Е
                7 - Ж
                8 - З
                9 - И
                10 - К
                """);
        // Верно: 1 (1), 5 (2), 9 (3) → 6
        Path student = writeFile("student.txt", """
                1 - А
                2 - X
                3 - X
                4 - X
                5 - Д
                6 - X
                7 - X
                8 - X
                9 - И
                10 - X
                """);

        assertEquals(6, processor.calculateTotalScore(keys, student));
    }

    @Test
    void calculateTotalScoreCaseInsensitive() throws IOException {
        Path keys = writeFile("keys.txt", """
                1 - а
                2-Б
                5 - д
                9-и
                """);
        Path student = writeFile("student.txt", """
                1 - А
                2 - б
                5 - Д
                9 - И
                """);

        // 1+1+2+3 = 7
        assertEquals(7, processor.calculateTotalScore(keys, student));
    }

    @Test
    void calculateTotalScoreMissingStudentAnswers() throws IOException {
        Path keys = writeFile("keys.txt", """
                1 - А
                2 - Б
                3 - В
                4 - Г
                5 - Д
                6 - Е
                7 - Ж
                8 - З
                9 - И
                10 - К
                """);
        Path student = writeFile("student.txt", """
                1 - А
                2 - Б
                3 - В
                4 - Г
                """);

        assertEquals(4, processor.calculateTotalScore(keys, student));
    }

    @Test
    void calculateTotalScoreStringPaths() throws IOException {
        Path keys = writeFile("keys.txt", "1 - А\n5 - Д\n9 - И");
        Path student = writeFile("student.txt", "1 - А\n5 - Д\n9 - И");

        assertEquals(6, processor.calculateTotalScore(keys.toString(), student.toString()));
    }

    @Test
    void calculateTotalScoreWithCustomConfig() throws IOException {
        ResultsProcessor custom = new ResultsProcessor(new AnswerParser(), new ScoreConfig(10, 20, 30));
        Path keys = writeFile("keys.txt", "1 - А\n5 - Д\n9 - И");
        Path student = writeFile("student.txt", "1 - А\n5 - Д\n9 - И");

        assertEquals(60, custom.calculateTotalScore(keys, student));
    }
}
