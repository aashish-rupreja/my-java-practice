package cls;

class AccountService {
    private final Account account;
    private final PaymentsDb db;

    public AccountService(Account account, PaymentsDb db) {
        this.account = account;
        this.db = db;
    }

    public PaymentResult pay(String requestId, int amount) throws IllegalArgumentException, InsufficientFundsException {
        if (requestId == null || requestId.isBlank()) {
            throw new IllegalArgumentException("Request ID cannot be empty");
        }

        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        PaymentResult checkPrev = db.get(requestId);

        if (checkPrev == null) {
            if (amount > account.getBalance()) {
                throw new InsufficientFundsException("This account doesn't have sufficient funds");
            }

            account.setBalance(account.getBalance() - amount);
            PaymentResult result = new PaymentResult(
                    requestId, amount, account.getAccountNumber());

            db.put(result);
            return result;
        }

        if (checkPrev.amount() != amount) {
            throw new IllegalArgumentException("Same request with conflicting amounts not allowed");
        }

        return checkPrev;
    }
}