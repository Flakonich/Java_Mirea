package ru.mirea.stolbikov;

class Car implements Nameable {
    private String name;

    public Car(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return "Машина: " + name;
    }
}