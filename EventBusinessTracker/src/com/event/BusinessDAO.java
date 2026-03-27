package com.event;

import java.sql.*;

public class BusinessDAO {

    public void addCustomer(String name, String phone) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "INSERT INTO customers(name, phone) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(q);

            ps.setString(1, name);
            ps.setString(2, phone);

            ps.executeUpdate();
            System.out.println("Customer Added!");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void addEvent(int customerId, String eventName, double amount) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "INSERT INTO events(customer_id, event_name, total_amount) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(q);

            ps.setInt(1, customerId);
            ps.setString(2, eventName);
            ps.setDouble(3, amount);

            ps.executeUpdate();
            System.out.println("Event Added!");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void addExpense(int eventId, String name, double amount) {
        try {
            Connection con = DBConnection.getConnection();
            String q = "INSERT INTO expenses(event_id, expense_name, amount) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(q);

            ps.setInt(1, eventId);
            ps.setString(2, name);
            ps.setDouble(3, amount);

            ps.executeUpdate();
            System.out.println("Expense Added!");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void viewProfit(int eventId) {
        try {
            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet ev = st.executeQuery("SELECT event_name, total_amount FROM events WHERE id=" + eventId);
            ev.next();

            String eventName = ev.getString("event_name");
            double total = ev.getDouble("total_amount");

            ResultSet exp = st.executeQuery("SELECT SUM(amount) total FROM expenses WHERE event_id=" + eventId);
            exp.next();

            double expense = exp.getDouble("total");

            if (expense == 0) expense = 0;

            double profit = total - expense;

         // Profit percentage calculation
         double profitPercent = 0;

         if (total != 0) {
             profitPercent = (profit / total) * 100;
         }

         System.out.println("\n--- EVENT REPORT ---");
         System.out.println("Event: " + eventName);
         System.out.println("Total Amount: " + total);
         System.out.println("Expenses: " + expense);
         System.out.println("Profit: " + profit);
         System.out.println("Profit %: " + profitPercent + "%");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}