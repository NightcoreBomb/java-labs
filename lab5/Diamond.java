package lab5;


/**
 * Клас, що представляє алмаз.
 * Алмази мають найвищий якісний коефіцієнт та найбільшу вартість.
 *
 * @author Студент (залікова книжка 3416)
 * @version 1.0
 */
public class Diamond extends Gemstone {

    /**
     * Конструктор для ініціалізації алмаза.
     *
     * @param name назва алмаза
     * @param caratWeight вага в каратах
     * @param pricePerCarat ціна за карат
     * @param transparency прозорість у відсотках
     * @throws IllegalArgumentException якщо параметри некоректні
     */
    public Diamond(String name, double caratWeight,
                   double pricePerCarat, double transparency) {
        super(name, caratWeight, pricePerCarat, transparency);
    }

    @Override
    public String getType() {
        return "Алмаз";
    }

    /**
     * Алмази мають найвищий якісний коефіцієнт — 1.5.
     *
     * @return якісний коефіцієнт 1.5
     */
    @Override
    public double getQualityFactor() {
        return 1.5;
    }
}