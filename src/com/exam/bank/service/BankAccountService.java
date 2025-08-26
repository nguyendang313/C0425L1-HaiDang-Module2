package com.exam.bank.service;

import com.exam.bank.exception.NotFoundBankAccountException;
import com.exam.bank.model.BankAccount;
import com.exam.bank.model.PaymentAccount;
import com.exam.bank.model.SavingsAccount;
import com.exam.bank.repo.BankAccountRepository;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class BankAccountService {
    private final BankAccountRepository repo;

    public BankAccountService(String csvPath) {
        this.repo = new BankAccountRepository(csvPath);
    }

    /** Lấy toàn bộ tài khoản (đọc CSV) */
    public List<BankAccount> getAll() throws IOException {
        return repo.findAll();
    }

    /** Sinh id kế tiếp = max(id) + 1, nếu rỗng -> 1 */
    private int nextId(List<BankAccount> list) {
        int max = 0;
        for (BankAccount a : list) {
            if (a.getId() > max)
                max = a.getId();
        }
        return max + 1;
    }

    public void addSavingsAccount(SavingsAccount acc) throws IOException {
        List<BankAccount> list = repo.findAll();
        acc.setId(nextId(list));
        list.add(acc);
        repo.saveAll(list);
    }

    /** Thêm tài khoản thanh toán và lưu CSV */
    public void addPaymentAccount(PaymentAccount acc) throws IOException {
        List<BankAccount> list = repo.findAll();
        acc.setId(nextId(list));
        list.add(acc);
        repo.saveAll(list);
    }

    public BankAccount findByCodeExact(String code) throws IOException {
        List<BankAccount> all = repo.findAll();
        for (BankAccount a : all) {
            if (a.getCode().equals(code))
                return a;
        }
        throw new NotFoundBankAccountException("Tai khoan khong ton tai.");
    }

    public void deleteByCode(String code) throws IOException {
        List<BankAccount> list = repo.findAll();
        boolean removed = false;
        List<BankAccount> newList = new ArrayList<>();
        for (BankAccount a : list) {
            if (a.getCode().equals(code)) {
                removed = true; // đánh dấu đã xóa
            } else {
                newList.add(a);
            }
        }
        if (!removed)
            throw new NotFoundBankAccountException("Tai khoan khong ton tai.");
        repo.saveAll(newList);
    }

    public List<BankAccount> search(String keyword) throws IOException {
        String kw = keyword.toLowerCase(Locale.ROOT);
        List<BankAccount> src = repo.findAll();
        List<BankAccount> out = new ArrayList<>();
        for (BankAccount a : src) {
            String code = a.getCode() == null ? "" : a.getCode().toLowerCase(Locale.ROOT);
            String owner = a.getOwnerName() == null ? "" : a.getOwnerName().toLowerCase(Locale.ROOT);
            if (code.contains(kw) || owner.contains(kw))
                out.add(a);
        }
        return out;
    }
}