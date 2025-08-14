package com.bank;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class BankApp {
	private static Map<String, BankingAccount> accounts = new HashMap<>();
    private static final String FILE_NAME = "accounts.txt";

    public static void main(String[] args) {
        loadAccounts();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Banking System ---");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    createAccount(sc);
                    break;
                case 2:
                    depositMoney(sc);
                    break;
                case 3:
                    withdrawMoney(sc);
                    break;
                case 4:
                    checkBalance(sc);
                    break;
                case 5:
                    saveAccounts();
                    System.out.println("Thank you for using Banking System!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void createAccount(Scanner sc) {
        sc.nextLine(); // consume newline
        System.out.print("Enter account number: ");
        String accNum = sc.nextLine();
        System.out.print("Enter account holder name: ");
        String accHolder = sc.nextLine();
        System.out.print("Enter initial balance: ");
        double balance = sc.nextDouble();

        BankingAccount account = new BankingAccount(accNum, accHolder, balance);
        accounts.put(accNum, account);
        System.out.println("Account created successfully!");
    }

    private static void depositMoney(Scanner sc) {
        System.out.print("Enter account number: ");
        String accNum = sc.next();
        BankingAccount account = accounts.get(accNum);
        if (account != null) {
            System.out.print("Enter amount to deposit: ");
            double amount = sc.nextDouble();
            account.deposit(amount);
        } else {
            System.out.println("Account not found!");
        }
    }

    private static void withdrawMoney(Scanner sc) {
        System.out.print("Enter account number: ");
        String accNum = sc.next();
        BankingAccount account = accounts.get(accNum);
        if (account != null) {
            System.out.print("Enter amount to withdraw: ");
            double amount = sc.nextDouble();
            account.withdraw(amount);
        } else {
            System.out.println("Account not found!");
        }
    }

    private static void checkBalance(Scanner sc) {
        System.out.print("Enter account number: ");
        String accNum = sc.next();
        BankingAccount account = accounts.get(accNum);
        if (account != null) {
            System.out.println("Account Holder: " + account.getAccountHolder());
            System.out.println("Balance: " + account.getBalance());
        } else {
            System.out.println("Account not found!");
        }
    }

    private static void saveAccounts() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(new ArrayList<>(accounts.values()));
            System.out.println("Accounts saved to file.");
        } catch (IOException e) {
            System.out.println("Error saving accounts: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private static void loadAccounts() {
        File file = new File(FILE_NAME);
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                List<BankingAccount> accountList = (List<BankingAccount>) ois.readObject();
                for (BankingAccount acc : accountList) {
                    accounts.put(acc.getAccountNumber(), acc);
                }
                System.out.println("Accounts loaded from file.");
            } catch (IOException | ClassNotFoundException e) {
                System.out.println("Error loading accounts: " + e.getMessage());
            }
        }
    }
}
