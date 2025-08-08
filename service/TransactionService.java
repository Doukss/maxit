package service;
import model.Compte;
import model.Transaction;
import model.TypeTransaction;
import java.util.List;
import java.util.stream.Collectors;

public class TransactionService {
    public void effectuerDepot(Compte compte, double montant) {
        compte.crediter(montant);
        compte.getTransactions().add(new Transaction(montant, TypeTransaction.DEPOT));
    }

    public List<Transaction> filtrerTransactions(List<Transaction> transactions, TypeTransaction type) {
        return transactions.stream()
                .filter(t -> t.toString().contains(type.name()))
                .collect(Collectors.toList());
    }
}
