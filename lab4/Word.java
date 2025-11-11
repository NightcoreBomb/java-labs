package lab4;


/**
 * Клас, що представляє слово як масив літер.
 *
 * @author Student (залікова книжка 3416)
 * @version 1.0
 */
public class Word {

    private Letter[] letters;

    /**
     * Конструктор класу Word з рядком.
     *
     * @param word рядок, який буде розбитий на літери
     */
    public Word(String word) {
        this.letters = new Letter[word.length()];
        for (int i = 0; i < word.length(); i++) {
            this.letters[i] = new Letter(word.charAt(i));
        }
    }

    /**
     * Конструктор класу Word з масивом літер.
     *
     * @param letters масив літер
     */
    public Word(Letter[] letters) {
        this.letters = letters;
    }

    /**
     * Повертає масив літер слова.
     *
     * @return масив літер
     */
    public Letter[] getLetters() {
        return letters;
    }

    /**
     * Встановлює новий масив літер.
     *
     * @param letters новий масив літер
     */
    public void setLetters(Letter[] letters) {
        this.letters = letters;
    }

    /**
     * Видаляє всі попередні входження останньої літери слова.
     *
     * @return оброблене слово (як новий об'єкт Word)
     */
    public Word removeLastLetterOccurrences() {
        if (letters.length == 0) {
            return new Word(new Letter[0]);
        }

        // Отримуємо останню літеру
        char lastChar = letters[letters.length - 1].getCharacter();

        // Лічимо, скільки литер залишиться
        int countToKeep = 1; // остання літера буде залишена
        for (int i = letters.length - 2; i >= 0; i--) {
            if (letters[i].getCharacter() != lastChar) {
                countToKeep++;
            }
        }

        // Створюємо новий масив
        Letter[] newLetters = new Letter[countToKeep];
        int index = 0;

        for (int i = 0; i < letters.length - 1; i++) {
            if (letters[i].getCharacter() != lastChar) {
                newLetters[index++] = new Letter(
                        letters[i].getCharacter()
                );
            }
        }

        // Додаємо останню літеру
        newLetters[countToKeep - 1] = new Letter(lastChar);

        return new Word(newLetters);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Letter letter : letters) {
            sb.append(letter);
        }
        return sb.toString();
    }
}


