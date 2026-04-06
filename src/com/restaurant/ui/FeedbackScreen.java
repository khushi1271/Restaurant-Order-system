package com.restaurant.ui;

import com.restaurant.dao.FeedbackDAO;
import com.restaurant.model.Feedback;
import com.restaurant.utils.UserSession;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class FeedbackScreen extends JFrame {
    private JRadioButton[] starButtons;
    private JTextArea commentArea;
    private FeedbackDAO feedbackDAO = new FeedbackDAO();

    public FeedbackScreen() {
        setTitle("Rate Your Experience ⭐ - Swadish Saffron");
        setSize(500, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Color.WHITE);

        // 1. HEADER
        JPanel header = new JPanel();
        header.setBackground(new Color(44, 62, 80));
        header.setBorder(new EmptyBorder(25, 0, 25, 0));
        JLabel title = new JLabel("We Value Your Feedback ⭐");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(Color.WHITE);
        header.add(title);
        add(header, BorderLayout.NORTH);

        // 2. MAIN CONTENT
        JPanel mainContent = new JPanel();
        mainContent.setLayout(new BoxLayout(mainContent, BoxLayout.Y_AXIS));
        mainContent.setBorder(new EmptyBorder(30, 40, 30, 40));
        mainContent.setBackground(Color.WHITE);

        // Rating Section
        JLabel rateLabel = new JLabel("How would you rate your meal?");
        rateLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        rateLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainContent.add(rateLabel);
        mainContent.add(Box.createRigidArea(new Dimension(0, 15)));

        JPanel starPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
        starPanel.setOpaque(false);
        starButtons = new JRadioButton[5];
        ButtonGroup group = new ButtonGroup();
        
        for (int i = 0; i < 5; i++) {
            starButtons[i] = new JRadioButton((i + 1) + " ⭐");
            starButtons[i].setBackground(Color.WHITE);
            starButtons[i].setFont(new Font("Segoe UI", Font.BOLD, 14));
            group.add(starButtons[i]);
            starPanel.add(starButtons[i]);
        }
        mainContent.add(starPanel);
        mainContent.add(Box.createRigidArea(new Dimension(0, 30)));

        // Comment Section
        JLabel commentLabel = new JLabel("Any specific comments? 💬");
        commentLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        commentLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainContent.add(commentLabel);
        mainContent.add(Box.createRigidArea(new Dimension(0, 10)));

        commentArea = new JTextArea(6, 20);
        commentArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        commentArea.setLineWrap(true);
        commentArea.setWrapStyleWord(true);
        commentArea.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            new EmptyBorder(10, 10, 10, 10)
        ));
        mainContent.add(new JScrollPane(commentArea));

        add(mainContent, BorderLayout.CENTER);

        // 3. FOOTER
        JPanel footer = new JPanel();
        footer.setBackground(Color.WHITE);
        footer.setBorder(new EmptyBorder(0, 0, 30, 0));
        
        JButton submitBtn = new JButton("Submit Review 📥");
        submitBtn.setPreferredSize(new Dimension(200, 50));
        submitBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        submitBtn.setBackground(new Color(44, 62, 80));
        submitBtn.setForeground(Color.WHITE);
        submitBtn.setFocusPainted(false);
        submitBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        submitBtn.addActionListener(e -> submitAction());
        
        footer.add(submitBtn);
        add(footer, BorderLayout.SOUTH);
    }

    private void submitAction() {
        int rating = 0;
        for (int i = 0; i < 5; i++) {
            if (starButtons[i].isSelected()) {
                rating = i + 1;
                break;
            }
        }

        if (rating == 0) {
            JOptionPane.showMessageDialog(this, "Please select a rating! ⭐", "Wait!", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String comment = commentArea.getText().trim();
        int userId = UserSession.getInstance().getCurrentUser().getId();

        Feedback feedback = new Feedback(0, userId, rating, comment);
        if (feedbackDAO.submitFeedback(feedback)) {
            JOptionPane.showMessageDialog(this, "Thank you for your feedback! 🙏\nIt has been saved to our database.", "Success ✅", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Error saving feedback. Please try again.", "Error ❌", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FeedbackScreen().setVisible(true));
    }
}
