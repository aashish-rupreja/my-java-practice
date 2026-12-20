package cls;
import java.util.Map;
import java.util.HashMap;

class PaymentsDb {
    private final Map<String, PaymentResult> db;

    public PaymentsDb() {
        db = new HashMap<String, PaymentResult>();
    }

    public void put(PaymentResult paymentResult) {
        db.put(paymentResult.reqId(), paymentResult);
    }

    public PaymentResult get(String reqId) {
        return db.get(reqId);
    }
}