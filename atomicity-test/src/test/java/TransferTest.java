package cls;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TransferTest {

    @Test
    void successfulTransfer() {
        Account sender = new Account("ACC001", 10000);
        Account receiver = new Account("ACC002", 5000);
        int totalBalanceBefore = sender.getBalance() + receiver.getBalance();
        TransferService service = new TransferService();

        service.transfer(sender, receiver, 3000, false);

        assertEquals(7000, sender.getBalance());
        assertEquals(8000, receiver.getBalance());
        assertEquals(totalBalanceBefore, sender.getBalance()+receiver.getBalance());
    }

    @Test
    void failWhenSenderAccDoesntExist() {
        Account sender = null;
        Account receiver = new Account("ACC002", 5000);
        TransferService service = new TransferService();

        assertThrows(
            AccountDoesntExistException.class,
            () -> service.transfer(sender, receiver, 3000, false)
        );

        assertEquals(5000, receiver.getBalance());
    }

    @Test
    void failWhenReceiverAccDoesntExist() {
        Account sender = new Account("ACC001", 10000);
        Account receiver = null;
        TransferService service = new TransferService();

        assertThrows(
                AccountDoesntExistException.class,
                () -> service.transfer(sender, receiver, 3000, false));

        assertEquals(10000, sender.getBalance());
    }

    @Test
    void failTransferWithSameAccNum() {
        Account sender = new Account("ACC001", 10000);
        Account receiver = new Account("ACC001", 10000);
        int totalBalanceBefore = sender.getBalance() + receiver.getBalance();
        TransferService service = new TransferService();

        assertThrows(
                IllegalTransferException.class,
                () -> service.transfer(sender, receiver, 3000, false));

        assertEquals(10000, sender.getBalance());
    }

    @Test
    void failTransferWithSameAcc() {
        Account sender = new Account("ACC001", 10000);
        Account receiver = sender;
        int totalBalanceBefore = sender.getBalance() + receiver.getBalance();
        TransferService service = new TransferService();

        assertThrows(
                IllegalTransferException.class,
                () -> service.transfer(sender, receiver, 3000, false));

        assertEquals(10000, sender.getBalance());
    }

    @Test
    void failTransferOfZeroAmount() {
        Account sender = new Account("ACC001", 10000);
        Account receiver = new Account("ACC002", 5000);
        int totalBalanceBefore = sender.getBalance() + receiver.getBalance();
        TransferService service = new TransferService();

        assertThrows(
                IllegalTransferException.class,
                () -> service.transfer(sender, receiver, 0, false));

        assertEquals(10000, sender.getBalance());
    }

    @Test
    void failNegativeAmountTransfer() {
        Account sender = new Account("ACC001", 10000);
        Account receiver = new Account("ACC002", 5000);
        int totalBalanceBefore = sender.getBalance() + receiver.getBalance();
        TransferService service = new TransferService();

        assertThrows(
                IllegalTransferException.class,
                () -> service.transfer(sender, receiver, -3000, false));

        assertEquals(10000, sender.getBalance());
    }

    @Test
    void transferFullAmt() {
        Account sender = new Account("ACC001", 10000);
        Account receiver = new Account("ACC002", 5000);
        int totalBalanceBefore = sender.getBalance() + receiver.getBalance();
        TransferService service = new TransferService();

        service.transfer(sender, receiver, 10000, false);

        assertEquals(0, sender.getBalance());
        assertEquals(15000, receiver.getBalance());
        assertEquals(totalBalanceBefore, sender.getBalance() + receiver.getBalance());
    }

    @Test
    void recoverFailedTransfer() {
        Account sender = new Account("ACC001", 10000);
        Account receiver = new Account("ACC002", 5000);
        int totalBalanceBefore = sender.getBalance() + receiver.getBalance();
        TransferService service = new TransferService();

        assertThrows(
            RuntimeException.class,
            () -> service.transfer(sender, receiver, 3000, true)
        );

        assertEquals(10000, sender.getBalance());
        assertEquals(5000, receiver.getBalance());
        assertEquals(totalBalanceBefore, sender.getBalance() + receiver.getBalance());
    }

    @Test
    void failInsufficientFundsTransfer() {
        Account sender = new Account("ACC001", 10000);
        Account receiver = new Account("ACC002", 5000);
        int totalBalanceBefore = sender.getBalance() + receiver.getBalance();
        TransferService service = new TransferService();

        assertThrows(
                InsufficientFundsException.class,
                () -> service.transfer(sender, receiver, 15000, false)
        );

        assertEquals(10000, sender.getBalance());
        assertEquals(5000, receiver.getBalance());
        assertEquals(totalBalanceBefore, sender.getBalance() + receiver.getBalance());
    }

    @Test
    void failNegativeDebit() {
        Account sender = new Account("ACC001", 10000);
        assertThrows(
                IllegalArgumentException.class,
                () -> sender.debit(-3000)
        );
    }

    @Test
    void failZeroDebit() {
        Account sender = new Account("ACC001", 10000);
        assertThrows(
                IllegalArgumentException.class,
                () -> sender.debit(0)
        );
    }
}