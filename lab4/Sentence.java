package lab4;


/**
 * Клас, що представляє речення як масив слів та розділових знаків.
 *
 * @author Student (залікова книжка 3416)
 * @version 1.0
 */
public class Sentence {

    private Word[] words;
    private Punctuation[] punctuation;

    /**
     * Конструктор класу Sentence з рядка.
     * Розділяє рядок на слова та розділові знаки.
     *
     * @param sentence рядок, що представляє речення
     */
    public Sentence(String sentence) {
        parseSentence(sentence);
    }

    /**
     * Парсує рядок речення на слова та розділові знаки.
     *
     * @param sentence рядок речення
     */
    private void parseSentence(String sentence) {
        java.util.List<Word> wordList = new java.util.ArrayList<>();
        java.util.List<Punctuation> punctList =
                new java.util.ArrayList<>();

        StringBuilder currentWord = new StringBuilder();

        for (char ch : sentence.toCharArray()) {
            if (Character.isLetter(ch)) {
                currentWord.append(ch);
            } else if (!Character.isWhitespace(ch)) {
                // Це розділовий знак
                if (currentWord.length() > 0) {
                    wordList.add(new Word(currentWord.toString()));
                    currentWord = new StringBuilder();
                }
                punctList.add(new Punctuation(ch));
            } else if (currentWord.length() > 0) {
                // Пробіл або табуляція
                wordList.add(new Word(currentWord.toString()));
                currentWord = new StringBuilder();
            }
        }

        if (currentWord.length() > 0) {
            wordList.add(new Word(currentWord.toString()));
        }

        this.words = wordList.toArray(new Word[0]);
        this.punctuation = punctList.toArray(new Punctuation[0]);
    }

    /**
     * Повертає масив слів речення.
     *
     * @return масив слів
     */
    public Word[] getWords() {
        return words;
    }

    /**
     * Повертає масив розділових знаків.
     *
     * @return масив розділових знаків
     */
    public Punctuation[] getPunctuation() {
        return punctuation;
    }

    /**
     * Встановлює новий масив слів.
     *
     * @param words новий масив слів
     */
    public void setWords(Word[] words) {
        this.words = words;
    }

    /**
     * Встановлює новий масив розділових знаків.
     *
     * @param punctuation новий масив розділових знаків
     */
    public void setPunctuation(Punctuation[] punctuation) {
        this.punctuation = punctuation;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        int punctIndex = 0;

        for (int i = 0; i < words.length; i++) {
            sb.append(words[i]);
            if (i < words.length - 1) {
                sb.append(" ");
            }
            if (punctIndex < punctuation.length) {
                sb.append(punctuation[punctIndex++]);
            }
        }

        while (punctIndex < punctuation.length) {
            sb.append(punctuation[punctIndex++]);
        }

        return sb.toString();
    }
}

