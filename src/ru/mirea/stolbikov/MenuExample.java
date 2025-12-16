package ru.mirea.stolbikov;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MenuExample extends JFrame {

    JTextArea area = new JTextArea(10, 25);

    public MenuExample() {
        super("Menu Example");

        setSize(400, 300);
        setLayout(new BorderLayout());

        JMenuBar bar = new JMenuBar();

        JMenu file = new JMenu("Файл");
        JMenuItem save = new JMenuItem("Сохранить");
        JMenuItem exit = new JMenuItem("Выйти");

        JMenu edit = new JMenu("Правка");
        JMenuItem copy = new JMenuItem("Копировать");
        JMenuItem cut = new JMenuItem("Вырезать");
        JMenuItem paste = new JMenuItem("Вставить");

        JMenu help = new JMenu("Справка");

        file.add(save);
        file.add(exit);

        edit.add(copy);
        edit.add(cut);
        edit.add(paste);

        bar.add(file);
        bar.add(edit);
        bar.add(help);

        exit.addActionListener(e -> System.exit(0));
        copy.addActionListener(e -> area.copy());
        cut.addActionListener(e -> area.cut());
        paste.addActionListener(e -> area.paste());

        JPanel panel = new JPanel();
        panel.add(new JButton("OK"));
        panel.add(new JButton("Clear"));

        add(bar, BorderLayout.NORTH);
        add(new JScrollPane(area), BorderLayout.CENTER);
        add(panel, BorderLayout.SOUTH);

        setJMenuBar(bar);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new MenuExample();
    }
}
