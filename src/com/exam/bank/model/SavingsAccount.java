package com.exam.bank.model;

public class SavingsAccount extends BankAccount {
    private double depositAmount; // Số tiền gửi
    private String depositDate; // Ngày gửi
    private double interestRate; // Lãi suất (0.05 = 5%)
    private int termMonths;

    public SavingsAccount(int id, String code, String owner, String createdDate,
            double depositAmount, String depositDate, double interestRate, int termMonths) {
        super(id, code, owner, createdDate);
        // Validate theo đề bài: số dương
        if (depositAmount <= 0)
            throw new IllegalArgumentException("So tien gui phai > 0");
        if (interestRate <= 0)
            throw new IllegalArgumentException("Lai suat phai > 0");
        if (termMonths <= 0)
            throw new IllegalArgumentException("Ky han phai > 0");
        this.depositAmount = depositAmount;
        this.depositDate = depositDate;
        this.interestRate = interestRate;
        this.termMonths = termMonths;
    }

    // Getter (nếu cần thêm setter có thể bổ sung)
    public double getDepositAmount() {
        return depositAmount;
    }

    public String getDepositDate() {
        return depositDate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getTermMonths() {
        return termMonths;
    }

    /**
     * Ghi sang CSV theo đúng thứ tự cột, phân tách bằng dấu phẩy.
     * 8 field để phân biệt với tài khoản thanh toán (6 field).
     */
    @Override
    public String toCsv() {
        return String.join(",",
                String.valueOf(id), code, ownerName, createdDate,
                String.valueOf(depositAmount), depositDate,
                String.valueOf(interestRate), String.valueOf(termMonths));
    }

    // Hiển thị rõ ràng loại tài khoản + các thuộc tính riêng
    @Override
    public String toString() {
        return super.toString() + String.format(
                " | SAVINGS(deposit=%.2f, depositDate=%s, rate=%.4f, term=%d)",
                depositAmount, depositDate, interestRate, termMonths);
    }
}
