package manager;

import entity.BankAccount;
import exception.InvalidAmountException;
import exception.InsufficientBalanceException;
import exception.AccountNotFoundException;
import java.util.ArrayList;
import java.util.List;

/**
 * Lớp quản lí danh sách tài khoản và các nghiệp vụ liên quan đến nhiều tài khoản
 * Dùng ArrayList để lưu trữ động (linh hoạt hơn mảng cố định)
 * Phương thức transfer() cần tương tác giữa cả tài khoản nguồn và đích -> đặt ở đây
 */

public class BankManager {
    private List<BankAccount> accounts; // danh sách tài khoản

    public BankManager(){
        accounts = new ArrayList<>();
    }

    /**
     * Thêm một tài khoản mới vào danh sách, kiểm tra trùng mã
     * @param acc tài khoản cần thêm
     * @throws IllegalArgumentException nếu mã tài khoản đã tồn tại
     */
    public void addAccount(BankAccount acc){
        for (BankAccount a : accounts){
            if (a.getAccountId().equals(acc.getAccountId())){
                throw new IllegalArgumentException("Mã tài khoản đã tồn tại!");
            }
        }
        accounts.add(acc);
    }

    // Phương thức private: tìm tài khoản theo mã, dùng nội bộ
    private BankAccount findAccountById(String id){
        for (BankAccount acc : accounts){
            if (acc.getAccountId().equals(id)){
                return acc;
            }
        }
        return null;
    }

    /**
     * Chuyển tiền từ tài khoản nguồn sang tài khoản đích
     * @param fromId mã tài khoản nguồn
     * @param toId mã tài khoản đích
     * @param amount số tiền chuyển
     * @throws InvalidAmountException nếu amount <= 0
     * @throws InsufficientBalanceException nếu tài khoản nguồn không đủ tiền
     * @throws AccountNotFoundException nếu một trong hai tài khoản không tồn tại
     */
    public void transfer(String fromId, String toId, double amount)
            throws InvalidAmountException, InsufficientBalanceException, AccountNotFoundException{
        if (amount <= 0){
            throw new InvalidAmountException("Số tiền chuyển phải lớn hơn 0!");
        }

        BankAccount fromAcc = findAccountById(fromId);
        BankAccount toAcc = findAccountById(toId);

        if (fromAcc == null){
            throw new AccountNotFoundException("Không tìm thấy tài khoản nguồn: " + fromId);
        }
        if (toAcc == null){
            throw new AccountNotFoundException("Không tìm thấy tài khoản đích: " + toId);
        }

        // Rút tiền từ tài khoản nguồn
        fromAcc.withdraw(amount);
        // Nạp tiền vào tài khoản đích
        toAcc.deposit(amount);
    }

    /**
     * Hiển thị danh sách tất cả tài khoản
     */
    public void displayAllAccount(){
        if (accounts.isEmpty()){
            System.out.println("Chưa có tài khoản nào!");
            return;
        }
        System.out.println("========= DANH SÁCH TÀI KHOẢN ==========");
        for (BankAccount acc : accounts){
            System.out.printf("Số TK: %s | Số dư: %.2f VND%n", acc.getAccountId(), acc.getBalance());
        }
        System.out.println("----------------------------------------");
    }

    // Getter để Main có thể duyệt danh sách nếu cần
    public List<BankAccount> getAccounts(){
        return accounts;
    }

}
