package com.exam.bank;
import com.exam.bank.exception.NotFoundBankAccountException;
import com.exam.bank.model.BankAccount;
import com.exam.bank.model.PaymentAccount;
import com.exam.bank.model.SavingsAccount;
import com.exam.bank.service.BankAccountService;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class App {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        BankAccountService service = new BankAccountService("data/bank_accounts.csv");
        System.out.println("===== QUAN LY TAI KHOAN NGAN HANG =====");
        while (true) {
            printMenu();
            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1":
                    handleAdd(service);
                    break;
                case "2":
                    handleDelete(service);
                    break;
                case "3":
                    handleList(service);
                    break;
                case "4":
                    handleSearch(service);
                    break;
                case "5":
                    System.out.println("Tam biet!");
                    return;
                default:
                    System.out.println("Lua chon khong hop le. Vui long thu lai.");
            }
        }
    }private static final Scanner sc = new Scanner(System.in);

    private static String readRequired() {
        while (true) {
            String s = sc.nextLine().trim();
            if (!s.isEmpty()) return s;
            System.out.print("Truong nay bat buoc. Nhap lai: ");
        }
    }

    private static double readPositiveDouble() {
        while (true) {
            try {
                double d = Double.parseDouble(sc.nextLine().trim());
                if (d > 0) return d;
            } catch (NumberFormatException ignored) {}
            System.out.print("Vui long nhap so duong: ");
        }
    }

    private static int readPositiveInt() {
        while (true) {
            try {
                int v = Integer.parseInt(sc.nextLine().trim());
                if (v > 0) return v;
            } catch (NumberFormatException ignored) {}
            System.out.print("Vui long nhap so nguyen duong: ");
        }
    }

    private static long readPositiveLong() {
        while (true) {
            try {
                long v = Long.parseLong(sc.nextLine().trim());
                if (v > 0) return v;
            } catch (NumberFormatException ignored) {}
            System.out.print("Vui long nhap so nguyen duong: ");
        }
    }
}
