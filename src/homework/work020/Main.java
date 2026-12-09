package work020;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Точка входа.
 * Пример запуска:
 *   java work020.Main src/homework/work020/keys.txt src/homework/work020/student.txt
 */
public class Main {

    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Использование: Main <файл_ключей> <файл_ответов_ученика>");
            System.out.println("Пример: Main src/homework/work020/keys.txt src/homework/work020/student.txt");
            System.exit(1);
        }

        try (AnnotationConfigApplicationContext context =
                     new AnnotationConfigApplicationContext(AppConfig.class)) {

            ResultsProcessor processor = context.getBean("ResultsProcessor", ResultsProcessor.class);
            int score = processor.calculateTotalScore(args[0], args[1]);
            System.out.println("Суммарный балл: " + score);
        } catch (Exception e) {
            System.err.println("Ошибка: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
}
