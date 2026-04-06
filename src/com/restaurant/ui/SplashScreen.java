package com.restaurant.ui;

import javax.swing.*;
import java.awt.*;

public class SplashScreen extends JFrame {
    private JProgressBar progressBar;

    public SplashScreen() {
        setTitle("Restaurant Ordering System");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setUndecorated(true);
        setLayout(new BorderLayout());

        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBackground(Color.DARK_GRAY);

        JLabel titleLabel = new JLabel("SWADISH SAFFRON");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 30));
        titleLabel.setForeground(Color.ORANGE);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel subtitleLabel = new JLabel("Hackathon Edition");
        subtitleLabel.setFont(new Font("Arial", Font.ITALIC, 16));
        subtitleLabel.setForeground(Color.WHITE);
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        centerPanel.add(Box.createVerticalGlue());
        centerPanel.add(titleLabel);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        centerPanel.add(subtitleLabel);
        centerPanel.add(Box.createVerticalGlue());

        progressBar = new JProgressBar();
        progressBar.setForeground(Color.ORANGE);
        progressBar.setStringPainted(true);

        add(centerPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(Color.DARK_GRAY);
        
        JButton skipBtn = new JButton("Skip to Login →");
        skipBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        skipBtn.setForeground(Color.ORANGE);
        skipBtn.setBackground(Color.DARK_GRAY);
        skipBtn.setBorderPainted(false);
        skipBtn.setFocusPainted(false);
        skipBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        skipBtn.addActionListener(e -> {
            dispose();
            new LoginScreen().setVisible(true);
        });
        
        bottomPanel.add(progressBar, BorderLayout.CENTER);
        bottomPanel.add(skipBtn, BorderLayout.EAST);
        
        add(bottomPanel, BorderLayout.SOUTH);

        simulateLoading();
    }

    private void simulateLoading() {
        Timer timer = new Timer(30, e -> {
            int current = progressBar.getValue();
            if (current < 100) {
                progressBar.setValue(current + 2);
            } else {
                ((Timer) e.getSource()).stop();
                dispose();
                new LoginScreen().setVisible(true);
            }
        });
        timer.start();
    }
}
