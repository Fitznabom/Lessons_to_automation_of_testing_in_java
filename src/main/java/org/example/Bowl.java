package org.example;

class Bowl {
    private int foodAmount;

    public Bowl(int initialFood) {
        this.foodAmount = Math.max(initialFood, 0);
    }

    public synchronized boolean decreaseFood(int amount) {
        if (amount <= 0 || foodAmount < amount) {
            return false;
        }
        foodAmount -= amount;
        return true;
    }

    public synchronized void addFood(int amount) {
        if (amount > 0) {
            foodAmount += amount;
            System.out.println("Добавлено " + amount + " ед. еды. В миске теперь " + foodAmount + " ед.");
        }
    }

    public int getFoodAmount() {
        return foodAmount;
    }
}
