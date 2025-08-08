import model.*;
import service.*;
import views.MenuView;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static CompteService compteService = new CompteService();
    static TransactionService transactionService = new TransactionService();
    static Client client;

    public static void main(String[] args) {
        int choix;
        do {
            MenuView.afficherMenu();
            choix = Integer.parseInt(sc.nextLine());
            switch (choix) {
                case 1 -> creerComptePrincipal();
                case 2 -> ajouterCompteSecondaire();
                case 3 -> consulterSolde();
                case 4 -> voirDernieresTransactions();
                case 5 -> changerComptePrincipal();
                case 6 -> rechercherCompteServiceCommercial();
                case 7 -> voirToutesTransactionsFiltrees();
                case 8 -> effectuerDepot();
                case 9 -> annulerDepot();
                case 0 -> System.out.println(" Au revoir !");
                default -> System.out.println(" Choix invalide !");
            }
        } while (choix != 0);
    }

    static void creerComptePrincipal() {
        System.out.print("Nom : ");
        String nom = sc.nextLine();
        System.out.print("Prénom : ");
        String prenom = sc.nextLine();
        System.out.print("Adresse : ");
        String adresse = sc.nextLine();
        System.out.print("Téléphone : ");
        String tel = sc.nextLine();
        System.out.print("Numéro CNI : ");
        String cni = sc.nextLine();
    
        System.out.print("Solde initial : ");
        double solde = Double.parseDouble(sc.nextLine());

        client = new Client(nom, prenom, adresse, tel, cni);
        client.ajouterCompte(new Compte(tel, solde, true));

        System.out.println(" Compte principal créé !");
    }

    static void ajouterCompteSecondaire() {
        if (client == null) { System.out.println(" Créez d'abord un compte principal !"); return; }
        System.out.print("Téléphone : ");
        String tel = sc.nextLine();
        System.out.print("Solde initial : ");
        double solde = Double.parseDouble(sc.nextLine());
        client.ajouterCompte(new Compte(tel, solde, false));
        System.out.println(" Compte secondaire ajouté !");
    }

    static void consulterSolde() {
        Compte principal = client.getComptes().stream().filter(Compte::isPrincipal).findFirst().orElse(null);
        System.out.println("💰 Solde compte principal : " + principal.getSolde());
    }

    static void voirDernieresTransactions() {
        Compte principal = client.getComptes().stream().filter(Compte::isPrincipal).findFirst().orElse(null);
        principal.getDernieresTransactions(10).forEach(System.out::println);
    }

    static void changerComptePrincipal() {
        System.out.println(" Liste des comptes :");
        for (int i = 0; i < client.getComptes().size(); i++) {
            System.out.println(i + " - " + client.getComptes().get(i).getNumeroTelephone());
        }
        System.out.print("➡ Choisissez le compte principal : ");
        int index = Integer.parseInt(sc.nextLine());
        compteService.changerComptePrincipal(client, client.getComptes().get(index));
        System.out.println(" Nouveau compte principal défini !");
    }

    static void rechercherCompteServiceCommercial() {
        System.out.print("Téléphone à rechercher : ");
        String tel = sc.nextLine();
        client.getComptes().stream()
                .filter(c -> c.getNumeroTelephone().equals(tel))
                .findFirst()
                .ifPresentOrElse(c -> {
                    System.out.println(" Solde : " + c.getSolde());
                    c.getDernieresTransactions(10).forEach(System.out::println);
                }, () -> System.out.println(" Compte non trouvé."));
    }

    static void voirToutesTransactionsFiltrees() {
        Compte principal = client.getComptes().stream().filter(Compte::isPrincipal).findFirst().orElse(null);
        System.out.print("Filtrer par type (PAIEMENT/DEPOT/RETRAIT) : ");
        String type = sc.nextLine();
        transactionService.filtrerTransactions(principal.getTransactions(), TypeTransaction.valueOf(type))
                .forEach(System.out::println);
    }

    static void effectuerDepot() {
        Compte principal = client.getComptes().stream().filter(Compte::isPrincipal).findFirst().orElse(null);
        System.out.print("Montant dépôt : ");
        double montant = Double.parseDouble(sc.nextLine());
        transactionService.effectuerDepot(principal, montant);
        System.out.println(" Dépôt effectué !");
    }

    static void annulerDepot() {
        Compte principal = client.getComptes().stream().filter(Compte::isPrincipal).findFirst().orElse(null);
        if (principal.getTransactions().isEmpty()) { System.out.println(" Aucune transaction."); return; }
        principal.getTransactions().remove(principal.getTransactions().size() - 1);
        System.out.println(" Dernier dépôt annulé !");
    }
}
