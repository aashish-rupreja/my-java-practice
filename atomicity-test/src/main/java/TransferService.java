package cls;

class TransferService {

    public void transfer(Account sender, Account receiver, int amount, boolean simulateFailure) {
        if (sender == null || receiver == null) {
            throw new AccountDoesntExistException("Both accounts must be provided");
        }

        if (sender.getAccountNumber() == null || receiver.getAccountNumber() == null) {
            throw new IllegalArgumentException("Both account numbers must be provided");
        }

        if (sender.getAccountNumber().equals(receiver.getAccountNumber())) {
            throw new IllegalTransferException("Self transfer is not allowed");
        }

        if (amount <= 0) {
            throw new IllegalTransferException("Transfer amount must be positive");
        }

        if (sender.getBalance() < amount) {
            throw new InsufficientFundsException("Transfer amount must not exceet available balance");
        }

        try {
            sender.debit(amount);
            if (simulateFailure) {
                throw new RuntimeException("Simulated failure");
            }
            receiver.credit(amount);
        } catch (RuntimeException e) {
            sender.credit(amount);
            throw e;
        }
    }
}