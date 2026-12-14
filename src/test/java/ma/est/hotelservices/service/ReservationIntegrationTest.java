package ma.est.hotelservices.service;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.List;
import ma.est.hotelservices.modele.Chambre;
import ma.est.hotelservices.modele.Demande;
import ma.est.hotelservices.modele.Reservation;
import org.junit.jupiter.api.Test;

class ReservationIntegrationTest {
    @Test
    void conflitEntreDeuxClients_bloqueLaSecondeReservation() {
        DisponibiliteService dispo = new DisponibiliteService();
        NotificationService notif = new NotificationService();
        ReservationService service = new ReservationService(dispo, notif);
        Chambre chambre = new Chambre("CH101", 2);
        Reservation r1 = service.reserver(chambre, demande(10, 15, 2), "C01");
        Reservation r2 = service.reserver(chambre, demande(12, 14, 2), "C02");

        assertNotNull(r1);
        assertNull(r2);
        assertEquals(1, service.getReservations().size());
        assertEquals(1, notif.getNotifications().size());
    }

    @Test
    void annulationLibereLaChambre_pourUnAutreClient() {
        NotificationService notif = new NotificationService();
        ReservationService service = new ReservationService(new DisponibiliteService(), notif);
        Chambre chambre = new Chambre("CH101", 2);
        Reservation r1 = service.reserver(chambre, demande(10, 15, 2), "C01");
        assertNull(service.reserver(chambre, demande(12, 14, 2), "C02"));

        assertTrue(service.annuler(r1.getId(), "C01", false));
        Reservation r2 = service.reserver(chambre, demande(12, 14, 2), "C02");

        assertNotNull(r2);
        assertEquals(2, service.getReservations().size());
        assertTrue(service.getReservations().contains(r2));
        assertEquals(1, service.getReservations().stream()
                .filter(r -> r.getStatut() == ma.est.hotelservices.modele.StatutReservation.CONFIRMEE)
                .count());
        assertEquals(3, notif.getNotifications().size());
    }

    @Test
    void consultationClient_filtreUniquementSesReservations() {
        NotificationService notif = new NotificationService();
        ReservationService service = new ReservationService(new DisponibiliteService(), notif);
        Chambre ch101 = new Chambre("CH101", 2);
        Chambre ch102 = new Chambre("CH102", 2);
        Reservation c01a = service.reserver(ch101, demande(1, 3, 2), "C01");
        Reservation c01b = service.reserver(ch101, demande(5, 7, 2), "C01");
        Reservation c02 = service.reserver(ch102, demande(1, 3, 2), "C02");

        assertSame(c01a, service.consulter(c01a.getId(), "C01", false));
        assertSame(c01b, service.consulter(c01b.getId(), "C01", false));
        assertNull(service.consulter(c02.getId(), "C01", false));
        assertSame(c02, service.consulter(c02.getId(), "C02", false));
        assertEquals(3, service.getReservations().size());
    }

    private Demande demande(int debut, int fin, int personnes) {
        return new Demande(LocalDate.of(2027, 7, debut),
                LocalDate.of(2027, 7, fin), personnes);
    }
}
