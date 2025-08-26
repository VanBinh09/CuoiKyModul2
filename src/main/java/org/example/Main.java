package org.example;
import model.*;
import exception.*;
import java.util.*;
import service.*;



public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BankAccountManager manager = new BankAccountManager();

        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Thêm mới");
            System.out.println("2. Xóa");
            System.out.println("3. Xem danh sách");
            System.out.println("4. Tìm kiếm");
            System.out.println("5. Thoát");
            System.out.print("Chọn: ");

            String choice = sc.nextLine();
            switch (choice) {
                case "1": manager.themMoi(sc); break;
                case "2": manager.xoa(sc); break;
                case "3": manager.hienThi(); break;
                case "4": manager.timKiem(sc); break;
                case "5": System.exit(0);
                default: System.out.println("Lựa chọn không hợp lệ");
            }
        }
    }
}