package com.exam.bank.repo;

import com.exam.bank.model.BankAccount;
import com.exam.bank.model.PaymentAccount;
import com.exam.bank.model.SavingsAccount;
import com.exam.bank.util.CsvUtil;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class BankAccountRepository {
    private final Path csvPath;

    public BankAccountRepository(String csvPath) {
        this.csvPath = java.nio.file.Paths.get(csvPath);
    }

    public List<BankAccount> findAll() throws IOException {
        List<String> lines = CsvUtil.readAllLines(csvPath);
        List<BankAccount> result = new ArrayList<>();
        for (String line : lines) {
            String trimmed = line.trim();
            if (trimmed.isEmpty())
                continue; // bỏ qua dòng trống
            String[] parts = trimmed.split(",");
            if (parts.length == 8) {
                // Savings: id, code, owner, created, deposit, depositDate, rate, term
                int id = Integer.parseInt(parts[0]);
                String code = parts[1];
                String owner = parts[2];
                String created = parts[3];
                double deposit = Double.parseDouble(parts[4]);
                String depositDate = parts[5];
                double rate = Double.parseDouble(parts[6]);
                int term = Integer.parseInt(parts[7]);
                result.add(new SavingsAccount(id, code, owner, created, deposit, depositDate, rate, term));
            } else if (parts.length == 6) {
                // Payment: id, code, owner, created, card, balance
                int id = Integer.parseInt(parts[0]);
                String code = parts[1];
                String owner = parts[2];
                String created = parts[3];
                long card = Long.parseLong(parts[4]);
                double balance = Double.parseDouble(parts[5]);
                result.add(new PaymentAccount(id, code, owner, created, card, balance));
            } else {
                // Dòng không đúng định dạng -> bỏ qua để hệ thống robust
            }
        }
        // Sắp xếp theo id tăng dần để ổn định hiển thị
        result.sort(Comparator.comparingInt(BankAccount::getId));
        return result;
    }

    /** Ghi toàn bộ danh sách tài khoản về CSV (ghi đè) */
    public void saveAll(List<BankAccount> accounts) throws IOException {
        List<String> lines = accounts.stream().map(BankAccount::toCsv).collect(Collectors.toList());
        CsvUtil.writeAllLines(csvPath, lines);
    }
}
