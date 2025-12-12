package ru.mirea.stolbikov;

import javax.swing.*;
import java.awt.*;

public class ImageViewer extends JFrame {
    public ImageViewer(String imagePath) {
        setTitle("Image Viewer");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);

        ImageIcon icon = new ImageIcon(imagePath);
        JLabel label = new JLabel(icon);

        add(label);
        setVisible(true);
    }

    public static void main(String[] args) {
        if (args.length > 0) {
            new ImageViewer(args[0]);
        } else {
            System.out.println("Укажите путь к картинке в аргументах командной строки");
        }
    }
}