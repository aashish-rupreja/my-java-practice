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

        if(balance == Integer.MAX_VALUE || amount == Integer.MAX_VALUE) {
            throw new IllegalArgumentException("Deposit amount cannot be Integer.MAX_VALUE");
        }

        if(Math.addExact(this.balance, amount) < 0) {
            throw new IllegalArgumentException("Deposit amount exceeds maximum balance limit");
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
    public static void main(String[] args) throws Error {
        int failedTests = 0;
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
            System.err.println(e.getMessage());
            failedTests++;
        }


        // TC-01Compare an account with itself
        try {
            // Arrange
            BankAccount first = new BankAccount("ACC001", 1000);
            
            // Act
            boolean result = first.equals(first);
            
            // Assert
            if (!result) {
                throw new AssertionError("Expected accounts to be equal");
            }

            System.out.println("Test case 1 passed: An account is equal to itself.");
        } catch (AssertionError e) {
            System.err.println(e.getMessage());
            failedTests++;
        }

        // TC-02Compare different objects with the same account number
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

            System.out.println("Test case 2 passed: Different objects with the same account number are equal.");
        } catch (AssertionError e) {
            System.err.println(e.getMessage());
            failedTests++;
        }

        // TC-03Compare different objects with different account numbers
        try {
            // Arrange
            BankAccount first = new BankAccount("ACC001", 1000);
            BankAccount second = new BankAccount("ACC002", 5000);
            
            // Act
            boolean result = first.equals(second);
            
            // Assert
            if (result) {
                throw new AssertionError("Expected accounts to be unequal");
            }

            System.out.println("Test case 3 passed: Different objects with different account numbers are unequal.");
        } catch (AssertionError e) {
            System.err.println(e.getMessage());
            failedTests++;
        }

        // TC-04Compare an account with null
        try {
            // Arrange
            BankAccount first = new BankAccount("ACC001", 1000);
            
            // Act
            boolean result = first.equals(null);
            
            // Assert
            if (result) {
                throw new AssertionError("Expected accounts to be unequal");
            }

            System.out.println("Test case 4 passed: An account is not equal to null.");
        } catch (AssertionError e) {
            System.err.println(e.getMessage());
            failedTests++;
        }

        // TC-05Compare an account with a String
        try {
            // Arrange
            BankAccount first = new BankAccount("ACC001", 1000);
            String second = "ACC001";

            // Act
            boolean result = first.equals(second);

            // Assert
            if (result) {
                throw new AssertionError("Expected accounts to be unequal");
            }

            System.out.println("Test case 5 passed: An account is not equal to a String.");
        } catch (AssertionError e) {
            System.err.println(e.getMessage());
            failedTests++;
        }

        // TC-06Compare hash codes of equal accounts
        try {
            // Arrange
            BankAccount first = new BankAccount("ACC001", 1000);
            BankAccount second = new BankAccount("ACC001", 5000);

            // Act
            int hashCodeFirst = first.hashCode();
            int hashCodeSecond = second.hashCode();

            // Assert
            if (hashCodeFirst != hashCodeSecond) {
                throw new AssertionError("Expected hash codes to be equal");
            }

            System.out.println("Test case 6 passed: Hash codes of equal accounts are equal.");
        } catch (AssertionError e) {
            System.err.println(e.getMessage());
            failedTests++;
        }

        // TC-07Add two logically equal accounts to a HashSet
        try {
            // Arrange
            BankAccount first = new BankAccount("ACC001", 1000);
            BankAccount second = new BankAccount("ACC001", 5000);
            Set<BankAccount> accountSet = new HashSet<>();

            // Act
            accountSet.add(first);
            accountSet.add(second);

            // Assert
            if (accountSet.size() != 1) {
                throw new AssertionError("Expected HashSet size to be 1");
            }

            System.out.println("Test case 7 passed: HashSet contains only one instance of logically equal accounts.");
        } catch (AssertionError e) {
            System.err.println(e.getMessage());
            failedTests++;
        }

        // TC-08Change an account's balance after inserting it into a HashSet, then search for it
        try {
            // Arrange
            BankAccount first = new BankAccount("ACC001", 1000);
            Set<BankAccount> accountSet = new HashSet<>();
            accountSet.add(first);

            // Act
            first.deposit(500); // Change the balance of the account

            // Assert
            if (first.getBalance() != 1500) {
                throw new AssertionError("Expected account balance to be 1500");
            }

            // Assert
            if (!accountSet.contains(first)) {
                throw new AssertionError("Expected HashSet to contain the modified account");
            }

            System.out.println("Test case 8 passed: HashSet contains the modified account after changing its balance.");
        } catch (AssertionError e) {
            System.err.println(e.getMessage());
            failedTests++;
        }

        // TC-09Create an account with a null identifier
        try {
            // Arrange & Act
            BankAccount account = new BankAccount(null, 1000);

            // Assert
            throw new AssertionError("Expected IllegalArgumentException for null account number");
        } catch (IllegalArgumentException e) {
            System.out.println("Test case 9 passed: Caught expected IllegalArgumentException for null account number.");
            failedTests++;
        }

        // TC-10Create an account with a blank identifier
        try {
            // Arrange & Act
            BankAccount account = new BankAccount("   ", 1000);

            // Assert
            throw new AssertionError("Expected IllegalArgumentException for blank account number");
        } catch (IllegalArgumentException e) {
            System.out.println("Test case 10 passed: Caught expected IllegalArgumentException for blank account number.");
            failedTests++;
        }

        // TC-11 test for case-sensitive account identifiers
        try {
            // Arrange
            BankAccount first = new BankAccount("ACC001", 1000);
            BankAccount second = new BankAccount("acc001", 5000);

            // Act
            boolean result = first.equals(second);

            // Assert
            if (result) {
                throw new AssertionError("Expected accounts to be unequal due to case-sensitive identifiers");
            }

            System.out.println("Test case 11 passed: Accounts with case-sensitive identifiers are unequal.");
        } catch (AssertionError e) {
            System.err.println(e.getMessage());
            failedTests++;
        }

        // TC-12 test verifying that two different account identifiers can coexist in a HashSet
        try {
            // Arrange
            BankAccount first = new BankAccount("ACC001", 1000);
            BankAccount second = new BankAccount("ACC002", 5000);
            Set<BankAccount> accountSet = new HashSet<>();

            // Act
            accountSet.add(first);
            accountSet.add(second);

            // Assert
            if (accountSet.size() != 2) {
                throw new AssertionError("Expected HashSet size to be 2");
            }

            System.out.println("Test case 12 passed: HashSet contains both accounts with different identifiers.");
        } catch (AssertionError e) {
            System.err.println(e.getMessage());
            failedTests++;
        }

        // TC-13 test to deposit Maximum Integer value into an account and check for overflow
        try {
            // Arrange
            BankAccount account = new BankAccount("ACC001", Integer.MAX_VALUE - 1);
            // Act
            account.deposit(Integer.MAX_VALUE - 1);

            // Assert
            if (account.getBalance() != Integer.MAX_VALUE) {
                throw new AssertionError("Expected balance to be Integer.MAX_VALUE");
            }

            System.out.println("Test case 13 passed: Account balance correctly handles Maximum Integer value.");
        } catch (AssertionError e) {
            System.err.println(e.getMessage());
            failedTests++;
        }

        if (failedTests > 0) {
            throw new Error("Some test cases failed. Total failed tests: " + failedTests);
        } else {
            System.out.println("All test cases passed successfully.");
        }
    }
}
