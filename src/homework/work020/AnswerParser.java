package work020;

import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Парсер файлов ответов в формате:
 * 1 - А
 * 2- Б
 * 3 – В
 */
@Component
public class AnswerParser {

    private static final Pattern LINE_PATTERN = Pattern.compile(
            "^\\s*(\\d+)\\s*[-–—]\\s*(.+)\\s*$"
    );

    /**
     * Читает файл и возвращает Map: номер задания → ответ (в верхнем регистре).
     */
    public Map<Integer, String> parse(Path filePath) throws IOException {
        Map<Integer, String> answers = new HashMap<>();
        try (BufferedReader reader = Files.newBufferedReader(filePath, StandardCharsets.UTF_8)) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                Matcher matcher = LINE_PATTERN.matcher(line);
                if (!matcher.matches()) {
                    throw new IllegalArgumentException(
                            "Неверный формат в строке " + lineNumber + ": '" + line + "'. Ожидается: N - Ответ"
                    );
                }
                int taskNumber = Integer.parseInt(matcher.group(1));
                String answer = normalizeAnswer(matcher.group(2));
                if (taskNumber < 1 || taskNumber > 10) {
                    throw new IllegalArgumentException(
                            "Номер задания вне диапазона 1–10 в строке " + lineNumber + ": " + taskNumber
                    );
                }
                if (answers.containsKey(taskNumber)) {
                    throw new IllegalArgumentException(
                            "Дублирующий номер задания " + taskNumber + " в строке " + lineNumber
                    );
                }
                answers.put(taskNumber, answer);
            }
        }
        return answers;
    }

    /**
     * Нормализует ответ: убирает пробелы и приводит к верхнему регистру.
     */
    public String normalizeAnswer(String rawAnswer) {
        if (rawAnswer == null) {
            return "";
        }
        return rawAnswer.trim().toUpperCase();
    }
}
