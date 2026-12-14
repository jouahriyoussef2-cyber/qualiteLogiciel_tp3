package ma.est.hotelservices.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class NotificationServiceTest {
    private NotificationService service;

    @BeforeEach
    void preparer() {
        service = new NotificationService();
    }

    @Test
    @DisplayName("Une notification est enregistrée avec le bon destinataire et message")
    void simulerAjouteUneNotification() {
        service.simuler("C01", "Confirmation R01");

        assertEquals(1, service.getNotifications().size());
        assertEquals("C01", service.getNotifications().get(0).getDestinataire());
        assertEquals("Confirmation R01", service.getNotifications().get(0).getMessage());
    }

    @Test
    @DisplayName("La liste des notifications retournée est non modifiable")
    void listeNotificationsDoitEtreNonModifiable() {
        service.simuler("C01", "Confirmation R01");

        assertThrows(UnsupportedOperationException.class,
                () -> service.getNotifications().clear());
    }
}
