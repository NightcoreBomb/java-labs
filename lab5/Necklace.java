package lab5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
/**
 * Клас, що представляє намисто — колекцію каміння.
 * Дозволяє управляти каміннями, розраховувати властивості намиста
 * та сортувати камені за різними критеріями.
 *
 * @author Студент (залікова книжка 3416)
 * @version 1.0
 */
public class Necklace {

    private List<Gemstone> gems;
    private String name;

    /**
     * Конструктор для ініціалізації намиста.
     *
     * @param name назва намиста
     */
    public Necklace(String name) {
        this.name = name;
        this.gems = new ArrayList<>();
    }

    /**
     * Додає камінь до намиста.
     *
     * @param gemstone камінь для додавання
     */
    public void addGemstone(Gemstone gemstone) {
        if (gemstone != null) {
            gems.add(gemstone);
        }
    }

    /**
     * Повертає список всіх каміней в намисті.
     *
     * @return список каміней
     */
    public List<Gemstone> getGemstones() {
        return new ArrayList<>(gems);
    }

    /**
     * Обчислює загальну вагу всіх каміней в намисті.
     * Демонструє поліморфізм — обробка різних типів каміней через спільний тип.
     *
     * @return загальна вага в каратах
     */
    public double getTotalWeight() {
        double totalWeight = 0;
        for (Gemstone gem : gems) {
            totalWeight += gem.getCaratWeight();
        }
        return totalWeight;
    }

    /**
     * Обчислює загальну вартість всіх каміней в намисті.
     * Використовує поліморфний метод getTotalPrice().
     *
     * @return загальна вартість намиста
     */
    public double getTotalValue() {
        double totalValue = 0;
        for (Gemstone gem : gems) {
            totalValue += gem.getTotalPrice();
        }
        return totalValue;
    }

    /**
     * Сортує камені в намисті за загальною вартістю (зростаючи).
     */
    public void sortByPrice() {
        Collections.sort(gems,
                Comparator.comparingDouble(Gemstone::getTotalPrice));
    }

    /**
     * Сортує камені в намисті за прозорістю (спадаючи).
     */
    public void sortByTransparency() {
        Collections.sort(gems,
                Comparator.comparingDouble(Gemstone::getTransparency)
                        .reversed());
    }

    /**
     * Сортує камені за якісним коефіцієнтом (спадаючи).
     * Демонструє використання абстрактного методу через поліморфізм.
     */
    public void sortByQuality() {
        Collections.sort(gems,
                Comparator.comparingDouble(Gemstone::getQualityFactor)
                        .reversed());
    }

    /**
     * Знаходить всі камені в заданому діапазоні прозорості.
     *
     * @param minTransparency мінімальна прозорість
     * @param maxTransparency максимальна прозорість
     * @return список каміней в діапазоні
     */
    public List<Gemstone> findByTransparencyRange(
            double minTransparency, double maxTransparency) {
        List<Gemstone> result = new ArrayList<>();

        for (Gemstone gem : gems) {
            if (gem.getTransparency() >= minTransparency &&
                    gem.getTransparency() <= maxTransparency) {
                result.add(gem);
            }
        }

        return result;
    }

    /**
     * Виводить інформацію про всі камені в намисті.
     */
    public void printAllGemstones() {
        System.out.println("\n=== Камені в намисті '" + name + "' ===");
        for (int i = 0; i < gems.size(); i++) {
            System.out.println((i + 1) + ". " + gems.get(i));
        }
    }

    @Override
    public String toString() {
        return String.format(
                "Намисто '%s': %d каміней, вага = %.2f кар, "
                        + "вартість = %.2f гривень",
                name, gems.size(), getTotalWeight(), getTotalValue()
        );
    }
}