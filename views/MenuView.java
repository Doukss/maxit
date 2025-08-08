package views;

public class MenuView {
    public static void afficherMenu() {
        System.out.println("\n===== MENU MAXIT221 =====");
        System.out.println("1. Créer compte principal");
        System.out.println("2. Ajouter compte secondaire");
        System.out.println("3. Consulter solde compte principal");
        System.out.println("4. Voir 10 dernières transactions");
        System.out.println("5. Changer compte secondaire en principal");
        System.out.println("6. Recherche compte (Service Commercial)");
        System.out.println("7. Voir toutes transactions filtrées");
        System.out.println("8. Faire un dépôt");
        System.out.println("9. Annuler un dépôt");
        System.out.println("0. Quitter");
        System.out.print("➡ Choisissez une option : ");
    }
}
