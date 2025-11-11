package lab5;


/**
 * Клас, що представляє рубін.
 * Рубіни мають середній якісний коефіцієнт та значну вартість.
 *
 * @author Студент (залікова книжка 3416)
 * @version 1.0
 */
public class Ruby extends Gemstone {

    /**
     * Конструктор для ініціалізації рубіна.
     *
     * @param name назва рубіна
     * @param caratWeight вага в каратах
     * @param pricePerCarat ціна за карат
     * @param transparency прозорість у відсотках
     * @throws IllegalArgumentException якщо параметри некоректні
     */
    public Ruby(String name, double caratWeight,
                double pricePerCarat, double transparency) {
        super(name, caratWeight, pricePerCarat, transparency);
    }

    @Override
    public String getType() {
        return "Рубін";
    }

    /**
     * Рубіни мають середній якісний коефіцієнт — 1.2.
     *
     * @return якісний коефіцієнт 1.2
     */
    @Override
    public double getQualityFactor() {
        return 1.2;
    }
}
