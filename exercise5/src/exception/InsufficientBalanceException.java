package exception;

/**
 * Ngoại lệ này được ném ra khi tài khoản không đủ số dư để thực hiện rút / chuyển tiền
 */
public class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}
