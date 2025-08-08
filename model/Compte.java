package model;
import java.util.ArrayList;
import java.util.List;

public class Compte {
    private String numeroTelephone;
    private double solde;
    private boolean principal;
    private List<Transaction> transactions = new ArrayList<>();

    public Compte(String numeroTelephone, double solde, boolean principal) {
        this.numeroTelephone = numeroTelephone;
        this.solde = solde;
        this.principal = principal;
    }

    public String getNumeroTelephone() { return numeroTelephone; }
    public double getSolde() { return solde; }
    public boolean isPrincipal() { return principal; }
    public List<Transaction> getTransactions() { return transactions; }
    public void setPrincipal(boolean principal) { this.principal = principal; }

    public void crediter(double montant) { solde += montant; }
    public void debiter(double montant) { solde -= montant; }

    public List<Transaction> getDernieresTransactions(int n) {
        int start = Math.max(0, transactions.size() - n);
        return transactions.subList(start, transactions.size());
    }
}
