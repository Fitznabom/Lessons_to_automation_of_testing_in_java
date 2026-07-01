package org.example;

class Dog extends Animal {
    private static final int MAX_RUN_DISTANCE = 500;
    private static final int MAX_SWIM_DISTANCE = 10;

    public Dog(String name) {
        super(name);
        Animal.dogsCount++;
    }

    @Override
    protected boolean canRun(int distance) {
        return distance > 0 && distance <= MAX_RUN_DISTANCE;
    }

    @Override
    protected boolean canSwim(int distance) {
        return distance > 0 && distance <= MAX_SWIM_DISTANCE;
    }
}
