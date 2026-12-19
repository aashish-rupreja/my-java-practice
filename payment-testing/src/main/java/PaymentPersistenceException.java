package cls;

public class PaymentPersistenceException extends RuntimeException {
    public PaymentPersistenceException(String message, Exception e) {super(message, e); }
}