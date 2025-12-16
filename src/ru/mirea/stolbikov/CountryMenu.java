package ru.mirea.stolbikov;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CountryMenu extends JFrame {

    JComboBox<String> box;
    JLabel info;

    public CountryMenu() {
        super("Country Menu");

        setLayout(new FlowLayout());
        setSize(300, 150);

        String[] countries = {"Россия", "Германия", "Франция", "Япония"};
        box = new JComboBox<>(countries);
        info = new JLabel("Выберите страну");

        box.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String c = (String) box.getSelectedItem();
                switch (c) {
                    case "Россия":
                        info.setText("Столица: Москва");
                        break;
                    case "Германия":
                        info.setText("Столица: Берлин");
                        break;
                    case "Франция":
                        info.setText("Столица: Париж");
                        break;
                    case "Япония":
                        info.setText("Столица: Токио");
                        break;
                }
            }
        });

        add(box);
        add(info);

        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new CountryMenu();
    }
}
