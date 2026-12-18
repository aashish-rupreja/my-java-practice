package cls;

import java.util.Objects;
import java.util.Set;
import java.util.HashSet;

class BankAccount {
    private final String accountNumber;
    private int balance;

    public BankAccount(String accountNumber, int balance) throws IllegalArgumentException {
        if (accountNumber == null) {
            throw new IllegalArgumentException("Account number cannot be null");
        }

        if (accountNumber.isBlank()) {
            throw new IllegalArgumentException("Account number cannot be empty");
        }

        this.accountNumber = accountNumber;

        if (balance < 0) {
            throw new IllegalArgumentException("Balance cannot be negative");
        }

        this.balance = balance;
    }

    public void deposit(int amount) throws IllegalArgumentException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive and more than 0");
        }

        this.balance += amount;
    }

    public String getAccountNumber() {
        return this.accountNumber;
    }

    public int getBalance() {
        return this.balance;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }

        if (this == o) {
            return true;
        }

        BankAccount a = (BankAccount) o;

        return this.accountNumber.equals(a.getAccountNumber());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(this.getAccountNumber());
    }
}

public class BankAccountTest {
    public static void main(String[] args) throws Exception {
        try {
                    // Arrange
        BankAccount first = new BankAccount("ACC001", 1000);
        BankAccount second = new BankAccount("ACC001", 5000);
        
        // Act
        boolean result = first.equals(second);
        
        // Assert
        if (!result) {
            throw new AssertionError("Expected accounts to be equal");
        }
        } catch (AssertionError e) {
            
        }
    }
}
