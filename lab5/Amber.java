package lab5;



/**
 * Клас, що представляє бурштин.
 * Бурштин — напівкоштовний камінь з меншим якісним коефіцієнтом.
 *
 * @author Студент (залікова книжка 3416)
 * @version 1.0
 */
public class Amber extends Gemstone {

    /**
     * Конструктор для ініціалізації бурштину.
     *
     * @param name назва бурштину
     * @param caratWeight вага в каратах
     * @param pricePerCarat ціна за карат
     * @param transparency прозорість у відсотках
     * @throws IllegalArgumentException якщо параметри некоректні
     */
    public Amber(String name, double caratWeight,
                 double pricePerCarat, double transparency) {
        super(name, caratWeight, pricePerCarat, transparency);
    }

    @Override
    public String getType() {
        return "Бурштин";
    }

    /**
     * Бурштин має найменший якісний коефіцієнт — 0.8.
     *
     * @return якісний коефіцієнт 0.8
     */
    @Override
    public double getQualityFactor() {
        return 0.8;
    }
}
