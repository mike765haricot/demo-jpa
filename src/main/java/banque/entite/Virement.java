package banque.entite;

import jakarta.persistence.Entity;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Virement extends Operation {
    private String beneficiaire;

    public Virement() {

    }

    public Virement(LocalDate date, double montant, String motif, Compte compte, String beneficiaire) {
        super();
        this.beneficiaire = beneficiaire;
    }

    public Virement(Long id, String type, double montant, LocalDateTime dateOp, String motif, Compte compte, String beneficiaire) {
        super(id, type, montant, dateOp, motif, compte);
        this.beneficiaire = beneficiaire;
    }

    public Virement(String type, double montant, String beneficiaire) {
        super(type, montant);
        this.beneficiaire = beneficiaire;
    }

    public Virement(Long id, String type, double montant, LocalDateTime dateOp, Compte compte, String beneficiaire) {
        super(id, type, montant, dateOp, compte);
        this.beneficiaire = beneficiaire;
    }

    public Virement(String beneficiaire) {
        super();
        this.beneficiaire = beneficiaire;
    }

    public String getBeneficiaire() {
        return beneficiaire;
    }

    public void setBeneficiaire(String beneficiaire) {
        this.beneficiaire = beneficiaire;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Virement{");
        sb.append("beneficiaire='").append(beneficiaire).append('\'');
        sb.append('}');
        return sb.toString();
    }
}
