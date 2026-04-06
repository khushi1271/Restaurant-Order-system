package com.restaurant.ui;

import com.restaurant.dao.MenuDAO;
import com.restaurant.model.MenuItem;
import com.restaurant.ui.components.ItemCard;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class MenuScreen extends JFrame {
    private List<MenuItem> allItems;
    private List<MenuItem> filteredItems;
    private JPanel gridPanel;
    private JTextField searchField;
    private JComboBox<String> categoryFilter;
    private JComboBox<String> priceFilter;
    private MenuDAO menuDAO = new MenuDAO();

    public MenuScreen() {
        this("All");
    }

    public MenuScreen(String defaultCategory) {
        setTitle("Swadish Saffron - Premium Menu 🍽️");
        setSize(1100, 850);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(250, 250, 250));

        // 1. Loading Data
        allItems = menuDAO.getAllMenuItems();
        if (allItems == null || allItems.isEmpty()) {
            // If DB is empty, show a message or use default items?
            // User: "20 items per category". Assume DB is seeded.
            allItems = new ArrayList<>();
        }
        filteredItems = new ArrayList<>(allItems);

        // 2. TOP BAR (Search & Filters)
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(Color.WHITE);
        topBar.setBorder(new EmptyBorder(25, 35, 25, 35));

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        searchPanel.setOpaque(false);
        
        JButton backBtn = new JButton("← Back");
        backBtn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        backBtn.setBackground(new Color(230, 230, 230));
        backBtn.setFocusPainted(false);
        backBtn.addActionListener(e -> {
            dispose(); // Dashboard is likely already open or we can re-open it
        });
        searchPanel.add(backBtn);

        JLabel clueLabel = new JLabel("🔍 Search Food:");
        clueLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        searchPanel.add(clueLabel);

        searchField = new JTextField("e.g. Paneer, Biryani...");
        searchField.setForeground(Color.GRAY);
        searchField.setPreferredSize(new Dimension(250, 40));
        searchField.setFont(new Font("Segoe UI", Font.ITALIC, 14));
        
        // Custom placeholder logic
        searchField.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                if (searchField.getText().equals("e.g. Paneer, Biryani...")) {
                    searchField.setText("");
                    searchField.setForeground(Color.BLACK);
                    searchField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
                }
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                if (searchField.getText().isEmpty()) {
                    searchField.setForeground(Color.GRAY);
                    searchField.setFont(new Font("Segoe UI", Font.ITALIC, 14));
                    searchField.setText("e.g. Paneer, Biryani...");
                }
            }
        });
        
        searchField.addActionListener(e -> applyFilters());
        searchPanel.add(searchField);

        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        filterPanel.setOpaque(false);

        String[] categories = {"All", "Veg Delight", "Meat Lovers", "Cool Drinks", "Sweet Dish"};
        categoryFilter = new JComboBox<>(categories);
        categoryFilter.setSelectedItem(defaultCategory);
        categoryFilter.setPreferredSize(new Dimension(160, 45));
        categoryFilter.setBackground(Color.WHITE);
        categoryFilter.addActionListener(e -> applyFilters());
        
        String[] prices = {"All Prices", "Below ₹300", "₹300 - ₹500", "Above ₹500"};
        priceFilter = new JComboBox<>(prices);
        priceFilter.setPreferredSize(new Dimension(160, 45));
        priceFilter.setBackground(Color.WHITE);
        priceFilter.addActionListener(e -> applyFilters());

        filterPanel.add(new JLabel("Category:"));
        filterPanel.add(categoryFilter);
        filterPanel.add(new JLabel("Price:"));
        filterPanel.add(priceFilter);
        
        JButton cartBtn = new JButton("View Cart 🛒");
        cartBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        cartBtn.setBackground(new Color(46, 204, 113));
        cartBtn.setForeground(Color.WHITE);
        cartBtn.setFocusPainted(false);
        cartBtn.setPreferredSize(new Dimension(140, 45));
        cartBtn.addActionListener(e -> new CartScreen().setVisible(true));
        filterPanel.add(Box.createRigidArea(new Dimension(15, 0)));
        filterPanel.add(cartBtn);

        topBar.add(searchPanel, BorderLayout.WEST);
        topBar.add(filterPanel, BorderLayout.EAST);
        add(topBar, BorderLayout.NORTH);

        // 3. CENTER CONTENT (Grid with Scroll)
        gridPanel = new JPanel(new GridLayout(0, 5, 20, 25));
        gridPanel.setBackground(new Color(250, 250, 250));
        gridPanel.setBorder(new EmptyBorder(20, 35, 20, 35));

        JScrollPane scrollPane = new JScrollPane(gridPanel);
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        add(scrollPane, BorderLayout.CENTER);

        // 4. BOTTOM AREA (AI Recommendations)
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(new Color(44, 62, 80));
        bottomPanel.setBorder(new EmptyBorder(20, 35, 20, 35));
        
        JLabel aiLabel = new JLabel("🤖 AI Recommends: Special Chef Picks For You ✨");
        aiLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        aiLabel.setForeground(Color.WHITE);
        aiLabel.setBorder(new EmptyBorder(0, 0, 15, 0));
        bottomPanel.add(aiLabel, BorderLayout.NORTH);

        JPanel aiContent = new JPanel(new GridLayout(1, 4, 20, 0));
        aiContent.setOpaque(false);
        
        // Randomly pick 4 items for recommendation
        List<MenuItem> recommendations = allItems.stream().limit(4).collect(Collectors.toList());
        for (MenuItem item : recommendations) {
            aiContent.add(createMiniRecommendationCard(item));
        }
        bottomPanel.add(aiContent, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        applyFilters();
    }

    private void applyFilters() {
        String searchText = searchField.getText().toLowerCase();
        // Ignore the clue/placeholder text during filtering
        final String finalSearch = searchText.equals("e.g. paneer, biryani...") ? "" : searchText;
        
        String cat = (String) categoryFilter.getSelectedItem();
        String prRange = (String) priceFilter.getSelectedItem();

        filteredItems = allItems.stream()
            .filter(i -> i.getName().toLowerCase().contains(finalSearch) || i.getDescription().toLowerCase().contains(finalSearch))
            .filter(i -> cat.equals("All") || i.getCategory().equalsIgnoreCase(cat))
            .filter(i -> {
                if (prRange.equals("All Prices")) return true;
                if (prRange.equals("Below ₹300")) return i.getPrice() < 300;
                if (prRange.equals("₹300 - ₹500")) return i.getPrice() >= 300 && i.getPrice() <= 500;
                if (prRange.equals("Above ₹500")) return i.getPrice() > 500;
                return true;
            })
            .collect(Collectors.toList());

        updateGrid();
    }

    private void updateGrid() {
        gridPanel.removeAll();
        for (MenuItem item : filteredItems) {
            gridPanel.add(new ItemCard(item));
        }
        
        // Fill remaining spaces to keep layout consistent if items are fewer than 5
        int remaining = 5 - (filteredItems.size() % 5);
        if (remaining != 5) {
            for (int i = 0; i < remaining; i++) {
                gridPanel.add(new Box.Filler(new Dimension(180, 0), new Dimension(180, 0), new Dimension(180, 1000)));
            }
        }

        gridPanel.revalidate();
        gridPanel.repaint();
    }

    private JPanel createMiniRecommendationCard(MenuItem item) {
        JPanel card = new JPanel(new BorderLayout(15, 0));
        card.setBackground(new Color(255, 255, 255, 40));
        card.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        JLabel imgLabel = new JLabel();
        try {
            ImageIcon icon = new ImageIcon("images/" + item.getImagePath());
            Image img = icon.getImage().getScaledInstance(65, 65, Image.SCALE_SMOOTH);
            imgLabel.setIcon(new ImageIcon(img));
        } catch (Exception e) {}
        
        JPanel detailPanel = new JPanel(new BorderLayout());
        detailPanel.setOpaque(false);
        
        JLabel name = new JLabel("<html><b>" + item.getName() + "</b></html>");
        name.setForeground(Color.WHITE);
        name.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        
        JLabel price = new JLabel("₹" + item.getPrice());
        price.setForeground(new Color(46, 204, 113));
        price.setFont(new Font("Segoe UI", Font.BOLD, 14));
        
        JButton buyBtn = new JButton("Order Now");
        buyBtn.setFont(new Font("Segoe UI", Font.BOLD, 10));
        buyBtn.setBackground(new Color(231, 76, 60));
        buyBtn.setForeground(Color.WHITE);
        buyBtn.setPreferredSize(new Dimension(80, 25));
        buyBtn.setFocusPainted(false);
        buyBtn.addActionListener(e -> {
            com.restaurant.utils.CartManager.getInstance().addItem(item);
            new com.restaurant.ui.CheckoutScreen().setVisible(true);
            
            // Close MenuScreen
            Window window = SwingUtilities.getWindowAncestor(card);
            if(window instanceof JFrame) {
                window.dispose();
            }
        });

        JPanel textPanel = new JPanel(new GridLayout(2, 1));
        textPanel.setOpaque(false);
        textPanel.add(name);
        textPanel.add(price);

        detailPanel.add(textPanel, BorderLayout.CENTER);
        detailPanel.add(buyBtn, BorderLayout.SOUTH);
        
        card.add(imgLabel, BorderLayout.WEST);
        card.add(detailPanel, BorderLayout.CENTER);
        
        return card;
    }

    public static void main(String[] args) {
        // For standalone testing
        SwingUtilities.invokeLater(() -> new MenuScreen().setVisible(true));
    }
}
