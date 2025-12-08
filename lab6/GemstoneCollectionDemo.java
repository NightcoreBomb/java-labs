package lab6;

import lab5.*;
import java.util.*;

/**
 * Демонстраційний клас для тестування власної колекції GemstoneLinkedList.
 * Показує роботу всіх конструкторів та основних методів інтерфейсу List.
 *
 * @author Студент (залікова книжка 3416)
 * @version 1.0
 */
public class GemstoneCollectionDemo {

    /**
     * Точка входу в програму.
     *
     * @param args аргументи командного рядка (не використовуються)
     */
    public static void main(String[] args) {
        System.out.println("=".repeat(70));
        System.out.println("ЛАБОРАТОРНА РОБОТА №6: Робота з колекціями");
        System.out.println("Варіант: 3416 (C₂=0 List, C₃=1 Однозв'язний список)");
        System.out.println("=".repeat(70));

        // Тестування конструкторів
        testConstructors();

        // Тестування базових операцій
        testBasicOperations();

        // Тестування операцій додавання/видалення
        testAddRemoveOperations();

        // Тестування ітераторів
        testIterators();

        // Тестування масових операцій
        testBulkOperations();

        // Практичне застосування
        practicalExample();

        System.out.println("\n" + "=".repeat(70));
        System.out.println("Тестування завершено успішно!");
        System.out.println("=".repeat(70));
    }

    /**
     * Тестує всі три конструктори колекції.
     */
    private static void testConstructors() {
        System.out.println("\n### ТЕСТУВАННЯ КОНСТРУКТОРІВ ###\n");

        // Конструктор 1: порожній
        GemstoneLinkedList list1 = new GemstoneLinkedList();
        System.out.println("1. Порожній конструктор:");
        System.out.println("   Розмір: " + list1.size());
        System.out.println("   Порожня: " + list1.isEmpty());

        // Конструктор 2: з одним об'єктом
        Gemstone diamond = new Diamond("Solitaire", 1.5, 5000, 95.0);
        GemstoneLinkedList list2 = new GemstoneLinkedList(diamond);
        System.out.println("\n2. Конструктор з одним об'єктом:");
        System.out.println("   Розмір: " + list2.size());
        System.out.println("   Перший елемент: " + list2.get(0).getName());

        // Конструктор 3: зі стандартної колекції
        List<Gemstone> standardList = Arrays.asList(
                new Ruby("Burma", 2.0, 3000, 88.0),
                new Amber("Baltic", 1.0, 800, 75.0),
                new Diamond("Brilliant", 2.5, 4800, 92.0)
        );
        GemstoneLinkedList list3 = new GemstoneLinkedList(standardList);
        System.out.println("\n3. Конструктор зі стандартної колекції:");
        System.out.println("   Розмір: " + list3.size());
        System.out.println("   Елементи: " + list3.size() + " каміней");
        for (int i = 0; i < list3.size(); i++) {
            System.out.println("   - " + list3.get(i).getName());
        }
    }

    /**
     * Тестує базові операції: size, isEmpty, contains, get.
     */
    private static void testBasicOperations() {
        System.out.println("\n### ТЕСТУВАННЯ БАЗОВИХ ОПЕРАЦІЙ ###\n");

        GemstoneLinkedList list = new GemstoneLinkedList();

        Gemstone diamond1 = new Diamond("Princess", 2.0, 5000, 95.0);
        Gemstone ruby1 = new Ruby("Pigeon Blood", 1.8, 3500, 90.0);
        Gemstone amber1 = new Amber("Dominican", 1.5, 900, 80.0);

        list.add(diamond1);
        list.add(ruby1);
        list.add(amber1);

        System.out.println("Створено список з " + list.size() + " елементів");
        System.out.println("Порожній? " + list.isEmpty());
        System.out.println("Містить Princess? " + list.contains(diamond1));
        System.out.println("Містить неіснуючий об'єкт? " +
                list.contains(new Diamond("Fake", 1.0, 100, 50)));

        System.out.println("\nЕлементи списку:");
        for (int i = 0; i < list.size(); i++) {
            System.out.println("  [" + i + "] " + list.get(i).getName());
        }

        // Тестування indexOf та lastIndexOf
        list.add(diamond1); // Додаємо дублікат
        System.out.println("\nІндекс першого входження Princess: " +
                list.indexOf(diamond1));
        System.out.println("Індекс останнього входження Princess: " +
                list.lastIndexOf(diamond1));
    }

