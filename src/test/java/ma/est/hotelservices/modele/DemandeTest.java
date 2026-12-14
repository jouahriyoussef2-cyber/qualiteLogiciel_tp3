   package ma.est.hotelservices.modele;

import static org.junit.jupiter.api.Assertions.assertFalse;

import java.time.LocalDate;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class DemandeTest {

    @Test
    @DisplayName("Une date d'arrivée nulle rend les dates invalides")
    void arriveeNulleDoitRendreDatesInvalides() {
        Demande demande = new Demande(null, LocalDate.of(2027, 6, 10), 2);
        assertFalse(demande.datesValides());
    }

    @Test
    @DisplayName("Une date de départ nulle rend les dates invalides")
    void departNulDoitRendreDatesInvalides() {
        Demande demande = new Demande(LocalDate.of(2027, 6, 8), null, 2);
        assertFalse(demande.datesValides());
    }

    @Test
    @DisplayName("Une arrivée égale au départ rend les dates invalides")
    void arriveeEgaleDepartDoitRendreDatesInvalides() {
        Demande demande = new Demande(LocalDate.of(2027, 6, 10),
                LocalDate.of(2027, 6, 10), 2);
        assertFalse(demande.datesValides());
    }

    @Test
    @DisplayName("Une arrivée après le départ rend les dates invalides")
    void arriveeApresDepartDoitRendreDatesInvalides() {
        Demande demande = new Demande(LocalDate.of(2027, 6, 12),
                LocalDate.of(2027, 6, 10), 2);
        assertFalse(demande.datesValides());
    }
}
