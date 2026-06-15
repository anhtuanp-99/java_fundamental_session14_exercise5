package main;

import entity.BankAccount;
import manager.BankManager;
import exception.InsufficientBalanceException;
import exception.InvalidAmountException;
import exception.AccountNotFoundException;
import java.util.Scanner;

/**
 * lớp chính chạy chương trình, hiển thị menu và xử lí các lựa chọn
 * Tách riêng phần nhập xuất và xử lí ngoại lệ (không lẫn vào logic nghiệp vụ)\
 * Dùng static cho các phương thức tiện ích
 */
public class Main {
   private static Scanner scanner = new Scanner(System.in);
   private static BankManager bankManager = new BankManager();

   public static void main(String[] args) {
       seedData(); // tạo 1 vài tài khoản mẫu
       int choice;
       do {
           printMenu();
           choice = readIn("Lựa chọn của bạn: ", 1, 6);
           switch (choice){
               case 1 -> deposit();
               case 2 -> withdraw();
               case 3 -> transfer();
               case 4 -> displayAccount();
               case 5 -> addNewAccount();
               case 6 -> System.out.println("Cảm ơn đã sử dụng dịch vụ!");
               default -> System.out.println("Chọn sai, vui lòng nhập lại!");
           }
       } while (choice != 6);
       scanner.close();
   }


   private static void printMenu(){
       System.out.println("\n=========== NGÂN HÀNG SỐ ===========");
       System.out.println("1. Gửi tiền");
       System.out.println("2. Rút tiền");
       System.out.println("3. Chuyển tiền");
       System.out.println("4. Xem danh sách tài khoản");
       System.out.println("5. Thêm tài khoản mới");
       System.out.println("6. Thoát");
   }

    // Đọc số nguyên từ bàn phím
   private static int readIn(String prompt, int min, int max){
       while (true){
           System.out.print(prompt);
           try {
               int n = Integer.parseInt(scanner.nextLine());
               if (n >= min && n <= max) return n;
               System.out.printf("Nhập số từ %d đến %d\n", min, max);
           } catch (NumberFormatException e){
               System.out.println("Lỗi: Vui lòng nhập số nguyên!");
           }
       }
   }

   private static double readDouble(String prompt){
       while (true){
           System.out.print(prompt);
           try {
               return Double.parseDouble(scanner.nextLine());
           } catch (NumberFormatException e){
               System.out.println("Lỗi: vui lòng nhập số thực hợp lệ!");
           }
       }
   }

   // Tạo dữ liệu mẫu: 3 tài khoản với số dư khác nhau
    private static void seedData(){
       try {
           bankManager.addAccount(new BankAccount("ACC001", 1_000_000));
           bankManager.addAccount(new BankAccount("ACC002", 2_500_000));
           bankManager.addAccount(new BankAccount("ACC003", 500_000));
       } catch (IllegalArgumentException e){
           System.out.println("Lỗi khi tạo dữ liệu mẫu: " + e.getMessage());
       }
    }

    /**
     * Tìm tài khoản theo mã (trả về null nếu không có)
     * Dùng chức năng gửi và rút tiền vì cần đối tượng
     */
    private static BankAccount findAccount(String id){
        for (BankAccount acc : bankManager.getAccounts()){
            if (acc.getAccountId().equalsIgnoreCase(id)){
                return acc;
            }
        }
        return null;
    }

    //=================== CHỨC NĂNG CHÍNH =======================

    // 1. Gửi tiền
    private static void deposit(){
        System.out.print("Nhập số tài khoản: ");
        String id = scanner.nextLine().trim();
        BankAccount acc = findAccount(id);
        if (acc == null) {
            System.out.println("Không tìm thấy tài khoản!");
            return;
        }
        double amount = readDouble("Nhập số tiền cần gửi: ");
        try {
            acc.deposit(amount);
            System.out.printf("Gửi thành công: %.2f VND | Số dư mới: %.2f VND%n", amount, acc.getBalance());
        } catch (InvalidAmountException e){
            System.out.println("Lỗi: " + e.getMessage());
        }

    }

    // 2. Rút tiền
    private static void withdraw(){
        System.out.print("Nhập số tài khoản: ");
        String id = scanner.nextLine();
        BankAccount acc = findAccount(id);
        if (acc == null) {
            System.out.println("Không tìm thấy tài khoản!");
            return;
        }
        double amount = readDouble("Nhập số tiền cần rút: ");
        try {
            acc.withdraw(amount);
            System.out.printf("Rút thành công: %.2f VND | Số dư mới: %.2f VND%n", amount, acc.getBalance());
        } catch (InvalidAmountException | InsufficientBalanceException e){
            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    // 3. Chuyển tiền
    private static void transfer(){
        System.out.print("Nhập sô tài khoản nguồn: ");
        String fromId = scanner.nextLine();
        System.out.print("Nhập số tài khoản đích: ");
        String toId = scanner.nextLine();
        double amount = readDouble("Nhập số tiền cần chuyển: ");
        try {
            bankManager.transfer(fromId, toId, amount);
            System.out.printf("Chuyển thành công %.2f từ %s sang %s\n", amount, fromId, toId);
        } catch (InvalidAmountException | InsufficientBalanceException | AccountNotFoundException e){
            System.out.println("Lỗi: " + e.getMessage());
        }
    }

    // 4. Xem danh sách tài khoản
    private static void displayAccount(){
        bankManager.displayAllAccount();
    }

    // 5. Thêm tài khoản mới
    private static void addNewAccount(){
        System.out.print("Nhập số tài khoản: ");
        String id = scanner.nextLine();
        double amount = readDouble("Nhập số dư ban đầu: ");
        try {
            BankAccount acc = new BankAccount(id, amount);
            bankManager.addAccount(acc);
            System.out.println("Thêm tài khoản thành công!");
        } catch (IllegalArgumentException e){
            System.out.println("Lỗi: " + e.getMessage());
        }
    }
}
