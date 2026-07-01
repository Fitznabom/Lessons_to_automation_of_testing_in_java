package org.example;

class Cat extends Animal {
    private static final int MAX_RUN_DISTANCE = 200;
    private boolean isFull = false; // Поле сытости

    public Cat(String name) {
        super(name);
        Animal.catsCount++;
    }

    @Override
    protected boolean canRun(int distance) {
        return distance > 0 && distance <= MAX_RUN_DISTANCE;
    }

    @Override
    protected boolean canSwim(int distance) {
        return false;
    }

    public void eat(Bowl bowl, int appetite) {
        if (!isFull) {
            if (bowl.decreaseFood(appetite)) {
                isFull = true;
                System.out.println(name + " поел из миски и теперь сыт.");
            } else {
                System.out.println("В миске недостаточно еды для " + name + ". Он остался голодным.");
            }
        } else {
            System.out.println(name + " уже сыт и не хочет есть.");
        }
    }

    public boolean isFull() {
        return isFull;
    }
}
