
// ===== ФАЙЛ 2: Main.java =====

import java.util.Arrays;
import java.util.Comparator;

/**
 * Виконавчий клас для демонстрації роботи з класом Clothing
 */
public class Main {

    public static void main(String[] args) {
        // Створення масиву об'єктів типу Clothing
        Lab3_java[] clothes = {
                new Lab3_java("Сорочка", "M", "Біла", "Nike", 299.99),
                new Lab3_java("Штани", "L", "Чорна", "Adidas", 599.99),
                new Lab3_java("Куртка", "M", "Синя", "Puma", 1299.99),
                new Lab3_java("Футболка", "S", "Червона", "Nike", 199.99),
                new Lab3_java("Светр", "XL", "Сірий", "Calvin Klein", 899.99)
        };

        System.out.println("=== ОРИГІНАЛЬНИЙ МАСИВ ===");
        for (Lab3_java cloth : clothes) {
            System.out.println(cloth);
        }
        System.out.println();

        // Сортування за ціною за зростанням
        Arrays.sort(clothes, Comparator.comparingDouble(Lab3_java::getPrice));
        System.out.println("=== СОРТУВАННЯ ЗА ЦІНОЮ (ЗРОСТАННЯ) ===");
        for (Lab3_java cloth : clothes) {
            System.out.println(cloth);
        }
        System.out.println();

        // Сортування за брендом за спаданням
        Arrays.sort(clothes,
                Comparator.comparing(Lab3_java::getBrand).reversed());
        System.out.println("=== СОРТУВАННЯ ЗА БРЕНДОМ (СПАДАННЯ) ===");
        for (Lab3_java cloth : clothes) {
            System.out.println(cloth);
        }
        System.out.println();

        // Пошук об'єкта, ідентичного заданому
        Lab3_java searchClothing =
                new Lab3_java("Куртка", "M", "Синя", "Puma", 1299.99);

        System.out.println("=== ПОШУК ОБ'ЄКТА ===");
        System.out.println("Шукаємо: " + searchClothing);

        boolean found = false;
        for (Lab3_java cloth : clothes) {
            if (cloth.equals(searchClothing)) {
                System.out.println("Знайдено: " + cloth);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Об'єкт не знайдено");
        }
    }
}