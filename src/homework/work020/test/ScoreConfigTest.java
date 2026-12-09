package work020.test;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import work020.ScoreConfig;

import static org.junit.jupiter.api.Assertions.*;

class ScoreConfigTest {

    private ScoreConfig scoreConfig;

    @BeforeEach
    void setUp() {
        scoreConfig = new ScoreConfig(1, 2, 3);
    }

    @Test
    void gettersReturnConfiguredValues() {
        assertEquals(1, scoreConfig.getGroup1Score());
        assertEquals(2, scoreConfig.getGroup2Score());
        assertEquals(3, scoreConfig.getGroup3Score());
    }

    @ParameterizedTest
    @CsvSource({
            "1, 1", "2, 1", "3, 1", "4, 1",
            "5, 2", "6, 2", "7, 2", "8, 2",
            "9, 3", "10, 3"
    })
    void getScoreForTaskReturnsCorrectScore(int task, int expected) {
        assertEquals(expected, scoreConfig.getScoreForTask(task));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 11, -1, 100})
    void getScoreForTaskThrowsForInvalidTask(int invalid) {
        assertThrows(IllegalArgumentException.class, () -> scoreConfig.getScoreForTask(invalid));
    }

    @Test
    void customScoresAreRespected() {
        ScoreConfig custom = new ScoreConfig(5, 10, 15);
        assertEquals(5, custom.getScoreForTask(1));
        assertEquals(10, custom.getScoreForTask(5));
        assertEquals(15, custom.getScoreForTask(10));
    }
}
