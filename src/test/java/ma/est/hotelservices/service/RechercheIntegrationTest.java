package ma.est.hotelservices.service;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.List;
import ma.est.hotelservices.modele.Chambre;
import ma.est.hotelservices.modele.Demande;
import ma.est.hotelservices.modele.Reservation;
import org.junit.jupiter.api.Test;

class RechercheIntegrationTest {
    private final DisponibiliteService dispo = new DisponibiliteService();
    private final NotificationService notif = new NotificationService();
    private final ReservationService reservation = new ReservationService(dispo, notif);
    private final RechercheService recherche = new RechercheService();
    private final List<Chambre> catalogue = List.of(new Chambre("CH101", 2),
            new Chambre("CH102", 4), new Chambre("CH103", 2));

    @Test
    void rechercheExclutChambreReservee_etFiltreParCapacite() {
        reservation.reserver(catalogue.get(0), demande(1, 5, 2), "C01");

        List<Chambre> pourDeux = recherche.rechercher(catalogue, demande(2, 4, 2),
                reservation.getReservations(), dispo);
        List<Chambre> pourTrois = recherche.rechercher(catalogue, demande(2, 4, 3),
                reservation.getReservations(), dispo);

        assertEquals(List.of("CH102", "CH103"), numeros(pourDeux));
        assertEquals(List.of("CH102"), numeros(pourTrois));
    }

    @Test
    void annulationReintegreLaChambreDansLaRecherche() {
        Reservation r = reservation.reserver(catalogue.get(0), demande(1, 5, 2), "C01");
        assertNotNull(r);
        assertTrue(reservation.annuler(r.getId(), "C01", false));

        List<Chambre> resultat = recherche.rechercher(catalogue, demande(2, 4, 2),
                reservation.getReservations(), dispo);

        assertEquals(List.of("CH101", "CH102", "CH103"), numeros(resultat));
    }

    private List<String> numeros(List<Chambre> chambres) {
        return chambres.stream().map(Chambre::getNumero).toList();
    }

    private Demande demande(int debut, int fin, int personnes) {
        return new Demande(LocalDate.of(2027, 8, debut),
                LocalDate.of(2027, 8, fin), personnes);
    }
}
