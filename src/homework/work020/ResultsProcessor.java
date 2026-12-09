package work020;

import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Map;

/**
 * Bean с именем ResultsProcessor.
 * Считает суммарный балл за тест ЕГЭ по файлу ключей и файлу ответов ученика.
 */
@Component("ResultsProcessor")
public class ResultsProcessor {

    private final AnswerParser answerParser;
    private final ScoreConfig scoreConfig;

    public ResultsProcessor(AnswerParser answerParser, ScoreConfig scoreConfig) {
        this.answerParser = answerParser;
        this.scoreConfig = scoreConfig;
    }

    /**
     * Считает суммарное количество баллов.
     *
     * @param keysFilePath    путь к файлу с правильными ответами
     * @param studentFilePath путь к файлу с ответами ученика
     * @return суммарный балл
     */
    public int calculateTotalScore(Path keysFilePath, Path studentFilePath) throws IOException {
        Map<Integer, String> correctAnswers = answerParser.parse(keysFilePath);
        Map<Integer, String> studentAnswers = answerParser.parse(studentFilePath);

        int totalScore = 0;
        for (int task = 1; task <= 10; task++) {
            String correct = correctAnswers.get(task);
            String student = studentAnswers.get(task);
            if (correct != null && student != null && correct.equals(student)) {
                totalScore += scoreConfig.getScoreForTask(task);
            }
        }
        return totalScore;
    }

    /**
     * Перегрузка для строковых путей.
     */
    public int calculateTotalScore(String keysFilePath, String studentFilePath) throws IOException {
        return calculateTotalScore(Path.of(keysFilePath), Path.of(studentFilePath));
    }
}
