package service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RenewalServiceTest {

    @Mock
    private PriceList priceList;

    @Mock
    private EmailSender emailSender;

    @InjectMocks
    private RenewalService renewalService;

    @Test
    void renewsSubscriptionAndSendsReceipt() {

        // Given
        when(priceList.getMonthlyPrice()).thenReturn(200.0);

        // When
        double result = renewalService.renew("user@example.com", 6);

        // Then
        assertEquals(1080.0, result, 1e-9);

        verify(emailSender).send(
                "user@example.com",
                "Subscription price: 1080.0"
        );
    }
}