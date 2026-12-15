package ma.est.hotelservices.service;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.List;
import ma.est.hotelservices.modele.Chambre;
import ma.est.hotelservices.modele.Demande;
import ma.est.hotelservices.modele.Reservation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class DisponibiliteServiceTest {
    private DisponibiliteService service;
    private Chambre chambre;

    @BeforeEach
    void preparer() {
        service = new DisponibiliteService();
        chambre = new Chambre("CH101", 2);
    }

    @Test
    void chambreNulleDoitEtreRefusee() {
        assertFalse(service.disponible(null, demande(8, 12, 2), List.of()));
    }

    @Test
    void demandeNulleDoitEtreRefusee() {
        assertFalse(service.disponible(chambre, null, List.of()));
    }

    @Test
    void listeVideDoitRendreLaChambreDisponible() {
        assertTrue(service.disponible(chambre, demande(8, 12, 2), List.of()));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, -1, 3})
    void capaciteInvalideDoitEtreRefusee(int nbPersonnes) {
        assertFalse(service.disponible(chambre, demande(8, 12, nbPersonnes), List.of()));
    }

    @Test
    void datesInvalidesDoiventEtreRefusees() {
        assertFalse(service.disponible(chambre, demande(10, 10, 2), List.of()));
        assertFalse(service.disponible(chambre, demande(12, 10, 2), List.of()));

        Demande arriveeNulle = new Demande(null, LocalDate.of(2027, 6, 10), 2);
        Demande departNul = new Demande(LocalDate.of(2027, 6, 8), null, 2);

        assertFalse(service.disponible(chambre, arriveeNulle, List.of()));
        assertFalse(service.disponible(chambre, departNul, List.of()));
    }

    
    @ParameterizedTest
    @CsvSource({
        "2, 5, true",
        "10, 12, true",
        "8, 12, false",
        "4, 11, false"
    })
    void bornesDeSejourDoiventEtreRespectees(
            int jourArrivee, int jourDepart, boolean attendu) {
        Reservation reservation = reservation(5, 10);

        assertTrue(service.disponible(chambre,
                demande(jourArrivee, jourDepart, 2), List.of(reservation)) == attendu);
    }

    @Test
    void listeReservationsNulleDoitEtreAcceptee() {
        assertTrue(service.disponible(chambre, demande(8, 12, 2), null));
    }

    @Test
    void reservationNulleDansLaListeNeDoitPasFaireEchouerLeCalcul() {
        assertTrue(service.disponible(chambre, demande(8, 12, 2),
                java.util.Arrays.asList((Reservation) null)));
    }

    private Demande demande(int jourArrivee, int jourDepart, int personnes) {
        return new Demande(LocalDate.of(2027, 6, jourArrivee),
                LocalDate.of(2027, 6, jourDepart), personnes);
    }

    private Reservation reservation(int jourArrivee, int jourDepart) {
        return new Reservation("R01", "C01", "CH101",
                LocalDate.of(2027, 6, jourArrivee),
                LocalDate.of(2027, 6, jourDepart));
    }
}
