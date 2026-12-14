package ma.est.hotelservices.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.time.LocalDate;
import java.util.List;
import ma.est.hotelservices.modele.Chambre;
import ma.est.hotelservices.modele.Demande;
import ma.est.hotelservices.modele.Reservation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ReservationServiceTestIsole {
    @Mock DisponibiliteService mockDispo;
    @Mock NotificationService mockNotif;
    private ReservationService reservationService;

    @BeforeEach
    void prepare() {
        reservationService = new ReservationService(mockDispo, mockNotif);
    }

    @Test
    void reservationReussie_declencheUneNotification() {
        Chambre chambre = new Chambre("CH101", 2);
        Demande demande = demande();
        when(mockDispo.disponible(eq(chambre), eq(demande), anyList())).thenReturn(true);

        Reservation reservation = reservationService.reserver(chambre, demande, "C01");

        assertNotNull(reservation);
        assertEquals(1, reservationService.getReservations().size());
        verify(mockNotif, times(1)).simuler(eq("C01"), contains("confirmée"));
    }

    @Test
    void reservationRefusee_neDeclencheAucuneNotification() {
        Chambre chambre = new Chambre("CH101", 2);
        Demande demande = demande();
        when(mockDispo.disponible(eq(chambre), eq(demande), anyList())).thenReturn(false);

        Reservation resultat = reservationService.reserver(chambre, demande, "C01");

        assertNull(resultat);
        assertTrue(reservationService.getReservations().isEmpty());
        verify(mockNotif, never()).simuler(anyString(), anyString());
    }

    @Test
    void annulationReussie_declencheNotificationAnnulation() {
        Chambre chambre = new Chambre("CH101", 2);
        Demande demande = demande();
        when(mockDispo.disponible(eq(chambre), eq(demande), anyList())).thenReturn(true);
        Reservation reservation = reservationService.reserver(chambre, demande, "C01");

        boolean annulee = reservationService.annuler(reservation.getId(), "C01", false);

        assertTrue(annulee);
        verify(mockNotif, times(2)).simuler(eq("C01"), anyString());
        verify(mockNotif).simuler(eq("C01"), contains("annulée"));
    }

    private Demande demande() {
        return new Demande(LocalDate.of(2027, 6, 8),
                LocalDate.of(2027, 6, 12), 2);
    }
}
