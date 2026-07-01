package org.example;

abstract class Animal {
    protected String name;

    protected static int totalAnimals = 0;
    protected static int catsCount = 0;
    protected static int dogsCount = 0;

    public Animal(String name) {
        this.name = name;
        totalAnimals++;
    }

    public void run(int distance) {
        if (canRun(distance)) {
            System.out.println(name + " пробежал " + distance + " м.");
        } else {
            System.out.println(name + " не может пробежать " + distance + " м.");
        }
    }

    public void swim(int distance) {
        if (canSwim(distance)) {
            System.out.println(name + " проплыл " + distance + " м.");
        } else {
            System.out.println(name + " не умеет плавать или не может проплыть такое расстояние.");
        }
    }

    protected abstract boolean canRun(int distance);
    protected abstract boolean canSwim(int distance);

    public static int getTotalAnimals() { return totalAnimals; }
    public static int getCatsCount() { return catsCount; }
    public static int getDogsCount() { return dogsCount; }
}
