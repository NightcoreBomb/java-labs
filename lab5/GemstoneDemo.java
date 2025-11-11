package lab5;

import java.util.List;

/**
 * Виконавчий клас, що демонструє роботу з ієрархією каміння
 * та намистом, показуючи поліморфізм та наслідування.
 *
 * @author Студент (залікова книжка 3416)
 * @version 1.0
 */
public class GemstoneDemo {

    /**
     * Точка входу в програму.
     *
     * @param args аргументи командного рядка (не використовуються)
     */
    public static void main(String[] args) {
        try {
            // Створення намиста
            Necklace necklace = new Necklace("Королівське намисто");

            // Додавання різних типів каміней (демонстрація поліморфізму)
            // Поліморфний метод addGemstone приймає всіх нащадків Gemstone
            necklace.addGemstone(
                    new Diamond("Princess", 2.5, 5000, 95.0)
            );
            necklace.addGemstone(
                    new Ruby("Burma Red", 3.0, 3500, 88.5)
            );
            necklace.addGemstone(
                    new Amber("Baltic", 1.5, 800, 75.0)
            );
            necklace.addGemstone(
                    new Diamond("Brilliant", 1.8, 4800, 92.0)
            );
            necklace.addGemstone(
                    new Ruby("Pigeon's Blood", 2.2, 4000, 90.0)
            );
            necklace.addGemstone(
                    new Amber("Dominican", 2.0, 900, 82.0)
            );

            // Виведення вихідного намиста
            System.out.println("=== ВИХІДНЕ НАМИСТО ===");
            System.out.println(necklace);
            necklace.printAllGemstones();

            // Сортування за ціною
            System.out.println("\n=== СОРТУВАННЯ ЗА ЦІНОЮ (ЗРОСТАННЯ) ===");
            necklace.sortByPrice();
            necklace.printAllGemstones();

            // Сортування за прозорістю
            System.out.println("\n=== СОРТУВАННЯ ЗА ПРОЗОРІСТЮ (СПАДАННЯ) ===");
            necklace.sortByTransparency();
            necklace.printAllGemstones();

            // Сортування за якістю
            System.out.println("\n=== СОРТУВАННЯ ЗА ЯКІСТЮ (СПАДАННЯ) ===");
            necklace.sortByQuality();
            necklace.printAllGemstones();

            // Пошук каміней за прозорістю
            System.out.println(
                    "\n=== ПОШУК КАМІНЕЙ З ПРОЗОРІСТЮ 85-95% ==="
            );
            List<Gemstone> transparentGems =
                    necklace.findByTransparencyRange(85, 95);
            System.out.println("Знайдено " + transparentGems.size() + " каміней:");
            for (Gemstone gem : transparentGems) {
                System.out.println("  " + gem);
            }

            // Демонстрація обробки помилок
            System.out.println("\n=== ДЕМОНСТРАЦІЯ ОБРОБКИ ПОМИЛОК ===");
            try {
                new Diamond("Invalid", -1, 5000, 95);
            } catch (IllegalArgumentException e) {
                System.out.println("Помилка: " + e.getMessage());
            }

            try {
                new Ruby("Invalid", 2, 100, 150);
            } catch (IllegalArgumentException e) {
                System.out.println("Помилка: " + e.getMessage());
            }

        } catch (Exception e) {
            System.err.println("Невідома помилка: " + e.getMessage());
            e.printStackTrace();
        }
    }
}