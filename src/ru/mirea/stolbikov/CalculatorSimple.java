package ru.mirea.stolbikov;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class CalculatorSimple extends JFrame {

    JTextField t1 = new JTextField(10);
    JTextField t2 = new JTextField(10);

    JButton add = new JButton("+");
    JButton sub = new JButton("-");
    JButton mul = new JButton("*");
    JButton div = new JButton("/");

    public CalculatorSimple() {
        super("Calculator");

        setLayout(new FlowLayout());
        setSize(300, 200);

        add(new JLabel("Number 1"));
        add(t1);
        add(new JLabel("Number 2"));
        add(t2);

        add(add);
        add(sub);
        add(mul);
        add(div);

        add.addActionListener(e -> calculate('+'));
        sub.addActionListener(e -> calculate('-'));
        mul.addActionListener(e -> calculate('*'));
        div.addActionListener(e -> calculate('/'));

        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    private void calculate(char op) {
        try {
            double a = Double.parseDouble(t1.getText());
            double b = Double.parseDouble(t2.getText());
            double res = 0;

            switch (op) {
                case '+': res = a + b; break;
                case '-': res = a - b; break;
                case '*': res = a * b; break;
                case '/': res = a / b; break;
            }

            JOptionPane.showMessageDialog(this, "Result = " + res);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error!", "Alert", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        new CalculatorSimple();
    }
}
