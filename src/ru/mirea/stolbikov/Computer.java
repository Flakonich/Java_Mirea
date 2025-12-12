package ru.mirea.stolbikov;

public class Computer {
    private String brand;
    private Processor processor;
    private Memory memory;
    private Monitor monitor;

    public Computer(String brand, Processor processor, Memory memory, Monitor monitor) {
        this.brand = brand;
        this.processor = processor;
        this.memory = memory;
        this.monitor = monitor;
    }

    @Override
    public String toString() {
        return "Компьютер: " + brand + "\n" + processor + "\n" + memory + "\n" + monitor;
    }
}