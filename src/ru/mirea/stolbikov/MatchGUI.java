package ru.mirea.stolbikov;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MatchGUI extends JFrame {
    private int milanScore = 0;
    private int madridScore = 0;
    private JLabel resultLabel;
    private JLabel lastScorerLabel;
    private JLabel winnerLabel;

    public MatchGUI() {
        setTitle("Футбольный матч: Милан vs Мадрид");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLayout(new GridLayout(5, 1, 10, 10));

        JButton milanButton = new JButton("AC Milan");
        JButton madridButton = new JButton("Real Madrid");

        resultLabel = new JLabel("Result: 0 X 0", SwingConstants.CENTER);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 24));

        lastScorerLabel = new JLabel("Last Scorer: N/A", SwingConstants.CENTER);
        lastScorerLabel.setFont(new Font("Arial", Font.PLAIN, 18));

        winnerLabel = new JLabel("Winner: DRAW", SwingConstants.CENTER);
        winnerLabel.setFont(new Font("Arial", Font.PLAIN, 18));

        milanButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                milanScore++;
                updateScore("AC Milan");
            }
        });

        madridButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                madridScore++;
                updateScore("Real Madrid");
            }
        });

        add(milanButton);
        add(madridButton);
        add(resultLabel);
        add(lastScorerLabel);
        add(winnerLabel);

        setVisible(true);
    }

    private void updateScore(String lastScorer) {
        resultLabel.setText("Result: " + milanScore + " X " + madridScore);
        lastScorerLabel.setText("Last Scorer: " + lastScorer);

        if (milanScore > madridScore) {
            winnerLabel.setText("Winner: AC Milan");
        } else if (madridScore > milanScore) {
            winnerLabel.setText("Winner: Real Madrid");
        } else {
            winnerLabel.setText("Winner: DRAW");
        }
    }

    public static void main(String[] args) {
        new MatchGUI();
    }
}