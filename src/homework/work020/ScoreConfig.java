package work020;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * Конфигурация баллов за группы заданий.
 * Значения берутся из application.properties.
 */
@Component
public class ScoreConfig {

    private final int group1Score;
    private final int group2Score;
    private final int group3Score;

    public ScoreConfig(
            @Value("${score.group1}") int group1Score,
            @Value("${score.group2}") int group2Score,
            @Value("${score.group3}") int group3Score) {
        this.group1Score = group1Score;
        this.group2Score = group2Score;
        this.group3Score = group3Score;
    }

    public int getGroup1Score() {
        return group1Score;
    }

    public int getGroup2Score() {
        return group2Score;
    }

    public int getGroup3Score() {
        return group3Score;
    }

    /**
     * Возвращает количество баллов за задание по его номеру (1–10).
     */
    public int getScoreForTask(int taskNumber) {
        if (taskNumber >= 1 && taskNumber <= 4) {
            return group1Score;
        } else if (taskNumber >= 5 && taskNumber <= 8) {
            return group2Score;
        } else if (taskNumber >= 9 && taskNumber <= 10) {
            return group3Score;
        }
        throw new IllegalArgumentException("Номер задания должен быть от 1 до 10, получено: " + taskNumber);
    }
}
