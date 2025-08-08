package model;
import java.time.LocalDateTime;

public class Transaction {
    private LocalDateTime date;
    private double montant;
    private TypeTransaction type;

    public Transaction(double montant, TypeTransaction type) {
        this.date = LocalDateTime.now();
        this.montant = montant;
        this.type = type;
    }

    public String toString() {
        return date + " - " + type + " : " + montant;
    }
}
