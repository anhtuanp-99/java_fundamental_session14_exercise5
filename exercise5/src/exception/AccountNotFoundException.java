package exception;

/**
 * Ngoại lệ này được ném ra khi tìm kiếm tài khoản theo mã nhưng không tồn tại
 */

public class AccountNotFoundException extends Exception {
    public AccountNotFoundException(String message) {
        super(message);
    }
}
