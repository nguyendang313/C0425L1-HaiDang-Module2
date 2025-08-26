package com.exam.bank.model;

public class PaymentAccount extends BankAccount {

    private static PaymentAccount inputPayment() {
        System.out.print("Ma tai khoan: ");
        String code = readRequired();
        System.out.print("Ten chu tai khoan: ");
        String owner = readRequired();
        System.out.print("Ngay tao (yyyy-MM-dd): ");
        String createdDate = readRequired();
        System.out.print("So the: ");
        long cardNo = readPositiveLong();
        System.out.print("So tien trong tai khoan: ");
        double balance = readPositiveDouble();
        return new PaymentAccount(0, code, owner, createdDate, cardNo, balance);
    }

    private long cardNumber; // Số thẻ
    private double balance; // Số dư tài khoản

    public PaymentAccount(int id, String code, String owner, String createdDate,
                          long cardNumber, double balance) {
        super(id, code, owner, createdDate);
        if (cardNumber <= 0) throw new IllegalArgumentException("So the phai > 0");
        if (balance <= 0) throw new IllegalArgumentException("So tien trong tai khoan phai > 0");
        this.cardNumber = cardNumber;
        this.balance = balance;
    }

    public long getCardNumber() { return cardNumber; }
    public double getBalance() { return balance; }

    @Override
    public String toCsv() {
        return String.join(",",
                String.valueOf(id), code, ownerName, createdDate,
                String.valueOf(cardNumber), String.valueOf(balance)
        );
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | PAYMENT(card=%d, balance=%.2f)", cardNumber, balance);
    }
}
