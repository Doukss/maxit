package model;
import java.util.ArrayList;
import java.util.List;

public class Client {
    private String nom;
    private String prenom;
    private String adresse;
    private String telephone;
    private String cni;
   
    private List<Compte> comptes = new ArrayList<>();

    public Client(String nom, String prenom, String adresse, String telephone, String cni) {
        this.nom = nom;
        this.prenom = prenom;
        this.adresse = adresse;
        this.telephone = telephone;
        this.cni = cni;
    
    }

    public void ajouterCompte(Compte compte) {
        comptes.add(compte);
    }

    public List<Compte> getComptes() {
        return comptes;
    }
}
