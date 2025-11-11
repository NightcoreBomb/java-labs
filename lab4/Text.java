package lab4;


/**
 * Клас, що представляє текст як масив речень.
 *
 * @author Student (залікова книжка 3416)
 * @version 1.0
 */
public class Text {

    private Sentence[] sentences;

    /**
     * Конструктор класу Text з рядка.
     * Розділяє текст на речення за допомогою розділових знаків.
     *
     * @param text рядок тексту
     */
    public Text(String text) {
        parseSentences(text);
    }

    /**
     * Парсує текст на речення за розділовими знаками.
     *
     * @param text рядок тексту
     */
    private void parseSentences(String text) {
        // Нормалізуємо пробіли та табуляції
        String normalizedText = text.replaceAll("\\s+", " ").trim();

        java.util.List<Sentence> sentenceList =
                new java.util.ArrayList<>();

        // Розділяємо за крапкою, знаком питання, знаком оклику
        String[] sentenceStrings = normalizedText.split("[.!?]+");

        for (String sentStr : sentenceStrings) {
            String trimmed = sentStr.trim();
            if (!trimmed.isEmpty()) {
                sentenceList.add(new Sentence(trimmed));
            }
        }

        this.sentences = sentenceList.toArray(new Sentence[0]);
    }

    /**
     * Повертає масив речень.
     *
     * @return масив речень
     */
    public Sentence[] getSentences() {
        return sentences;
    }

    /**
     * Встановлює новий масив речень.
     *
     * @param sentences новий масив речень
     */
    public void setSentences(Sentence[] sentences) {
        this.sentences = sentences;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < sentences.length; i++) {
            sb.append(sentences[i]);
            if (i < sentences.length - 1) {
                sb.append(" ");
            }
        }
        return sb.toString();
    }
}