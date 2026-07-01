package org.example;

interface Shape {
    double calculatePerimeter();
    double calculateArea();

    String getFillColor();
    String getBorderColor();

    default void printInfo() {
        System.out.printf(
                "[Периметр: %.2f, Площадь: %.2f, Цвет фона: %s, Цвет границ: %s]%n",
                calculatePerimeter(),
                calculateArea(),
                getFillColor(),
                getBorderColor()
        );
    }
}
