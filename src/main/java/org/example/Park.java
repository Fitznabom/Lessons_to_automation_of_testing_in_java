package org.example;

public class Park {
    // Внутренний класс Attraction (вложенный)
    public class Attraction {
        private String название;
        private String времяРаботы;
        private double стоимость;

        // Конструктор
        public Attraction(String название, String времяРаботы, double стоимость) {
            this.название = название;
            this.времяРаботы = времяРаботы;
            this.стоимость = стоимость;
        }

        // Метод для вывода информации
        public void вывестиИнформацию() {
            System.out.println("Аттракцион: " + название);
            System.out.println("Время работы: " + времяРаботы);
            System.out.println("Стоимость: " + стоимость + " руб.");
            System.out.println("-".repeat(30));
        }

    }

    // Пример использования в main
    public static void main(String[] args) {
        Park детскийПарк = new Park();

        // Создаём объекты аттракционов через внешний класс
        Park.Attraction колесоОборота = детскийПарк.new Attraction(
                "Колесо обозрения", "10:00–20:00", 500.0);

        Park.Attraction американскиеГорки = детскийПарк.new Attraction(
                "Американские горки", "11:00–22:00", 800.0);

        // Вывод информации
        колесоОборота.вывестиИнформацию();
        американскиеГорки.вывестиИнформацию();
    }
}

