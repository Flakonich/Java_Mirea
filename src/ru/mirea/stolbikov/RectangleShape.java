package ru.mirea.stolbikov;

import java.awt.*;

class RectangleShape extends Shape {
    private int width;
    private int height;

    public RectangleShape(int x, int y) {
        super(x, y);
        this.width = 30 + (int)(Math.random() * 50);
        this.height = 20 + (int)(Math.random() * 40);
    }

    @Override
    void draw(Graphics g) {
        g.setColor(color);
        g.fillRect(x, y, width, height);
    }
}