package ma.est.hotelservices.service;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.List;
import ma.est.hotelservices.modele.Chambre;
import ma.est.hotelservices.modele.Demande;
import ma.est.hotelservices.modele.Reservation;
import org.junit.jupiter.api.Test;

import java.time.Duration;

class HotelServicesSystemTest {
    @Test
    void parcoursCompletClientEtReception() {
        DisponibiliteService dispo = new DisponibiliteService();
        NotificationService notif = new NotificationService();
        RechercheService recherche = new RechercheService();
        ReservationService reservation = new ReservationService(dispo, notif);
        List<Chambre> catalogue = List.of(new Chambre("CH101", 2), new Chambre("CH102", 4));
        Demande sejour = demande(8, 10, 15, 2);

        List<Chambre> dispoAvant = recherche.rechercher(catalogue, sejour,
                reservation.getReservations(), dispo);
        Reservation r1 = reservation.reserver(dispoAvant.get(0), sejour, "C01");
        Reservation r2 = reservation.reserver(catalogue.get(0), sejour, "C02");
        boolean annulee = reservation.annuler(r1.getId(), "REC01", true);
        List<Chambre> dispoApres = recherche.rechercher(catalogue, sejour,
                reservation.getReservations(), dispo);

        assertAll(
                () -> assertEquals(2, dispoAvant.size()),
                () -> assertNotNull(r1),
                () -> assertNull(r2),
                () -> assertTrue(annulee),
                () -> assertEquals(2, dispoApres.size()),
                () -> assertEquals(2, notif.getNotifications().size()));
    }

    @Test
    void parcoursClientAvecErreursMetier_puisReservationAlternative() {
        DisponibiliteService dispo = new DisponibiliteService();
        NotificationService notif = new NotificationService();
        RechercheService recherche = new RechercheService();
        ReservationService reservation = new ReservationService(dispo, notif);
        List<Chambre> catalogue = List.of(new Chambre("CH101", 2), new Chambre("CH102", 4));

        List<Chambre> rechercheInvalide = recherche.rechercher(catalogue,
                demande(9, 15, 10, 4), reservation.getReservations(), dispo);
        List<Chambre> rechercheValide = recherche.rechercher(catalogue,
                demande(9, 10, 14, 4), reservation.getReservations(), dispo);
        Reservation refus = reservation.reserver(catalogue.get(0), demande(9, 10, 14, 4), "C03");
        Reservation acceptee = reservation.reserver(catalogue.get(1), demande(9, 10, 14, 4), "C03");

        assertAll(
                () -> assertTrue(rechercheInvalide.isEmpty()),
                () -> assertEquals(List.of("CH102"), rechercheValide.stream()
                        .map(Chambre::getNumero).toList()),
                () -> assertNull(refus),
                () -> assertNotNull(acceptee),
                () -> assertEquals(1, notif.getNotifications().size()));
    }

    @Test
    void performanceRechercheCatalogueVolumineux_moinsDe100ms() {
        DisponibiliteService dispo = new DisponibiliteService();
        NotificationService notif = new NotificationService();
        ReservationService reservation = new ReservationService(dispo, notif);
        RechercheService recherche = new RechercheService();
        java.util.ArrayList<Chambre> catalogue = new java.util.ArrayList<>();
        for (int i = 1; i <= 500; i++) {
            catalogue.add(new Chambre(String.format("CH%03d", i), 2));
        }
        Demande sejour = demande(10, 1, 5, 2);
        for (int i = 0; i < 200; i++) {
            assertNotNull(reservation.reserver(catalogue.get(i), sejour, "C" + i));
        }

        List<Chambre> resultat = assertTimeout(Duration.ofMillis(100), () ->
                recherche.rechercher(catalogue, sejour, reservation.getReservations(), dispo));

        assertEquals(300, resultat.size());
    }

    private Demande demande(int mois, int debut, int fin, int personnes) {
        return new Demande(LocalDate.of(2027, mois, debut),
                LocalDate.of(2027, mois, fin), personnes);
    }
}
