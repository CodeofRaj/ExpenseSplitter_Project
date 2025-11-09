package com.project.main;

import java.util.Scanner;

import com.project.service.ExpenseManager;

public class Main {
	public static void main(String[] args) {
        ExpenseManager manager = new ExpenseManager();
        Scanner sc = new Scanner(System.in);

        System.out.println("🧾 Core Java Expense Splitter!");

        System.out.print("Enter number of users: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter user " + (i + 1) + " name: ");
            manager.addUser(sc.nextLine());
        }

        System.out.print("\nEnter number of expenses: ");
        int m = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < m; i++) {
            System.out.print("Who paid (name1): ");
            String name = sc.nextLine();
            System.out.print("Amount paid: ");
            double amt = sc.nextDouble();
            sc.nextLine();
            manager.addExpense(name, amt);
        }

        manager.showBalance();
        
    }
}

