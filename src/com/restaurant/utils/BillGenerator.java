package com.restaurant.utils;

import com.restaurant.model.Order;
import com.restaurant.model.OrderItem;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Date;

public class BillGenerator {
    
    public static String generateBill(Order order) {
        String fileName = "Bill_ORD_" + order.getId() + ".txt";
        
        StringBuilder bill = new StringBuilder();
        bill.append("==========================================\n");
        bill.append("           SWADISH SAFFRON 🍽️           \n");
        bill.append("==========================================\n");
        bill.append("Order ID: ").append(order.getId()).append("\n");
        bill.append("Date:     ").append(new Date().toString()).append("\n");
        bill.append("Customer ID: ").append(order.getUserId()).append("\n");
        bill.append("------------------------------------------\n");
        bill.append(String.format("%-20s %-10s %-10s\n", "Item", "Qty", "Price"));
        bill.append("------------------------------------------\n");
        
        for (OrderItem item : order.getItems()) {
            bill.append(String.format("%-20s %-10d ₹%-10.2f\n", 
                item.getMenuItem().getName(), 
                item.getQuantity(), 
                item.getMenuItem().getPrice() * item.getQuantity()));
        }
        
        bill.append("------------------------------------------\n");
        bill.append(String.format("%-31s ₹%-10.2f\n", "TOTAL AMOUNT:", order.getTotalPrice()));
        bill.append("------------------------------------------\n");
        bill.append("Payment:  ").append(order.getPaymentMethod()).append("\n");
        bill.append("Address:  ").append(order.getDeliveryAddress()).append("\n");
        bill.append("==========================================\n");
        bill.append("     Thank you for dining with us! 🙏    \n");
        bill.append("==========================================\n");

        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write(bill.toString());
            return fileName;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