    /**
     * Тестує операції додавання та видалення.
     */
    private static void testAddRemoveOperations() {
        System.out.println("\n### ТЕСТУВАННЯ ДОДАВАННЯ/ВИДАЛЕННЯ ###\n");

        GemstoneLinkedList list = new GemstoneLinkedList();

        // Додавання в кінець
        System.out.println("Додавання елементів:");
        list.add(new Diamond("D1", 1.0, 5000, 95));
        list.add(new Ruby("R1", 1.5, 3000, 88));
        list.add(new Amber("A1", 2.0, 800, 75));
        System.out.println("Після додавання 3 елементів: size = " + list.size());

        // Додавання за індексом
        list.add(1, new Diamond("D2", 1.2, 5200, 96));
        System.out.println("Після вставки на позицію 1: size = " + list.size());
        System.out.println("Елемент на позиції 1: " + list.get(1).getName());

        // Видалення за індексом
        Gemstone removed = list.remove(1);
        System.out.println("\nВидалено елемент: " + removed.getName());
        System.out.println("Поточний розмір: " + list.size());

        // Видалення за об'єктом
        Gemstone toRemove = list.get(0);
        boolean wasRemoved = list.remove(toRemove);
        System.out.println("Видалення за об'єктом успішне? " + wasRemoved);
        System.out.println("Поточний розмір: " + list.size());

        // Заміна елемента
        Gemstone oldValue = list.set(0, new Diamond("D3", 1.8, 5500, 97));
        System.out.println("\nЗамінено " + oldValue.getName() +
                " на " + list.get(0).getName());

        // Очищення
        list.clear();
        System.out.println("\nПісля clear(): size = " + list.size() +
                ", isEmpty = " + list.isEmpty());
    }

    /**
     * Тестує роботу ітераторів.
     */
    private static void testIterators() {
        System.out.println("\n### ТЕСТУВАННЯ ІТЕРАТОРІВ ###\n");

        GemstoneLinkedList list = new GemstoneLinkedList();
        list.add(new Diamond("D1", 1.0, 5000, 95));
        list.add(new Ruby("R1", 1.5, 3000, 88));
        list.add(new Amber("A1", 2.0, 800, 75));

        // Iterator
        System.out.println("Обхід через Iterator:");
        Iterator<Gemstone> iterator = list.iterator();
        while (iterator.hasNext()) {
            Gemstone gem = iterator.next();
            System.out.println("  - " + gem.getName() +
                    " (" + gem.getType() + ")");
        }

        // ListIterator (прямий обхід)
        System.out.println("\nОбхід через ListIterator (вперед):");
        ListIterator<Gemstone> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            System.out.println("  [" + listIterator.nextIndex() + "] " +
                    listIterator.next().getName());
        }

        // ListIterator (зворотний обхід)
        System.out.println("\nОбхід через ListIterator (назад):");
        while (listIterator.hasPrevious()) {
            System.out.println("  [" + listIterator.previousIndex() + "] " +
                    listIterator.previous().getName());
        }

