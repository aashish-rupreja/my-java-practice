package cls;

import java.util.Objects;
import java.util.Set;
import java.util.HashSet;

class BankAccount {
    private final String accountNumber;
    private int balance;

    public BankAccount(String accountNumber, int balance) throws Exception {
        if (accountNumber == null) {
            throw new Exception("Account number cannot be null");
        }

        if (accountNumber.trim().length() == 0) {
            throw new Exception("Account number cannot be empty");
        }

        this.accountNumber = accountNumber;

        if (balance < 0) {
            throw new Exception("Balance cannot be negative");
        }

        this.balance = balance;
    }

    public void deposit(int amount) throws Exception {
        if (amount <= 0) {
            throw new Exception("Deposit amount must be positive and more than 0");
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
    public static void main(String[] args) {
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


            // TC-01 Compare an account with itself
            System.out.println(first.equals(first));

            // TC-02Compare different objects with the same account number
            System.out.println(first.equals(second));

            // TC-03Compare accounts with different account numbers
            BankAccount third = new BankAccount("ACC003", 2000);
            System.out.println(first.equals(third));

            // TC-04Compare an account with null
            System.out.println(first.equals(null));

            // TC-05Compare an account with a String
            System.out.println(first.equals("ABC"));

            // TC-06Compare hash codes of equal accounts
            System.out.println(first.hashCode() == second.hashCode());

            // TC-07Add two logically equal accounts to a HashSet
            Set<BankAccount> accounts = new HashSet<>();
            accounts.add(first);
            accounts.add(second);
            System.out.println(accounts.size());

            // TC-08Change an account's balance after inserting it into a HashSet, then search for it
            first.deposit(1000);
            System.out.println(accounts.contains(first));

            // TC-09Create an account with a null identifier
            BankAccount nullId = new BankAccount(null, 9000);

            // TC-10Create an account with a blank identifier
            BankAccount blankId = new BankAccount("", 9000);

            System.out.println("ALL TESTS PASSED");

        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        }
    }


}