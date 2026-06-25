package org.example;

public class TaskSolution {
    public static void main(String[] args) {
        // Задание 1
        printThreeWords();

        // Задание 2
        checkSumSign();

        // Задание 3
        printColor();

        // Задание 4
        compareNumbers();

        // Задание 5
        System.out.println("Сумма в пределах от 10 до 20: " + isSumInRange(5, 7));

        // Задание 6
        printPositiveOrNegative(-15);

        // Задание 7
        System.out.println("Число отрицательное: " + isNegative(-5));

        // Задание 8
        printStringMultipleTimes("Привет, Java!", 3);

        // Задание 9
        System.out.println("Год 2024 високосный: " + isLeapYear(2024));
        System.out.println("Год 1900 високосный: " + isLeapYear(1900));
        System.out.println("Год 2000 високосный: " + isLeapYear(2000));

        // Задание 10
        int[] binaryArray = {1, 1, 0, 0, 1, 0, 1, 1, 0, 0};
        System.out.print("Массив до замены: ");
        printArray(binaryArray);
        invertArray(binaryArray);
        System.out.print("Массив после замены: ");
        printArray(binaryArray);

        // Задание 11
        int[] hundredArray = new int[100];
        fillWithSequence(hundredArray);
        System.out.print("Массив от 1 до 100: ");
        printArray(hundredArray);

        // Задание 12
        int[] multiplyArray = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};
        System.out.print("Массив до умножения: ");
        printArray(multiplyArray);
        multiplyLessThanSix(multiplyArray);
        System.out.print("Массив после умножения: ");
        printArray(multiplyArray);

        // Задание 13
        int[][] diagonalMatrix = new int[5][5];
        fillDiagonal(diagonalMatrix);
        System.out.println("Матрица с диагональю:");
        printMatrix(diagonalMatrix);

        // Задание 14
        int[] customArray = createArray(7, 42);
        System.out.print("Созданный массив: ");
        printArray(customArray);
    }
    // Задание 1
    public static void printThreeWords() {
        System.out.println("Orange");
        System.out.println("Banana");
        System.out.println("Apple");
    }

    // Задание 2
    public static void checkSumSign() {
        int a = 10;
        int b = -25;
        int sum = a + b;
        if (sum >= 0) {
            System.out.println("Сумма положительная");
        } else {
            System.out.println("Сумма отрицательная");
        }
    }

    // Задание 3
    public static void printColor() {
        int value = 150;
        if (value <= 0) {
            System.out.println("Красный");
        } else if (value <= 100) {
            System.out.println("Желтый");
        } else {
            System.out.println("Зеленый");
        }
    }

    // Задание 4
    public static void compareNumbers() {
        int a = 8;
        int b = 3;
        if (a >= b) {
            System.out.println("a >= b");
        } else {
            System.out.println("a < b");
        }
    }

    // Задание 5
    public static boolean isSumInRange(int a, int b) {
        int sum = a + b;
        return sum >= 10 && sum <= 20;
    }

    // Задание 6
    public static void printPositiveOrNegative(int number) {
        if (number >= 0) {
            System.out.println("Число положительное");
        } else {
            System.out.println("Число отрицательное");
        }
    }

    // Задание 7
    public static boolean isNegative(int number) {
        return number < 0;
    }

    // Задание 8
    public static void printStringMultipleTimes(String text, int count) {
        for (int i = 0; i < count; i++) {
            System.out.println(text);
        }
    }

    // Задание 9
    public static boolean isLeapYear(int year) {
        if (year % 400 == 0) {
            return true;
        } else if (year % 100 == 0) {
            return false;
        } else return year % 4 == 0;
    }

    // Задание 10
    public static void invertArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            arr[i] = (arr[i] == 0) ? 1 : 0;
        }
    }

    // Вспомогательный метод для вывода массива
    public static void printArray(int[] arr) {
        for (int value : arr) {
            System.out.print(value + " ");
        }
        System.out.println();
    }

    // Задание 11
    public static void fillWithSequence(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            arr[i] = i + 1;
        }
    }

    // Задание 12
    public static void multiplyLessThanSix(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 6) {
                arr[i] *= 2;
            }
        }
    }

    // Задание 13
    public static void fillDiagonal(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            matrix[i][i] = 1; // Главная диагональ
        }
    }

    // Вспомогательный метод для вывода матрицы
    public static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int value : row) {
                System.out.print(value + " ");
            }
            System.out.println();
        }
    }

    // Задание 14
    public static int[] createArray(int len, int initialValue) {
        int[] arr = new int[len];
        for (int i = 0; i < len; i++) {
            arr[i] = initialValue;
        }
        return arr;
    }
}
