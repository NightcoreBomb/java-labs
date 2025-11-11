package lab4;

/**
 * Клас, що представляє розділовий знак.
 *
 * @author Student (залікова книжка 3416)
 * @version 1.0
 */
public class Punctuation {

    private char mark;

    /**
     * Конструктор класу Punctuation.
     *
     * @param mark розділовий знак
     */
    public Punctuation(char mark) {
        this.mark = mark;
    }

    /**
     * Повертає розділовий знак.
     *
     * @return розділовий знак
     */
    public char getMark() {
        return mark;
    }

    /**
     * Встановлює новий розділовий знак.
     *
     * @param mark новий розділовий знак
     */
    public void setMark(char mark) {
        this.mark = mark;
    }

    @Override
    public String toString() {
        return String.valueOf(mark);
    }
}
