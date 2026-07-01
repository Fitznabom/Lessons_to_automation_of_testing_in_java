package org.example;


public class Main {
    public static void main(String[] args) {
        System.out.println("--- Тест 1: Корректный массив ---");
        String[][] correctArray = {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "10", "11", "12"},
                {"13", "14", "15", "16"}
        };
        processArray(correctArray);

        System.out.println("\n--- Тест 2: Массив неверного размера ---");
        String[][] wrongSizeArray = {{"1", "2"}, {"3", "4"}};
        processArray(wrongSizeArray);

        System.out.println("\n--- Тест 3: Массив с некорректными данными ---");
        String[][] wrongDataArray = {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "10", "abc", "12"},
                {"13", "14", "15", "16"}
        };
        processArray(wrongDataArray);

        System.out.println("\n--- Демонстрация ArrayIndexOutOfBoundsException ---");
        demonstrateAIOOBE();
    }

    private static void processArray(String[][] array) {
        try {
            int sum = ArrayProcessor.calculateSum(array);
            System.out.println("Расчет завершен успешно. Сумма = " + sum);
        } catch (MyArraySizeException e) {
            System.err.println("Ошибка: " + e.getMessage());
        } catch (MyArrayDataException e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
    }

    private static void demonstrateAIOOBE() {
        int[] numbers = {1, 2, 3};
        try {
            System.out.println("Попытка доступа к numbers[5]...");
            System.out.println(numbers[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.err.println("Поймано исключение ArrayIndexOutOfBoundsException: Индекс 5 находится за пределами массива длины 3.");
        }

    }
}