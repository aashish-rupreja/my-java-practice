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

        PaymentService ps = new PaymentService(new PaymentRepository() {
            @Override
            public void save(String paymentId, int amount) throws SQLException {
                try {
                    System.out.println("Payment: "+paymentId+" for amt: "+amount+" saved");
                    
                    // simulate SQLException
                    if(paymentId.equals("XXX") && amount == 102) {
                        throw new SQLException("Critical SQL error occured");
                    }

                } catch (SQLException e) {
                    throw new PaymentPersistenceException("Error occured while saving to DB", e);
                }
            }
        });
        
    }
}