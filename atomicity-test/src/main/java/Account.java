package cls;

import java.util.Objects;

class Account {

    private final String accountNumber;
    private int balance;

    public Account(String accountNumber, int balance) {
        if(accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("Account number cannot be empty");
        }
        this.accountNumber = accountNumber;

        updateBalanceIfPositive(balance);
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public int getBalance() {
        return balance;
    }

    public void debit(int amount) {
        if(amount <= 0) {
            throw new IllegalArgumentException("Debit amount must be positive");
        }
        if(amount > balance) {
            throw new InsufficientFundsException("Cannot transfer more than available funds");
        }

        balance -= amount;
    }

    public void credit(int amount) {
        if(amount <= 0) {
            throw new IllegalArgumentException("Credit amount must be positive");
        }

        try {
            Math.addExact(balance, amount);
        } catch (ArithmeticException e) {
            throw new IllegalArgumentException("Balance overflow");
        }

        balance += amount;
    }

    private void updateBalanceIfPositive(int balance) {
        if (balance < 0) {
            throw new IllegalArgumentException("Balance must be positive");
        }
        this.balance = balance;
    }

    @Override
    public boolean equals(Object o) {
        if(o == null || getClass() != o.getClass()) {
            return false;
        }

        if(this == o) {
            return true;
        }

        Account a = (Account) o;

        return a.getAccountNumber().equals(accountNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(accountNumber);
    }
}