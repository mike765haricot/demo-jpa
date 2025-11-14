package banque.entite;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;


import java.util.List;

@Entity
@Table(name = "livret_a")
public class LivretA extends Compte {
    private double taux;


    public LivretA() {}


    public LivretA(String numero, double solde, double taux) {
        super(numero, solde);
        this.taux = taux;
    }

    public LivretA(Long id, String numero, double solde, Client client, List<Operation> operations, double taux) {
        super(id, numero, solde, client, operations);
        this.taux = taux;
    }


    public double getTaux() { return taux; }
    public void setTaux(double taux) { this.taux = taux; }

    public LivretA(double taux) {
        this.taux = taux;
    }

    @Override
    public String toString() {
        return "LivretA{" +
                "taux=" + taux +
                '}';
    }
}

