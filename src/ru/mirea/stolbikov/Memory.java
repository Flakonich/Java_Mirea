package ru.mirea.stolbikov;

public class Memory {
    private int size;
    private String type;

    public Memory(int size, String type) {
        this.size = size;
        this.type = type;
    }

    @Override
    public String toString() {
        return "Память: " + size + " GB, тип: " + type;
    }
}