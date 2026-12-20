package cls;

public record PaymentResult (
    String reqId,
    int amount,
    String accountNumber
) {

}