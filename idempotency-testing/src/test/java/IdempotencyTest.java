package cls;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.beans.Transient;

class IdempotencyTest {

    @Test
    void rejectNullPaymentId() {

        // Arrange
        Account account = new Account("A001", 10000);
        PaymentsDb db = new PaymentsDb();
        AccountService service = new AccountService(account, db);

        // Act
        // Assert
        assertThrows(
                IllegalArgumentException.class,
                () -> service.pay(null, 2000));
    }

    @Test
    void rejectEmptyPaymentId() {

        // Arrange
        Account account = new Account("A001", 10000);
        PaymentsDb db = new PaymentsDb();
        AccountService service = new AccountService(account, db);

        // Act
        // Assert
        assertThrows(
                IllegalArgumentException.class,
                () -> service.pay("", 2000));
    }

    @Test
    void rejectBlankPaymentId() {

        // Arrange
        Account account = new Account("A001", 10000);
        PaymentsDb db = new PaymentsDb();
        AccountService service = new AccountService(account, db);

        // Act
        // Assert
        assertThrows(
                IllegalArgumentException.class,
                () -> service.pay("  ", 2000));
    }

    @Test
    void rejectAmountMoreThanBalance() {

        // Arrange
        Account account = new Account("A001", 1000);
        PaymentsDb db = new PaymentsDb();
        AccountService service = new AccountService(account, db);

        // Act
        // Assert
        assertThrows(
                InsufficientFundsException.class,
                () -> service.pay("REQ001", 1001));
    }

    @Test
    void rejectNegativeAmount() {

        // Arrange
        Account account = new Account("A001", 1000);
        PaymentsDb db = new PaymentsDb();
        AccountService service = new AccountService(account, db);

        // Act
        // Assert
        assertThrows(
                IllegalArgumentException.class,
                () -> service.pay("REQ001", -2000));
    }

    @Test
    void debitValidRequest() {

        // Arrange
        Account account = new Account("A001", 10000);
        PaymentsDb db = new PaymentsDb();
        AccountService service = new AccountService(account, db);

        // Act
        service.pay("REQ001", 2000);

        // Assert
        assertTrue(account.getBalance() == 8000);

        PaymentResult result = db.get("REQ001");
        assertEquals(2000, result.amount());
    }

    @Test
    void debitFullAmt() {

        // Arrange
        Account account = new Account("A001", 10000);
        PaymentsDb db = new PaymentsDb();
        AccountService service = new AccountService(account, db);

        // Act
        service.pay("REQ001", 10000);

        // Assert
        assertTrue(account.getBalance() == 0);

        PaymentResult result = db.get("REQ001");
        assertEquals(10000, result.amount());
    }

    @Test
    void returnSameResultIfRetry() {

        // Arrange
        Account account = new Account("A001", 10000);
        PaymentsDb db = new PaymentsDb();
        AccountService service = new AccountService(account, db);

        // Act
        PaymentResult res1 = service.pay("REQ001", 2000);
        PaymentResult res2 = service.pay("REQ001", 2000);

        // Assert
        assertEquals(res1, res2);
        assertTrue(account.getBalance() == 8000);
    }

    @Test
    void rejectConflictingAmtWithSameReqId() {

        // Arrange
        Account account = new Account("A001", 10000);
        PaymentsDb db = new PaymentsDb();
        AccountService service = new AccountService(account, db);

        service.pay("REQ001", 2000);

        assertThrows(
                IllegalArgumentException.class,
                () -> service.pay("REQ001", 3000));
    }

    @Test
    void differentReqIdsAreAllowed() {

        // Arrange
        Account account = new Account("A001", 10000);
        PaymentsDb db = new PaymentsDb();
        AccountService service = new AccountService(account, db);

        // Act
        service.pay("REQ001", 2000);
        service.pay("REQ002", 3000);

        // Assert
        assertTrue(account.getBalance() == 5000);

        PaymentResult result1 = db.get("REQ001");
        assertEquals(2000, result1.amount());

        PaymentResult result2 = db.get("REQ002");
        assertEquals(3000, result2.amount());
    }

    @Test
    void failedRequestsArentStored() {
        
        // Arrange
        Account account = new Account("A001", 10000);
        PaymentsDb db = new PaymentsDb();
        AccountService service = new AccountService(account, db);

        // Act
        // Assert
        assertThrows(
                IllegalArgumentException.class,
                () -> service.pay("", 2000));

        assertEquals(10000, account.getBalance());

        PaymentResult result = db.get("REQ001");
        assertNull(result);
    }
}