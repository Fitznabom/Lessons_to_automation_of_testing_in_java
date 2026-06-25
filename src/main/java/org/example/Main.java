package org.example;


public class Main {
    public static void main(String[] args) {

        // Объявление массива из 5 товаров
        Товар[] productsArray = new Товар[5];

        // Заполнение массива
        productsArray[0] = new Товар("Samsung S25 Ultra", "01.02.2025",
                "Samsung Corp.", "Корея", 55990.0, true);

        productsArray[1] = new Товар("iPhone 17 Pro", "15.03.2025",
                "Apple Inc.", "США", 89990.0, false);

        productsArray[2] = new Товар("Xiaomi 14T", "10.01.2025",
                "Xiaomi Corporation", "Китай", 34990.0, true);

        productsArray[3] = new Товар("Sony WH-1000XM6", "05.12.2024",
                "Sony Electronics", "Япония", 27990.0, false);

        productsArray[4] = new Товар("Dyson Airwrap", "20.11.2024",
                "Dyson Ltd.", "Великобритания", 42000.0, true);

        // Вывод информации о всех товарах
        for (Товар товар : productsArray) {
            товар.вывестиИнформацию();
        }
    }
    }
