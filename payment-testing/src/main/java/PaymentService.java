package cls;

import java.sql.SQLException;

public class PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    public void save(String paymentId, int amount) {
        if(paymentId == null || paymentId.isBlank()) {
            throw new InvalidPaymentIdException("Payment ID must be present");
        }

        if(amount <= 0) {
            throw new InvalidAmountException("Amount must be positive");
        }

        try {
            paymentRepository.save(paymentId, amount);
        } catch (SQLException e) {
            throw new PaymentPersistenceException("Error occured while saving payment", e);
        }
    }

    public static void main(String[] args) {
        
    }
}