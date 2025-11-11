package lab4;


/**
 * Виконавчий клас, що обробляє текст.
 *
 * Завдання: у кожному слові видалити всі попередні входження
 * останньої літери цього слова.
 *
 * Лабораторна робота №2 (модифікована)
 * Залікова книжка: 3416
 * C3 = 3416 mod 3 = 2
 * C17 = 3416 mod 17 = 16
 *
 * @author Student (залікова книжка 3416)
 * @version 1.0
 */
public class TextProcessor {

    /**
     * Обробляє текст, видаляючи в кожному слові всі попередні
     * входження останньої літери.
     *
     * @param text вхідний текст як об'єкт класу Text
     * @return оброблений текст як об'єкт класу Text
     */
    public static Text processText(Text text) {
        Sentence[] sentences = text.getSentences();
        Sentence[] processedSentences = new Sentence[sentences.length];

        for (int i = 0; i < sentences.length; i++) {
            Word[] words = sentences[i].getWords();
            Word[] processedWords = new Word[words.length];

            for (int j = 0; j < words.length; j++) {
                processedWords[j] = words[j].removeLastLetterOccurrences();
            }

            // Створюємо нове речення з оброблених слів
            Sentence newSentence = new Sentence("");
            newSentence.setWords(processedWords);
            newSentence.setPunctuation(sentences[i].getPunctuation());
            processedSentences[i] = newSentence;
        }

        Text processedText = new Text("");
        processedText.setSentences(processedSentences);
        return processedText;
    }

    /**
     * Точка входу в програму.
     * Демонструє роботу з текстом.
     *
     * @param args аргументи командного рядка (не використовуються)
     */
    public static void main(String[] args) {
        // Приклад 1
        String inputText1 = "Hello banana programming";
        Text text1 = new Text(inputText1);
        Text result1 = processText(text1);

        System.out.println("Приклад 1:");
        System.out.println("Вхід:  \"" + inputText1 + "\"");
        System.out.println("Вихід: \"" + result1 + "\"");
        System.out.println();

        // Приклад 2
        String inputText2 = "Java stream processing";
        Text text2 = new Text(inputText2);
        Text result2 = processText(text2);

        System.out.println("Приклад 2:");
        System.out.println("Вхід:  \"" + inputText2 + "\"");
        System.out.println("Вихід: \"" + result2 + "\"");
        System.out.println();

        // Приклад 3 - демонстрація нормалізації пробілів
        String inputText3 = "level   radar\t\tnoon";
        Text text3 = new Text(inputText3);
        Text result3 = processText(text3);

        System.out.println("Приклад 3 (з нормалізацією пробілів):");
        System.out.println("Вхід:  \"" + inputText3 + "\"");
        System.out.println("Вихід: \"" + result3 + "\"");
    }
}