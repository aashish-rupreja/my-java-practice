package cls;

import java.sql.SQLException;

public interface PaymentRepository {
    void save(String paymentId, int amount) throws SQLException;
}