package entity;

import exception.InsufficientBalanceException;
import exception.InvalidAmountException;

/**
 * Lớp BankAccount biểu diễn một tài khoản ngân hàng với các nghiệp vụ cơ bản
 * Đóng gói (encapsulation): các thuộc tính chỉ truy cập qua getter/setter
 * Ném ngoại lệ khi có lỗi nghiệp vụ, thay vì in trực tiếp (để tách biệt xử lí)
 */

public class BankAccount {
    private String accountId; // mã tài khoản, duy nhất
    private double balance;   // số dư

    // Constructor không tham số
    public BankAccount(){}

    // Constructor đầy đủ tham số
    public BankAccount(String accountId, double balance){
        this.accountId = accountId;
        this.balance = balance;
    }

    // Getter và Setter
    public String getAccountId(){
        return accountId;
    }
    public void setAccountId(String accountId){
        this.accountId = accountId;
    }

    public double getBalance(){
        return balance;
    }
    public void setBalance(double balance){
        this.balance = balance;
    }

    /**
     * Nạp tiền vào tài khoản
     * @param amount số tiền nạp > 0
     * @throws InvalidAmountException nếu amount <= 0
     */
    public void deposit(double amount) throws InvalidAmountException{
        if (amount <= 0) {
            throw new InvalidAmountException("Số tiền gửi phải lớn hơn 0!");
        }
        balance = balance + amount;
    }

    /**
     * Rút tiền khỏi tài khoản
     * @param amount số tiền rút > 0
     * @throws InvalidAmountException nếu amount <= 0
     * @throws InsufficientBalanceException nếu số dư không đủ
     */
    public void withdraw(double amount) throws InvalidAmountException, InsufficientBalanceException{
        if (amount <= 0){
            throw new InvalidAmountException("Số tiền rút phải lớn hơn 0!");
        }
        if (amount > balance) {
            throw new InsufficientBalanceException("Số dư không đủ để rút " + amount + " đồng! | Hiện có: "
            + balance + " đồng");
        }
        balance = balance - amount;
    }



}
