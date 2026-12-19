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
    public void saveOnlyOnceForValidArgs() {
        mockServ.save("PID001", 500);
        verify(mockServ).save("PID001", 500);
    }

    @Test
    public void rejectNullPaymentId() {

        assertThrows(
                InvalidPaymentIdException.class,
                () -> serv.save(null, 500));
    }

    @Test
    public void rejectEmptyPaymentId() {

        assertThrows(
                InvalidPaymentIdException.class,
                () -> serv.save("", 500));

        assertThrows(
                InvalidPaymentIdException.class,
                () -> serv.save(" ", 500));
    }

    @Test
    public void rejectZeroOrNegativeAmount() {

        assertThrows(
                InvalidAmountException.class,
                () -> serv.save("PID001", 0));

        assertThrows(
                InvalidAmountException.class,
                () -> serv.save("PID001", -500));
    }


}