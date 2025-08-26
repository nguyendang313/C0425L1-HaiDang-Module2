package com.exam.bank.model;

public abstract class BankAccount {
    protected int id;
    protected String code;
    protected String ownerName;
    protected String createdDate;

    public BankAccount(int id, String code, String ownerName, String createdDate) {
        this.id = id;
        this.code = code;
        this.ownerName = ownerName;
        this.createdDate = createdDate;
    }


    // Getter/Setter cần thiết
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getCode() { return code; }
    public String getOwnerName() { return ownerName; }
    public String getCreatedDate() { return createdDate; }


    // Phương thức trừu tượng yêu cầu lớp con cung cấp biểu diễn CSV
    public abstract String toCsv();


    // toString() để in ra console theo yêu cầu đề bài (hiển thị thông tin)
    @Override
    public String toString() {
        return String.format("[id=%d, code=%s, owner=%s, created=%s]", id, code, ownerName, createdDate);
    }
}
