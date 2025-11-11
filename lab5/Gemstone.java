package lab5;



/**
 * Абстрактний клас, що представляє дорогоцінний або напівкоштовний камінь.
 * Служить основою для всіх типів каміння в системі.
 *
 * @author Студент (залікова книжка 3416)
 * @version 1.0
 */
public abstract class Gemstone {

    protected String name;           // Назва каменю
    protected double caratWeight;    // Вага в каратах
    protected double pricePerCarat;  // Ціна за карат
    protected double transparency;   // Прозорість у відсотках (0-100)

    /**
     * Конструктор для ініціалізації каменю.
     *
     * @param name назва каменю
     * @param caratWeight вага в каратах
     * @param pricePerCarat ціна за карат
     * @param transparency прозорість у відсотках
     * @throws IllegalArgumentException якщо параметри некоректні
     */
    public Gemstone(String name, double caratWeight,
                    double pricePerCarat, double transparency) {
        validateParameters(caratWeight, pricePerCarat, transparency);
        this.name = name;
        this.caratWeight = caratWeight;
        this.pricePerCarat = pricePerCarat;
        this.transparency = transparency;
    }

    /**
     * Валідує параметри каменю.
     *
     * @param caratWeight вага в каратах
     * @param pricePerCarat ціна за карат
     * @param transparency прозорість
     * @throws IllegalArgumentException якщо параметри некоректні
     */
    private void validateParameters(double caratWeight,
                                    double pricePerCarat,
                                    double transparency) {
        if (caratWeight <= 0) {
            throw new IllegalArgumentException(
                    "Вага каменю повинна бути більше нуля"
            );
        }
        if (pricePerCarat < 0) {
            throw new IllegalArgumentException(
                    "Ціна за карат не може бути негативною"
            );
        }
        if (transparency < 0 || transparency > 100) {
            throw new IllegalArgumentException(
                    "Прозорість повинна бути між 0 і 100 відсотків"
            );
        }
    }

    /**
     * Обчислює загальну вартість каменю.
     *
     * @return загальна вартість (вага × ціна за карат)
     */
    public double getTotalPrice() {
        return caratWeight * pricePerCarat;
    }

    /**
     * Повертає назву каменю.
     *
     * @return назва каменю
     */
    public String getName() {
        return name;
    }

    /**
     * Повертає вагу каменю в каратах.
     *
     * @return вага в каратах
     */
    public double getCaratWeight() {
        return caratWeight;
    }

    /**
     * Повертає ціну за карат.
     *
     * @return ціна за карат
     */
    public double getPricePerCarat() {
        return pricePerCarat;
    }

    /**
     * Повертає прозорість каменю.
     *
     * @return прозорість у відсотках
     */
    public double getTransparency() {
        return transparency;
    }

    /**
     * Абстрактний метод для отримання типу каменю.
     * Має бути реалізований в кожному підкласі.
     *
     * @return тип каменю
     */
    public abstract String getType();

    /**
     * Абстрактний метод для отримання якісного коефіцієнта.
     * Різні камені мають різні коефіцієнти.
     *
     * @return якісний коефіцієнт
     */
    public abstract double getQualityFactor();

    @Override
    public String toString() {
        return String.format(
                "%s{назва='%s', вага=%.2f кар, ціна за кар=%.2f, "
                        + "прозорість=%.1f%%, вартість=%.2f}",
                getType(), name, caratWeight, pricePerCarat,
                transparency, getTotalPrice()
        );
    }
}