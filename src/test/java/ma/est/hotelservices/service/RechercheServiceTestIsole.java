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
class RechercheServiceTestIsole {
    @Mock DisponibiliteService mockDispo;
    private final RechercheService service = new RechercheService();

    @Test
    void seuleLaChambreSansConflitEstRetournee() {
        Chambre ch101 = new Chambre("CH101", 2);
        Chambre ch102 = new Chambre("CH102", 4);
        Demande demande = demande(8, 12, 2);
        when(mockDispo.disponible(eq(ch101), eq(demande), anyList())).thenReturn(false);
        when(mockDispo.disponible(eq(ch102), eq(demande), anyList())).thenReturn(true);

        List<Chambre> resultat = service.rechercher(List.of(ch101, ch102), demande, List.of(), mockDispo);

        assertEquals(1, resultat.size());
        assertEquals("CH102", resultat.get(0).getNumero());
        verify(mockDispo, times(1)).disponible(eq(ch101), eq(demande), anyList());
        verify(mockDispo, times(1)).disponible(eq(ch102), eq(demande), anyList());
    }

    @Test
    void aucuneChambreDisponible_verifieAppelsSurToutesLesChambres() {
        List<Chambre> chambres = List.of(new Chambre("CH101", 2),
                new Chambre("CH102", 2), new Chambre("CH103", 2));
        Demande demande = demande(8, 12, 2);
        when(mockDispo.disponible(any(Chambre.class), eq(demande), anyList())).thenReturn(false);

        List<Chambre> resultat = service.rechercher(chambres, demande, List.of(), mockDispo);

        assertTrue(resultat.isEmpty());
        verify(mockDispo, times(3)).disponible(any(Chambre.class), eq(demande), anyList());
    }

    @Test
    void demandeInvalide_neSollicitePasDisponibiliteService() {
        Chambre chambre = new Chambre("CH101", 2);
        Demande invalide = new Demande(LocalDate.of(2027, 6, 15),
                LocalDate.of(2027, 6, 10), 2);

        List<Chambre> resultat = service.rechercher(List.of(chambre), invalide, List.of(), mockDispo);

        assertTrue(resultat.isEmpty());
        verifyNoInteractions(mockDispo);
    }

    private Demande demande(int debut, int fin, int personnes) {
        return new Demande(LocalDate.of(2027, 6, debut),
                LocalDate.of(2027, 6, fin), personnes);
    }
}
