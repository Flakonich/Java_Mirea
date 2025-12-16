package ru.mirea.stolbikov;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculatorFull extends JFrame {

    JTextField display = new JTextField();
    String op = "";
    double num1;

    public CalculatorFull() {
        super("Calculator");

        setSize(300, 400);
        setLayout(new BorderLayout());

        display.setEditable(false);
        add(display, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(4, 4));

        String[] buttons = {
                "7","8","9","/",
                "4","5","6","*",
                "1","2","3","-",
                "0","=","C","+"
        };

        for (String s : buttons) {
            JButton b = new JButton(s);
            panel.add(b);

            b.addActionListener(e -> buttonPressed(s));
        }

        add(panel, BorderLayout.CENTER);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    private void buttonPressed(String s) {
        if ("0123456789".contains(s)) {
            display.setText(display.getText() + s);
        } else if ("+-*/".contains(s)) {
            num1 = Double.parseDouble(display.getText());
            op = s;
            display.setText("");
        } else if ("=".equals(s)) {
            double num2 = Double.parseDouble(display.getText());
            double res = 0;

            switch (op) {
                case "+": res = num1 + num2; break;
                case "-": res = num1 - num2; break;
                case "*": res = num1 * num2; break;
                case "/": res = num1 / num2; break;
            }
            display.setText("" + res);
        } else if ("C".equals(s)) {
            display.setText("");
        }
    }

    public static void main(String[] args) {
        new CalculatorFull();
    }
}
