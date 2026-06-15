package exception;

/**
 * Ngoại lệ được ném ra khi số tiền giao dịch không hợp lệ (<=0)
 * Kế thừa Exception -> checked exception, bắt buộc phải xử lí bằng (try - catch hoặc throws)
 */
public class InvalidAmountException extends Exception {
    public InvalidAmountException(String message) {
        super(message);
    }
}
