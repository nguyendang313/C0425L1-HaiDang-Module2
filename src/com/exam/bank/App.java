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
        // Đường dẫn CSV có thể đổi dễ dàng khi cần.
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
                    return; // Kết thúc chương trình
                default:
                    System.out.println("Lua chon khong hop le. Vui long thu lai.");
            }
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("1. Them moi");
        System.out.println("2. Xoa");
        System.out.println("3. Xem danh sach");
        System.out.println("4. Tim kiem");
        System.out.println("5. Thoat");
        System.out.print("Chon chuc nang: ");
    }

    private static void handleAdd(BankAccountService service) {
        System.out.println("Chon loai tai khoan: 1. Tiet kiem 2. Thanh toan");
        String type = sc.nextLine().trim();
        try {
            if ("1".equals(type)) {
                SavingsAccount acc = inputSavings(); // Thu thập dữ liệu hợp lệ từ console
                service.addSavingsAccount(acc); // Gọi Service để thêm & ghi CSV
                System.out.println("=> Them moi tai khoan tiet kiem thanh cong.");
            } else if ("2".equals(type)) {
                PaymentAccount acc = inputPayment();
                service.addPaymentAccount(acc);
                System.out.println("=> Them moi tai khoan thanh toan thanh cong.");
            } else {
                System.out.println("Loai khong hop le.");
            }
        } catch (IllegalArgumentException | IOException e) {
            // IllegalArgumentException: do validate ở constructor các model.
            // IOException: do đọc/ghi CSV.
            System.out.println("Loi: " + e.getMessage());
        }
    }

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
    }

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

    private static void handleDelete(BankAccountService service) {
        System.out.print("Nhap MA TAI KHOAN can xoa: ");
        String code = sc.nextLine().trim();
        try {
            BankAccount acc = service.findByCodeExact(code);
            System.out.println("Tim thay: " + acc);
            System.out.print("Ban co chac muon xoa? (Yes/No): ");
            String confirm = sc.nextLine().trim();
            if (confirm.equalsIgnoreCase("Yes")) {
                service.deleteByCode(code);
                System.out.println("=> Da xoa. Danh sach hien tai:");
                handleList(service);
            } else {
                System.out.println("Huy xoa. Quay ve menu chinh.");
            }
        } catch (NotFoundBankAccountException e) {
            // Theo đề bài: throw thông điệp "Tài khoản không tồn tại." (không dấu: Tai
            // khoan khong ton tai.)
            System.out.println(e.getMessage());
            System.out.println("Nhan Enter de quay lai menu chinh.");
            sc.nextLine();
        } catch (IOException e) {
            System.out.println("Loi IO: " + e.getMessage());
        }
    }

    private static void handleList(BankAccountService service) {
        try {
            List<BankAccount> list = service.getAll();
            if (list.isEmpty()) {
                System.out.println("(Danh sach rong)");
            } else {
                list.forEach(System.out::println); // rely on toString() ở các model
            }
        } catch (IOException e) {
            System.out.println("Loi IO: " + e.getMessage());
        }
    }

    private static void handleSearch(BankAccountService service) {
        System.out.print("Nhap tu khoa (theo Ma TK hoac Ten chu TK): ");
        String keyword = sc.nextLine().trim();
        try {
            List<BankAccount> results = service.search(keyword);
            if (results.isEmpty()) {
                System.out.println("Khong tim thay tai khoan phu hop.");
            } else {
                results.forEach(System.out::println);
            }
        } catch (IOException e) {
            System.out.println("Loi IO: " + e.getMessage());
        }
    }

    private static String readRequired() {
        while (true) {
            String s = sc.nextLine().trim();
            if (!s.isEmpty())
                return s;
            System.out.print("Truong nay bat buoc. Nhap lai: ");
        }
    }

    /** Số thực dương */
    private static double readPositiveDouble() {
        while (true) {
            try {
                double d = Double.parseDouble(sc.nextLine().trim());
                if (d > 0)
                    return d;
            } catch (NumberFormatException ignored) {
            }
            System.out.print("Vui long nhap so duong: ");
        }
    }

    private static int readPositiveInt() {
        while (true) {
            try {
                int v = Integer.parseInt(sc.nextLine().trim());
                if (v > 0)
                    return v;
            } catch (NumberFormatException ignored) {
            }
            System.out.print("Vui long nhap so nguyen duong: ");
        }
    }

    /** Số nguyên dương (kiểu long), dùng cho số thẻ */
    private static long readPositiveLong() {
        while (true) {
            try {
                long v = Long.parseLong(sc.nextLine().trim());
                if (v > 0)
                    return v;
            } catch (NumberFormatException ignored) {
            }
            System.out.print("Vui long nhap so nguyen duong: ");
        }
    }
}
