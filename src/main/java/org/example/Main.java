package org.example;


public class Main {
    public static void main(String[] args) {
// Задание 1
        System.out.println("=== Тестирование действий животных ===");
        Animal dogBobik = new Dog("Бобик");
        Animal catBarsik = new Cat("Барсик");

        dogBobik.run(150);
        dogBobik.swim(8);
        dogBobik.swim(15);

        catBarsik.run(199);
        catBarsik.run(201);
        catBarsik.swim(1);

        System.out.println("\nВсего создано животных: " + Animal.getTotalAnimals());
        System.out.println("Из них собак: " + Animal.getDogsCount());
        System.out.println("Из них котов: " + Animal.getCatsCount());


        System.out.println("\n=== Кормление котов ===");
        Bowl commonBowl = new Bowl(40);

        Cat[] catsArray = {
                new Cat("Пушок"),
                new Cat("Рыжик"),
                new Cat("Матроскин")
        };

        for (int i = 0; i < catsArray.length; i++) {
            catsArray[i].eat(commonBowl, i + 1);
        }

        System.out.println("\nСостояние котов после первой попытки:");
        for (Cat cat : catsArray) {
            System.out.println(cat.name + " сыт? " + cat.isFull());
        }

        System.out.println("\nДобавляем еду в миску...");
        commonBowl.addFood(10);

        catsArray[2].eat(commonBowl, 5);

        System.out.println("\nИтоговое состояние котов:");
        for (Cat cat : catsArray) {
            System.out.println(cat.name + " сыт? " + cat.isFull());
        }
//Задание 2
//        System.out.println("Расчет характеристик геометрических фигур:");
//
//        Shape circle = new Circle(5.0, "Желтый", "Черный");
//        Shape rectangle = new Rectangle(4.0, 6.0, "Зеленый", "Синий");
//        Shape triangle = new Triangle(3.0, 4.0, 5.0, "Красный", "Белый");
//
//        System.out.print("Круг: ");
//        circle.printInfo();
//
//        System.out.print("Прямоугольник: ");
//        rectangle.printInfo();
//
//        System.out.print("Треугольник: ");
//        triangle.printInfo();

    }
}