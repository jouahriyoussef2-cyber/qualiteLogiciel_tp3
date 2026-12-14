package ma.est.hotelservices.modele;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class ChambreTest {

    @Test
    void numeroVideDoitEtreRefuse() {
        assertThrows(IllegalArgumentException.class, () -> new Chambre(" ", 2));
    }

    @Test
    void capaciteNonPositiveDoitEtreRefusee() {
        assertThrows(IllegalArgumentException.class, () -> new Chambre("CH101", 0));
        assertThrows(IllegalArgumentException.class, () -> new Chambre("CH101", -1));
    }

    @Test
    void chambreValideConserveSesDonnees() {
        Chambre chambre = new Chambre("CH101", 2);

        assertEquals("CH101", chambre.getNumero());
        assertEquals(2, chambre.getCapacite());
    }
}
