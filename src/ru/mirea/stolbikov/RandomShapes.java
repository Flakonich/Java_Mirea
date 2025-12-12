package ru.mirea.stolbikov;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class RandomShapes extends JFrame {
    private ArrayList<Shape> shapes;

    public RandomShapes() {
        setTitle("20 Random Shapes");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);

        shapes = new ArrayList<>();
        for (int i = 0; i < 20; i++) {
            int x = 50 + (int)(Math.random() * 700);
            int y = 50 + (int)(Math.random() * 500);

            if (Math.random() > 0.5) {
                shapes.add(new Circle(x, y));
            } else {
                shapes.add(new RectangleShape(x, y));
            }
        }

        setVisible(true);
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);
        for (Shape shape : shapes) {
            shape.draw(g);
        }
    }

    public static void main(String[] args) {
        new RandomShapes();
    }
}