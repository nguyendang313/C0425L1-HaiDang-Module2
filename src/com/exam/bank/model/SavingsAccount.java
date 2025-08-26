package com.exam.bank.model;

public class SavingsAccount extends BankAccount {
    @Override
    public String toCsv() { return null; }

    private static SavingsAccount inputSavings() {
        System.out.print("Ma tai khoan: ");
        String code = readRequired();
        System.out.print("Ten chu tai khoan: ");
        String owner = readRequired();
        System.out.print("Ngay tao (yyyy-MM-dd): ");
        String createdDate = readRequired();
        System.out.print("So tien gui tiet kiem: ");
        double deposit = readPositiveDouble();
        System.out.print("Ngay gui (yyyy-MM-dd): ");
        String depositDate = readRequired();
        System.out.print("Lai suat (vi du 0.05 cho 5%): ");
        double rate = readPositiveDouble();
        System.out.print("Ky han (so thang): ");
        int term = readPositiveInt();
        return new SavingsAccount(0, code, owner, createdDate, deposit, depositDate, rate, term);
    }private double depositAmount; // Số tiền gửi
    private String depositDate; // Ngày gửi
    private double interestRate; // Lãi suất (0.05 = 5%)
    private int termMonths; // Kỳ hạn (tháng)


    public SavingsAccount(int id, String code, String owner, String createdDate,
                          double depositAmount, String depositDate, double interestRate, int termMonths) {
        super(id, code, owner, createdDate);

        if (depositAmount <= 0) throw new IllegalArgumentException("So tien gui phai > 0");
        if (interestRate <= 0) throw new IllegalArgumentException("Lai suat phai > 0");
        if (termMonths <= 0) throw new IllegalArgumentException("Ky han phai > 0");
        this.depositAmount = depositAmount;
        this.depositDate = depositDate;
        this.interestRate = interestRate;
        this.termMonths = termMonths;
    }

    public double getDepositAmount() { return depositAmount; }
    public String getDepositDate() { return depositDate; }
    public double getInterestRate() { return interestRate; }
    public int getTermMonths() { return termMonths; }


    @Override
    public String toCsv() {
        return String.join(",",
                String.valueOf(id), code, ownerName, createdDate,
                String.valueOf(depositAmount), depositDate,
                String.valueOf(interestRate), String.valueOf(termMonths)
        );
    }


    @Override
    public String toString() {
        return super.toString() + String.format(
                " | SAVINGS(deposit=%.2f, depositDate=%s, rate=%.4f, term=%d)",
                depositAmount, depositDate, interestRate, termMonths);
    }
}
