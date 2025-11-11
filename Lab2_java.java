/**
 * Лабораторна робота №2 з програмування мовою Java
 * Тема: Рядки (StringBuffer)
 * Завдання: У кожному слові видалити всі попередні входження останньої літери
 *
 * Номер залікової книжки: 3416
 * C3 = 3416 mod 3 = 2 (StringBuffer)
 * C17 = 3416 mod 17 = 16
 */

public class Lab2_java {

    /**
     * Метод обробляє текст та видаляє в кожному слові
     * всі попередні входження останньої літери цього слова
     *
     * @param text вхідний текст
     * @return оброблений текст
     */
    public static String processText(String text) {
        try {
            if (text == null || text.isEmpty()) {
                throw new IllegalArgumentException(
                        "Текст не може бути порожнім"
                );
            }

            // Розділяємо текст на слова
            String[] words = text.split("\\s+");
            StringBuffer resultBuffer = new StringBuffer();

            // Обробляємо кожне слово
            for (int i = 0; i < words.length; i++) {
                StringBuffer word = new StringBuffer(words[i]);

                // Знаходимо останню літеру слова
                if (word.length() > 0) {
                    char lastChar = word.charAt(word.length() - 1);

                    // Видаляємо всі попередні входження останньої літери
                    for (int j = word.length() - 2; j >= 0; j--) {
                        if (word.charAt(j) == lastChar) {
                            word.deleteCharAt(j);
                        }
                    }
                }

                resultBuffer.append(word);

                // Додаємо пробіл між словами
                if (i < words.length - 1) {
                    resultBuffer.append(" ");
                }
            }

            return resultBuffer.toString();

        } catch (IllegalArgumentException e) {
            System.err.println("Помилка: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            System.err.println("Помилка обробки: " + e.getMessage());
            throw new RuntimeException("Помилка під час обробки тексту", e);
        }
    }

    /**
     * Головний метод програми
     */
    public static void main(String[] args) {
        try {
            // Приклад 1
            String inputText1 = "Hello banana programming";
            String result1 = processText(inputText1);
            System.out.println("Вхід: \"" + inputText1 + "\"");
            System.out.println("Вихід: \"" + result1 + "\"");
            System.out.println();

            // Приклад 2
            String inputText2 = "Java stream processing";
            String result2 = processText(inputText2);
            System.out.println("Вхід: \"" + inputText2 + "\"");
            System.out.println("Вихід: \"" + result2 + "\"");
            System.out.println();

            // Приклад 3
            String inputText3 = "level radar noon";
            String result3 = processText(inputText3);
            System.out.println("Вхід: \"" + inputText3 + "\"");
            System.out.println("Вихід: \"" + result3 + "\"");

        } catch (Exception e) {
            System.err.println("Помилка в головній програмі");
            e.printStackTrace();
        }
    }
}