package com.restaurant.ui.components;

import com.restaurant.model.MenuItem;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ItemCard extends JPanel {
    private MenuItem item;
    private Color accentColor = new Color(231, 76, 60); // Default reddish accent

    public ItemCard(MenuItem item) {
        this.item = item;
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        setBorder(new LineBorder(new Color(240, 240, 240), 1, true));
        setPreferredSize(new Dimension(180, 280));

        // 1. Image Holder
        JPanel imgContainer = new JPanel(new BorderLayout());
        imgContainer.setOpaque(false);
        imgContainer.setPreferredSize(new Dimension(180, 140));
        
        JLabel imgLabel = new JLabel();
        try {
            String path = "images/" + item.getImagePath();
            java.io.File imgFile = new java.io.File(path);
            if (imgFile.exists()) {
                ImageIcon icon = new ImageIcon(path);
                if (icon.getIconWidth() <= 0) {
                    System.out.println("❌ ERROR: Image is broken or unsupported format (e.g. WebP renamed to PNG) -> " + path);
                    imgLabel.setText("No Image ❌");
                } else {
                    Image img = icon.getImage().getScaledInstance(180, 140, Image.SCALE_SMOOTH);
                    imgLabel.setIcon(new ImageIcon(img));
                }
            } else {
                System.out.println("❌ ERROR: Image not found for " + item.getName() + " at path: " + imgFile.getAbsolutePath());
                imgLabel.setText("Missing ❌");
            }
        } catch (Exception e) {
            System.err.println("❌ EXCEPTION loading image for " + item.getName() + ": " + e.getMessage());
            imgLabel.setText("Error ❌");
        }
        imgLabel.setHorizontalAlignment(SwingConstants.CENTER);
        imgLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        imgLabel.setForeground(Color.RED);
        
        imgContainer.add(imgLabel, BorderLayout.CENTER);
        add(imgContainer, BorderLayout.NORTH);

        // 2. Info Panel
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setOpaque(false);
        infoPanel.setBorder(new EmptyBorder(10, 12, 10, 12));

        JLabel nameLabel = new JLabel("<html><body style='width: 140px; font-family: Segoe UI; font-weight: bold; font-size: 13px;'>" + item.getName() + "</body></html>");
        nameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel priceLabel = new JLabel("₹" + String.format("%.1f", item.getPrice()));
        priceLabel.setFont(new Font("Segoe UI", Font.BOLD, 15));
        priceLabel.setForeground(new Color(39, 174, 96));
        priceLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel descLabel = new JLabel("<html><body style='width: 140px; font-family: Segoe UI; font-size: 10px; color: gray;'>" + item.getDescription() + "</body></html>");
        descLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        infoPanel.add(nameLabel);
        infoPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        infoPanel.add(priceLabel);
        infoPanel.add(Box.createRigidArea(new Dimension(0, 8)));
        infoPanel.add(descLabel);

        add(infoPanel, BorderLayout.CENTER);

        // 3. Add to Cart & Order Now Buttons
        JButton addBtn = new JButton("Add to Cart");
        addBtn.setFont(new Font("Segoe UI", Font.BOLD, 11));
        addBtn.setBackground(new Color(44, 62, 80));
        addBtn.setForeground(Color.WHITE);
        addBtn.setFocusPainted(false);
        addBtn.setBorderPainted(false);
        addBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        addBtn.addActionListener(e -> {
            com.restaurant.utils.CartManager.getInstance().addItem(item);
            JOptionPane.showMessageDialog(this, "✅ " + item.getName() + " added to cart!");
        });

        JButton orderBtn = new JButton("Order Now");
        orderBtn.setFont(new Font("Segoe UI", Font.BOLD, 11));
        orderBtn.setBackground(new Color(231, 76, 60)); 
        orderBtn.setForeground(Color.WHITE);
        orderBtn.setFocusPainted(false);
        orderBtn.setBorderPainted(false);
        orderBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        orderBtn.addActionListener(e -> {
            com.restaurant.utils.CartManager.getInstance().addItem(item);
            new com.restaurant.ui.CheckoutScreen().setVisible(true);
            
            // Close the current window (like MenuScreen) when proceeding to checkout
            Window window = SwingUtilities.getWindowAncestor(this);
            if(window instanceof JFrame) {
                window.dispose();
            }
        });

        JPanel btnPanel = new JPanel(new GridLayout(1, 2, 5, 0));
        btnPanel.setOpaque(false);
        btnPanel.setBorder(new EmptyBorder(0, 10, 10, 10));
        btnPanel.add(addBtn);
        btnPanel.add(orderBtn);
        add(btnPanel, BorderLayout.SOUTH);

        // Hover Effect
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                setBorder(new LineBorder(new Color(231, 76, 60), 2, true));
            }
            @Override
            public void mouseExited(MouseEvent e) {
                setBorder(new LineBorder(new Color(240, 240, 240), 1, true));
            }
        });
    }
}
