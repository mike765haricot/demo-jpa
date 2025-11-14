package banque.entite;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "operation")
public class Operation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String type; // "DEBIT" / "CREDIT"
    private double montant;
    private LocalDateTime dateOp;
    private String motif;


    @ManyToOne
    @JoinColumn(name = "compte_id")
    private Compte compte;


    public Operation() {
    }

    public Operation(Long id, String type, double montant, LocalDateTime dateOp, String motif, Compte compte) {
        this.id = id;
        this.type = type;
        this.montant = montant;
        this.dateOp = dateOp;
        this.motif = motif;
        this.compte = compte;
    }

    public Operation(String type, double montant) {
        this.type = type;
        this.montant = montant;
        this.dateOp = LocalDateTime.now();

    }

    public Operation(LocalDate now, double v, String fraisBancaires, LivretA comp1) {
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Operation{");
        sb.append("id=").append(id);
        sb.append(", type='").append(type).append('\'');
        sb.append(", montant=").append(montant);
        sb.append(", dateOp=").append(dateOp);
        sb.append(", motif='").append(motif).append('\'');
        sb.append(", compte=").append(compte);
        sb.append('}');
        return sb.toString();
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }

    public Operation(Long id, String type, double montant, LocalDateTime dateOp, Compte compte) {
        this.id = id;
        this.type = type;
        this.montant = montant;
        this.dateOp = dateOp;
        this.compte = compte;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getMontant() {
        return montant;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    public LocalDateTime getDateOp() {
        return dateOp;
    }

    public void setDateOp(LocalDateTime dateOp) {
        this.dateOp = dateOp;
    }

    public Compte getCompte() {
        return compte;
    }

    public void setCompte(Compte compte) {
        this.compte = compte;
    }

}
