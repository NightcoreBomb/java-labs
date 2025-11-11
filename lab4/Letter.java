package lab4;

/**
 * Клас, що представляє одну літеру.
 *
 * @author Student (залікова книжка 3416)
 * @version 1.0
 */
public class Letter {

    private char character;

    /**
     * Конструктор класу Letter.
     *
     * @param character символ літери
     */
    public Letter(char character) {
        this.character = character;
    }

    /**
     * Повертає символ літери.
     *
     * @return символ
     */
    public char getCharacter() {
        return character;
    }

    /**
     * Встановлює новий символ літери.
     *
     * @param character новий символ
     */
    public void setCharacter(char character) {
        this.character = character;
    }

    @Override
    public String toString() {
        return String.valueOf(character);
    }
}