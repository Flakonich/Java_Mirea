package ru.mirea.stolbikov;

import java.awt.*;

class Circle extends Shape {
    private int radius;

    public Circle(int x, int y) {
        super(x, y);
        this.radius = 20 + (int)(Math.random() * 30);
    }

    @Override
    void draw(Graphics g) {
        g.setColor(color);
        g.fillOval(x, y, radius, radius);
    }
}