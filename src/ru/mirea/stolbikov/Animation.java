package ru.mirea.stolbikov;

import javax.swing.*;
import java.awt.*;

public class Animation extends JFrame {
    private int frameIndex = 0;
    private Timer timer;
    private ImageIcon[] frames;

    public Animation() {
        setTitle("Animation");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 400);

        frames = new ImageIcon[4];
        for (int i = 0; i < 4; i++) {
            frames[i] = createFrame(i);
        }

        timer = new Timer(200, e -> {
            frameIndex = (frameIndex + 1) % 4;
            repaint();
        });
        timer.start();

        setVisible(true);
    }

    private ImageIcon createFrame(int index) {
        int size = 200;
        int centerX = 100;
        int centerY = 100;

        java.awt.image.BufferedImage image = new java.awt.image.BufferedImage(
                size, size, java.awt.image.BufferedImage.TYPE_INT_ARGB
        );
        Graphics2D g2d = image.createGraphics();

        g2d.setColor(new Color(
                (int)(Math.random() * 256),
                (int)(Math.random() * 256),
                (int)(Math.random() * 256)
        ));

        int rotation = index * 90;
        int shapeSize = 80 + index * 10;

        g2d.rotate(Math.toRadians(rotation), centerX, centerY);
        g2d.fillRect(centerX - shapeSize/2, centerY - shapeSize/2, shapeSize, shapeSize);

        g2d.dispose();
        return new ImageIcon(image);
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);
        frames[frameIndex].paintIcon(this, g, 100, 100);
    }

    public static void main(String[] args) {
        new Animation();
    }
}