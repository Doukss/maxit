package service;
import model.Client;
import model.Compte;

public class CompteService {
    public void changerComptePrincipal(Client client, Compte nouveauPrincipal) {
        for (Compte c : client.getComptes()) {
            c.setPrincipal(false);
        }
        nouveauPrincipal.setPrincipal(true);
    }
}
