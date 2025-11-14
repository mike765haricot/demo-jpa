package banque.entite;

import jakarta.persistence.Entity;
import java.time.LocalDate;
import java.util.List;

@Entity
public class AssuranceVie extends Compte {
    private double taux;
    private LocalDate dateFin;

    public AssuranceVie() {}

    public AssuranceVie(String numero, double solde, double taux, LocalDate dateFin) {
        super(numero, solde);
        this.taux = taux;
        this.dateFin = dateFin;
    }

    public AssuranceVie(Long id, String numero, double solde, Client client, List<Operation> operations, double taux, LocalDate dateFin) {
        super(id, numero, solde, client, operations);
        this.taux = taux;
        this.dateFin = dateFin;
    }

    public AssuranceVie(double taux) {
        this.taux = taux;
    }

    public AssuranceVie(double taux, LocalDate dateFin) {
        this.taux = taux;
        this.dateFin = dateFin;
    }

    public double getTaux() {
        return taux;
    }

    public void setTaux(double taux) {
        this.taux = taux;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("AssuranceVie{");
        sb.append("taux=").append(taux);
        sb.append(", dateFin=").append(dateFin);
        sb.append('}');
        return sb.toString();
    }
}