        // Enhanced for loop
        System.out.println("\nОбхід через enhanced for:");
        for (Gemstone gem : list) {
            System.out.println("  - " + gem.getName());
        }
    }

    /**
     * Тестує масові операції з колекціями.
     */
    private static void testBulkOperations() {
        System.out.println("\n### ТЕСТУВАННЯ МАСОВИХ ОПЕРАЦІЙ ###\n");

        GemstoneLinkedList list1 = new GemstoneLinkedList();
        list1.add(new Diamond("D1", 1.0, 5000, 95));
        list1.add(new Ruby("R1", 1.5, 3000, 88));

        GemstoneLinkedList list2 = new GemstoneLinkedList();
        list2.add(new Amber("A1", 2.0, 800, 75));
        list2.add(new Diamond("D2", 1.2, 5200, 96));

        System.out.println("Список 1 (size=" + list1.size() + "):");
        System.out.println(list1);

        System.out.println("\nСписок 2 (size=" + list2.size() + "):");
        System.out.println(list2);

        // addAll
        list1.addAll(list2);
        System.out.println("\nПісля list1.addAll(list2):");
        System.out.println("List1 size = " + list1.size());

        // toArray
        Object[] array = list1.toArray();
        System.out.println("\nПеретворення в масив:");
        System.out.println("Розмір масиву: " + array.length);

        // subList
        List<Gemstone> sublist = list1.subList(1, 3);
        System.out.println("\nПідсписок [1, 3):");
        System.out.println("Розмір: " + sublist.size());
        for (Gemstone gem : sublist) {
            System.out.println("  - " + gem.getName());
        }

        // containsAll
        GemstoneLinkedList checkList = new GemstoneLinkedList();
        checkList.add(list1.get(0));
        checkList.add(list1.get(1));
        System.out.println("\ncontainsAll перевірка: " +
                list1.containsAll(checkList));

        // removeAll
        GemstoneLinkedList toRemove = new GemstoneLinkedList();
        toRemove.add(list1.get(0));
        int sizeBefore = list1.size();
        list1.removeAll(toRemove);
        System.out.println("\nПісля removeAll: size " + sizeBefore +
                " -> " + list1.size());
    }

    /**
     * Практичний приклад використання колекції.
     */
    private static void practicalExample() {
        System.out.println("\n### ПРАКТИЧНИЙ ПРИКЛАД ###\n");
        System.out.println("Створення колекції каміння для намиста:\n");

        GemstoneLinkedList necklaceGems = new GemstoneLinkedList();

        // Додаємо різні камені
        necklaceGems.add(new Diamond("Princess Cut", 2.5, 5000, 95.0));
        necklaceGems.add(new Ruby("Burma Ruby", 3.0, 3500, 88.5));
        necklaceGems.add(new Amber("Baltic Amber", 1.5, 800, 75.0));
        necklaceGems.add(new Diamond("Round Brilliant", 1.8, 4800, 92.0));
        necklaceGems.add(new Ruby("Thai Ruby", 2.2, 3000, 85.0));

        System.out.println("Загальна кількість каміння: " +
                necklaceGems.size());

        // Обчислення загальної ваги та вартості
        double totalWeight = 0;
        double totalValue = 0;

        for (Gemstone gem : necklaceGems) {
            totalWeight += gem.getCaratWeight();
            totalValue += gem.getTotalPrice();
        }

        System.out.println("Загальна вага: " +
                String.format("%.2f", totalWeight) + " карат");
        System.out.println("Загальна вартість: " +
                String.format("%.2f", totalValue) + " грн");

        // Виведення деталей кожного каменю
        System.out.println("\nДеталі каміння:");
        int i = 1;
        for (Gemstone gem : necklaceGems) {
            System.out.println(i + ". " + gem.getType() + " '" +
                    gem.getName() + "'");
            System.out.println("   Вага: " + gem.getCaratWeight() +
                    " кар, Вартість: " +
                    String.format("%.2f", gem.getTotalPrice()) + " грн");
            System.out.println("   Прозорість: " + gem.getTransparency() +
                    "%, Коефіцієнт якості: " + gem.getQualityFactor());
            i++;
        }

        // Пошук найдорожчого каменю
        Gemstone mostExpensive = null;
        double maxPrice = 0;

        for (Gemstone gem : necklaceGems) {
            if (gem.getTotalPrice() > maxPrice) {
                maxPrice = gem.getTotalPrice();
                mostExpensive = gem;
            }
        }

        if (mostExpensive != null) {
            System.out.println("\nНайдорожчий камінь: " +
                    mostExpensive.getType() + " '" +
                    mostExpensive.getName() + "'");
            System.out.println("Вартість: " +
                    String.format("%.2f", maxPrice) + " грн");
        }

        // Фільтрація каміння за прозорістю
        System.out.println("\nКамені з прозорістю > 85%:");
        for (Gemstone gem : necklaceGems) {
            if (gem.getTransparency() > 85) {
                System.out.println("  - " + gem.getName() +
                        " (" + gem.getTransparency() + "%)");
            }
        }
    }
}