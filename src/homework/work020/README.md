# work020 — Обработка результатов ЕГЭ (Spring)

## Что сделано

- Bean с именем **`ResultsProcessor`**
- Метод `calculateTotalScore(keysFile, studentFile)` — считает суммарный балл
- Баллы за группы заданий настраиваются через **application.properties**:
  - `score.group1` — задания 1–4 (по умолчанию 1)
  - `score.group2` — задания 5–8 (по умолчанию 2)
  - `score.group3` — задания 9–10 (по умолчанию 3)
- Все public-методы покрыты unit-тестами

## Как положить в репозиторий

Скопируй папку `work020` в:

```
src/homework/work020/
```

Структура должна получиться такой:

```
src/homework/work020/
├── AppConfig.java
├── AnswerParser.java
├── ScoreConfig.java
├── ResultsProcessor.java
├── Main.java
├── application.properties
├── keys.txt
├── student.txt
└── test/
    ├── AnswerParserTest.java
    ├── ResultsProcessorTest.java
    ├── ResultsProcessorSpringTest.java
    └── ScoreConfigTest.java
```

## Запуск

Из корня проекта:

```bash
mvn compile exec:java -Dexec.mainClass="work020.Main" \
  -Dexec.args="src/homework/work020/keys.txt src/homework/work020/student.txt"
```

Или через IDE — запусти `work020.Main` с аргументами путей к файлам.

## Пример расчёта

`keys.txt` и `student.txt` в папке:

- Совпали: 1,2,3,5,6,8,9,10
- Баллы: 1+1+1 + 2+2 + 2 + 3+3 = **15**

## Тесты

Тесты лежат в `work020/test`. Их можно запускать из IDE (JUnit 5 уже есть в pom.xml репозитория).
