package cls;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import java.sql.SQLException;

import cls.*;

class PaymentServiceTest {

    PaymentRepository mockRepo = mock(PaymentRepository.class);
    PaymentService mockServ = mock(PaymentService.class);

    PaymentService serv = new PaymentService(mockRepo);

    @Test
    public void saveOnlyOnceForValidArgs() throws SQLException {
        serv.save("PID001", 500);
        verify(mockRepo, times(1)).save("PID001", 500);
    }

    @Test
    public void rejectNullPaymentId() {

        assertThrows(
                InvalidPaymentIdException.class,
                () -> serv.save(null, 500));

        verifyNoInteractions(mockRepo);
    }

    @Test
    public void rejectEmptyPaymentId() {

        assertThrows(
                InvalidPaymentIdException.class,
                () -> serv.save("", 500));

        assertThrows(
                InvalidPaymentIdException.class,
                () -> serv.save(" ", 500));

        verifyNoInteractions(mockRepo);
    }

    @Test
    public void rejectZeroOrNegativeAmount() {

        assertThrows(
                InvalidAmountException.class,
                () -> serv.save("PID001", 0));

        assertThrows(
                InvalidAmountException.class,
                () -> serv.save("PID001", -500));

        verifyNoInteractions(mockRepo);
    }

    @Test
    void shouldTranslateDatabaseException() throws SQLException {
        SQLException ex = new SQLException();

        doThrow(ex)
            .when(mockRepo)
            .save("PID002", 200);

        PaymentPersistenceException pex = assertThrows(
            PaymentPersistenceException.class,
            () -> serv.save("PID002", 200)
        );

        assertSame(ex, pex.getCause());

        verify(mockRepo, times(1)).save("PID002", 200);
    }
}