package com.event;

import java.util.Scanner;

/**
 * 
 */
public class Main {
    public static void main(String[] args) {

        BusinessDAO dao = new BusinessDAO();
        Scanner sc = new Scanner(System.in);
        
        while (true) {
            System.out.println("\n1.Add Customer");
            System.out.println("2.Add Event");
            System.out.println("3.Add Expense");
            System.out.println("4.View Profit");
            System.out.println("5.Exit");

            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    sc.nextLine();
                    System.out.print("Customer Name: ");
                    String name = sc.nextLine();

                    System.out.print("Phone: ");
                    String phone = sc.nextLine();

                    dao.addCustomer(name, phone);
                    break;

                case 2:
                    System.out.print("Customer ID: ");
                    int cid = sc.nextInt();

                    sc.nextLine();
                    System.out.print("Event Name: ");
                    String ename = sc.nextLine();

                    System.out.print("Total Amount: ");
                    double amt = sc.nextDouble();

                    dao.addEvent(cid, ename, amt);
                    break;

                case 3:
                    System.out.print("Event ID: ");
                    int eid = sc.nextInt();

                    sc.nextLine();
                    System.out.print("Expense Name: ");
                    String ex = sc.nextLine();

                    System.out.print("Amount: ");
                    double exAmt = sc.nextDouble();

                    dao.addExpense(eid, ex, exAmt);
                    break;

                case 4:
                    System.out.print("Event ID: ");
                    int vid = sc.nextInt();

                    dao.viewProfit(vid);
                    break;

                case 5:
                    System.exit(0);
            }
        }
    }
}