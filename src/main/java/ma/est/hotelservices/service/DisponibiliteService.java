package ma.est.hotelservices.service;

import java.util.List;
import ma.est.hotelservices.modele.Chambre;
import ma.est.hotelservices.modele.Demande;
import ma.est.hotelservices.modele.Reservation;

/** Vérifie si une chambre peut accepter une demande. */
public class DisponibiliteService {

    public boolean disponible(Chambre chambre, Demande demande,
                              List<Reservation> reservations) {
        if (!demandeValide(chambre, demande)) {
            return false;
        }
        return !aUnConflit(chambre, demande, reservations);
    }

    private boolean demandeValide(Chambre chambre, Demande demande) {
        if (chambre == null || demande == null || !demande.datesValides()) {
            return false;
        }
        return capaciteSuffisante(chambre, demande);
    }

    private boolean capaciteSuffisante(Chambre chambre, Demande demande) {
        int personnes = demande.getNombrePersonnes();
        return personnes > 0 && personnes <= chambre.getCapacite();
    }

    private boolean aUnConflit(Chambre chambre, Demande demande,
                               List<Reservation> reservations) {
        if (reservations == null) {
            return false;
        }
        for (Reservation reservation : reservations) {
            if (reservation != null && reservation.estEnConflit(chambre, demande)) {
                return true;
            }
        }
        return false;
    }
}
