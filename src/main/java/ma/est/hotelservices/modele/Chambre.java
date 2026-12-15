package ma.est.hotelservices.modele;

/** Une chambre identifiée par son numéro et sa capacité. */
public class Chambre {
    private final String numero;
    private final int capacite;

    public Chambre(String numero, int capacite) {
        if (numero == null || numero.isBlank()) {
            throw new IllegalArgumentException("Le numéro de chambre est obligatoire.");
        }
        if (capacite <= 0) {
            throw new IllegalArgumentException("La capacité doit être positive.");
        }
        this.numero = numero;
        this.capacite = capacite;
    }

    public String getNumero() {
        return numero;
    }

    public int getCapacite() {
        return capacite;
    }
}
