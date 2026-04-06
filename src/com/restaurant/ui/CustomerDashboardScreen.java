package com.restaurant.ui;

import com.restaurant.utils.UserSession;
import com.restaurant.model.User;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class CustomerDashboardScreen extends JFrame {
    private boolean isDarkMode = false;
    private JPanel mainPanel, topPanel, categoryPanel, navPanel;
    private JLabel welcomeLabel;
    private JButton darkToggle;

    public CustomerDashboardScreen() {
        User user = UserSession.getInstance().getCurrentUser();
        String username = (user != null) ? user.getUsername() : "Guest";

        setTitle("Swadish Saffron - Premium Home 🥘");
        setSize(1000, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        mainPanel = new JPanel(new BorderLayout());
        
        // 1. TOP BAR
        topPanel = new JPanel(new BorderLayout());
        topPanel.setBorder(new EmptyBorder(25, 40, 25, 40));
        
        welcomeLabel = new JLabel("Welcome Home, " + username + "! ✨");
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        topPanel.add(welcomeLabel, BorderLayout.WEST);

        JPanel topActions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        topActions.setOpaque(false);

        darkToggle = new JButton("🌙 Dark Mode");
        darkToggle.setFocusPainted(false);
        darkToggle.setOpaque(true);
        darkToggle.setBackground(new Color(44, 62, 80));
        darkToggle.setForeground(Color.WHITE);
        darkToggle.setBorderPainted(false);
        darkToggle.addActionListener(e -> toggleDarkMode());
        
        JButton logoutBtn = new JButton("← Log Out");
        logoutBtn.setFocusPainted(false);
        logoutBtn.setOpaque(true);
        logoutBtn.setBackground(new Color(192, 57, 43));
        logoutBtn.setForeground(Color.WHITE);
        logoutBtn.setBorderPainted(false);
        logoutBtn.addActionListener(e -> {
            dispose();
            new LoginScreen().setVisible(true);
        });
        
        topActions.add(darkToggle);
        topActions.add(logoutBtn);
        topPanel.add(topActions, BorderLayout.EAST);
        
        mainPanel.add(topPanel, BorderLayout.NORTH);

        // 2. MIDDLE AREA (CATEGORIES WITH IMAGES)
        JPanel contentArea = new JPanel(new BorderLayout());
        contentArea.setBorder(new EmptyBorder(10, 40, 10, 40));
        contentArea.setOpaque(false);

        JLabel catHeader = new JLabel("Choose Your Choice 🍽️");
        catHeader.setFont(new Font("Segoe UI", Font.BOLD, 22));
        catHeader.setBorder(new EmptyBorder(0, 0, 20, 0));
        contentArea.add(catHeader, BorderLayout.NORTH);

        categoryPanel = new JPanel(new GridLayout(1, 4, 20, 0));
        categoryPanel.setOpaque(false);
        
        // Using real generated images now
        categoryPanel.add(createCategoryCard("Veg Delight", "veg_delight.png", new Color(46, 204, 113)));
        categoryPanel.add(createCategoryCard("Meat Lovers", "meat_lovers.png", new Color(231, 76, 60)));
        categoryPanel.add(createCategoryCard("Cool Drinks", "cool_drinks.png", new Color(52, 152, 219)));
        categoryPanel.add(createCategoryCard("Sweet Dish", "sweet_ending.png", new Color(155, 89, 182)));
        
        contentArea.add(categoryPanel, BorderLayout.CENTER);
        mainPanel.add(contentArea, BorderLayout.CENTER);

        // 3. BOTTOM NAVIGATION (WITH EMOJIS)
        navPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 25));
        navPanel.add(createNavButton("Profile", e -> new UserProfileScreen().setVisible(true)));
        navPanel.add(createNavButton("My Cart", e -> new CartScreen().setVisible(true)));
        navPanel.add(createNavButton("My Orders", e -> new OrderHistoryScreen().setVisible(true)));
        navPanel.add(createNavButton("Booking", e -> new TableBookingScreen().setVisible(true)));
        navPanel.add(createNavButton("Feedback", e -> new FeedbackScreen().setVisible(true)));
        
        mainPanel.add(navPanel, BorderLayout.SOUTH);

        add(mainPanel);
        applyTheme();
    }

    private JPanel createCategoryCard(String title, String imageName, Color accent) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(new LineBorder(new Color(230, 230, 230), 2, true));
        card.setPreferredSize(new Dimension(220, 280));

        // Image Loading and Scaling
        JLabel imgLabel = new JLabel();
        try {
            ImageIcon icon = new ImageIcon("images/" + imageName);
            Image img = icon.getImage().getScaledInstance(200, 160, Image.SCALE_SMOOTH);
            imgLabel.setIcon(new ImageIcon(img));
        } catch (Exception e) {
            imgLabel.setText("🖼️ Image Missing");
        }
        imgLabel.setHorizontalAlignment(SwingConstants.CENTER);
        imgLabel.setBorder(new EmptyBorder(10, 10, 0, 10));
        
        JLabel titleLbl = new JLabel(title, SwingConstants.CENTER);
        titleLbl.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLbl.setForeground(accent);
        titleLbl.setBorder(new EmptyBorder(10, 0, 15, 0));

        card.add(imgLabel, BorderLayout.CENTER);
        card.add(titleLbl, BorderLayout.SOUTH);

        card.setCursor(new Cursor(Cursor.HAND_CURSOR));
        card.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                new MenuScreen(title).setVisible(true);
            }
        });

        return card;
    }

    private JButton createNavButton(String text, java.awt.event.ActionListener action) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btn.setPreferredSize(new Dimension(160, 50));
        btn.setBackground(new Color(255, 255, 255));
        btn.setFocusPainted(false);
        btn.addActionListener(action);
        return btn;
    }

    private void toggleDarkMode() {
        isDarkMode = !isDarkMode;
        applyTheme();
    }

    private void applyTheme() {
        Color bg = isDarkMode ? new Color(24, 24, 24) : new Color(248, 249, 250);
        Color fg = isDarkMode ? Color.WHITE : new Color(33, 37, 41);
        Color cardBg = isDarkMode ? new Color(40, 40, 40) : Color.WHITE;

        mainPanel.setBackground(bg);
        topPanel.setBackground(isDarkMode ? new Color(15, 15, 15) : new Color(233, 236, 239));
        navPanel.setBackground(isDarkMode ? new Color(15, 15, 15) : new Color(233, 236, 239));
        
        welcomeLabel.setForeground(fg);
        darkToggle.setText(isDarkMode ? "☀️ Light Mode" : "🌙 Dark Mode");

        for (Component c : categoryPanel.getComponents()) {
            if (c instanceof JPanel) {
                c.setBackground(cardBg);
                ((JPanel) c).setBorder(new LineBorder(isDarkMode ? Color.DARK_GRAY : new Color(222, 226, 230), 2, true));
                for (Component sub : ((JPanel) c).getComponents()) {
                    if (sub instanceof JLabel && !((JLabel)sub).getText().isEmpty()) {
                        // Title label stays the same accent color or slightly brighter in dark mode
                    }
                }
            }
        }
        SwingUtilities.updateComponentTreeUI(this);
    }
}
