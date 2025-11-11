
// Лабораторна робота №1 — Масиви (номер залікової книжки 3416)
// Тип елементів: double (C7 = 0)
// Перша дія: транпсонуання C = B^T (C5 = 1)
// Друга дія (C11 = 6): сума (для кожного стовпця C) =
//   якщо номер стовпця парний -> беремо максимум стовпця,
//   якщо номер стовпця непарний -> беремо мінімум стовпця,
//   підсумовуємо всі ці вибрані значення.


public class Lab1_java {

    public static void main(String[] args) {

        try {
            // --- Крок 1. Створюємо кілька матриць для демонстрації різних випадків ---
            double[][][] testMatrices = {
                    {   // звичайна прямокутна матриця
                            {1.2, -3.4, 5.5, 0.0},
                            {2.1, 4.4, -1.3, 7.7},
                            {-0.5, 8.8, 3.3, -2.2}
                    },
                    {   // квадратна матриця
                            {2.0, 1.0},
                            {3.0, 4.0}
                    },
                    {   // матриця з від’ємними значеннями
                            {-5.0, -1.0, -3.0},
                            {-2.0, -4.0, -6.0}
                    },
                    {   // "непрямокутна" (щоб викликати виняток)
                            {1.0, 2.0, 3.0},
                            {4.0, 5.0}
                    },
                    {   // "порожня" матриця (щоб перевірити IllegalArgumentException)
                            {}
                    }
            };

            // --- Крок 2. Обробляємо кожну матрицю ---
            for (int k = 0; k < testMatrices.length; k++) {
                System.out.println("\n===== Випадок #" + (k + 1) + " =====");

                try {
                    double[][] B = testMatrices[k];

                    // Перевірка чи не порожня
                    if (B == null || B.length == 0 || B[0].length == 0)
                        throw new IllegalArgumentException("Матриця B порожня або некоректна.");

                    System.out.println("Матриця B:");
                    printMatrix(B);

                    // --- Крок 3. Транспонування ---
                    double[][] C = transpose(B);
                    System.out.println("Матриця C = B^T:");
                    printMatrix(C);

                    // --- Крок 4. Обчислення суми min і max ---
                    double result = sumMaxEvenMinOddColumns(C);
                    System.out.println("Результат (C11 = 6): " + result);

                } catch (IllegalArgumentException e) {
                    System.out.println("Помилка даних: " + e.getMessage());
                } catch (ArrayIndexOutOfBoundsException e) {
                    System.out.println("Помилка доступу до елементів масиву: " + e.getMessage());
                } catch (NullPointerException e) {
                    System.out.println("Помилка: матриця не ініціалізована.");
                } catch (Exception e) {
                    System.out.println("Невідома помилка: " + e.getMessage());
                } finally {
                    System.out.println("Обробка випадку #" + (k + 1) + " завершена.\n");
                }
            }

        } catch (Exception e) {
            System.out.println("Критична помилка: " + e.getMessage());
        } finally {
            System.out.println("\nПрограма завершила роботу.");
        }
    }

    // --- Транспонування матриці ---
    private static double[][] transpose(double[][] m) {
        if (m == null || m.length == 0 || m[0].length == 0)
            throw new IllegalArgumentException("Матриця порожня або не ініціалізована.");

        int rows = m.length;
        int cols = m[0].length;

        // перевірка прямокутності
        for (int i = 1; i < rows; i++)
            if (m[i].length != cols)
                throw new IllegalArgumentException("Матриця не прямокутна.");

        double[][] t = new double[cols][rows];
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                t[j][i] = m[i][j];

        return t;
    }

    // --- Обчислення суми min у непарних стовпцях і max у парних ---
    private static double sumMaxEvenMinOddColumns(double[][] C) {
        if (C == null || C.length == 0)
            throw new IllegalArgumentException("Матриця C порожня або не ініціалізована.");

        int rows = C.length;
        int cols = C[0].length;
        for (int i = 1; i < rows; i++)
            if (C[i].length != cols)
                throw new IllegalArgumentException("Матриця C не прямокутна.");

        double sum = 0.0;
        for (int j = 0; j < cols; j++) {
            double min = Double.POSITIVE_INFINITY;
            double max = Double.NEGATIVE_INFINITY;

            for (int i = 0; i < rows; i++) {
                double val = C[i][j];
                if (val < min) min = val;
                if (val > max) max = val;
            }

            if ((j + 1) % 2 == 0) {
                System.out.println("Стовпець " + (j + 1) + " (парний): max = " + max);
                sum += max;
            } else {
                System.out.println("Стовпець " + (j + 1) + " (непарний): min = " + min);
                sum += min;
            }
        }
        return sum;
    }

    // --- Виведення матриці ---
    private static void printMatrix(double[][] m) {
        if (m == null) {
            System.out.println("[null]");
            return;
        }
        for (int i = 0; i < m.length; i++) {
            if (m[i] == null) {
                System.out.println("[null]");
                continue;
            }
            for (int j = 0; j < m[i].length; j++)
                System.out.printf("%8.3f ", m[i][j]);
            System.out.println();
        }
    }
}