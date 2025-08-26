package service;
import model.*;
import exception.*;
import java.io.*;
import java.util.*;



public class BankAccountManager {
    private static final String FILE_PATH = System.getProperty("user.dir") + "/data/bank_accounts.csv";

    private List<TaiKhoanNganHang> accounts = new ArrayList<>();

    public BankAccountManager() {
        loadFromFile();
    }



    // Đọc file CSV
    private void loadFromFile() {
        accounts.clear();
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            System.out.println("[INFO] File CSV chưa tồn tại, sẽ được tạo mới khi lưu.");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 8) {
                    accounts.add(new TaiKhoanTietKiem(
                            Integer.parseInt(data[0]), data[1], data[2], data[3],
                            Double.parseDouble(data[4]), data[5],
                            Double.parseDouble(data[6]), Integer.parseInt(data[7])
                    ));
                } else if (data.length == 6) {
                    accounts.add(new TaiKhoanThanhToan(
                            Integer.parseInt(data[0]), data[1], data[2], data[3],
                            data[4], Double.parseDouble(data[5])
                    ));
                }
            }
            System.out.println("[INFO] Đã đọc " + accounts.size() + " tài khoản từ file CSV.");
        } catch (IOException e) {
            System.out.println("[ERROR] Lỗi đọc file: " + e.getMessage());
        }
    }

    // Ghi file CSV
    private void saveToFile() {
        try {
            // Tạo thư mục data nếu chưa có
            File dir = new File("data");
            if (!dir.exists()) {
                dir.mkdirs();
                System.out.println("[INFO] Đã tạo thư mục data/");
            }

            try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH))) {
                for (TaiKhoanNganHang acc : accounts) {
                    bw.write(acc.toString());
                    bw.newLine();
                }
                System.out.println("[INFO] Đã ghi " + accounts.size() + " tài khoản vào file CSV.");
            }
        } catch (IOException e) {
            System.out.println("[ERROR] Lỗi ghi file: " + e.getMessage());
        }
    }

    private int nextId() {
        if (accounts.isEmpty()) return 1;
        return accounts.get(accounts.size() - 1).getId() + 1;
    }

    public void themMoi(Scanner sc) {
        System.out.println("1. Thêm tài khoản tiết kiệm");
        System.out.println("2. Thêm tài khoản thanh toán");
        int choice = Integer.parseInt(sc.nextLine());
        int id = nextId();

        System.out.print("Nhập mã tài khoản: ");
        String ma = sc.nextLine();
        System.out.print("Nhập tên chủ tài khoản: ");
        String ten = sc.nextLine();
        System.out.print("Nhập ngày tạo: ");
        String ngay = sc.nextLine();

        if (choice == 1) {
            System.out.print("Số tiền gửi: ");
            double tien = Double.parseDouble(sc.nextLine().replace(",", "."));
            if (tien <= 0) { System.out.println("[ERROR] Số tiền phải > 0"); return; }

            System.out.print("Ngày gửi: ");
            String ngayGui = sc.nextLine();

            System.out.print("Lãi suất: ");
            double ls = Double.parseDouble(sc.nextLine().replace(",", "."));

            System.out.print("Kỳ hạn (tháng): ");
            int kyHan = Integer.parseInt(sc.nextLine());

            accounts.add(new TaiKhoanTietKiem(id, ma, ten, ngay, tien, ngayGui, ls, kyHan));
        } else {
            System.out.print("Số thẻ: ");
            String soThe = sc.nextLine();

            System.out.print("Số tiền trong tài khoản: ");
            double soTien = Double.parseDouble(sc.nextLine().replace(",", "."));
            if (soTien < 0) { System.out.println("[ERROR] Số tiền phải >= 0"); return; }

            accounts.add(new TaiKhoanThanhToan(id, ma, ten, ngay, soThe, soTien));
        }
        saveToFile();
        System.out.println("[SUCCESS] Đã thêm thành công!");
    }

    public void xoa(Scanner sc) {
        System.out.print("Nhập mã tài khoản cần xóa: ");
        String ma = sc.nextLine();
        TaiKhoanNganHang acc = null;
        for (TaiKhoanNganHang a : accounts) {
            if (a.getMaTaiKhoan().equals(ma)) {
                acc = a;
                break;
            }
        }
        if (acc == null) {
            try {
                throw new NotFoundBankAccountException("Tài khoản không tồn tại.");
            } catch (NotFoundBankAccountException e) {
                System.out.println("[ERROR] " + e.getMessage());
            }
            return;
        }

        System.out.print("Bạn có chắc chắn muốn xóa? (Yes/No): ");
        String confirm = sc.nextLine();
        if (confirm.equalsIgnoreCase("Yes")) {
            accounts.remove(acc);
            saveToFile();
            System.out.println("[SUCCESS] Đã xóa thành công!");
        }
    }

    public void hienThi() {
        if (accounts.isEmpty()) {
            System.out.println("[INFO] Danh sách rỗng.");
            return;
        }
        for (TaiKhoanNganHang a : accounts) {
            if (a instanceof TaiKhoanTietKiem) {
                System.out.println("[TIẾT KIỆM] " + a);
            } else if (a instanceof TaiKhoanThanhToan) {
                System.out.println("[THANH TOÁN] " + a);
            }else {
                System.out.println("[KHÁC] " + a);
            }
        }
    }

    public void timKiem(Scanner sc) {
        System.out.print("Nhập từ khóa tìm kiếm (mã hoặc tên): ");
        String key = sc.nextLine();
        boolean found = false;
        for (TaiKhoanNganHang a : accounts) {
            if (a.getMaTaiKhoan().contains(key) || a.getTenChuTaiKhoan().contains(key)) {
                System.out.println(a);
                found = true;
            }
        }
        if (!found) {
            System.out.println("[INFO] Không tìm thấy tài khoản nào.");
        }
    }
}
