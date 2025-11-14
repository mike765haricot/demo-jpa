package banque.entite;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
@Entity
@Table(name = "compte")
@Inheritance(strategy = InheritanceType.JOINED)
public class Compte {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String numero;
    private double solde;


    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;


    @OneToMany(mappedBy = "compte", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Operation> operations = new ArrayList<>();


    public Compte() {}


    public Compte(String numero, double solde) {
        this.numero = numero;
        this.solde = solde;
    }

    public Compte(Long id, String numero, double solde, Client client, List<Operation> operations) {
        this.id = id;
        this.numero = numero;
        this.solde = solde;
        this.client = client;
        this.operations = operations;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public double getSolde() {
        return solde;
    }

    public void setSolde(double solde) {
        this.solde = solde;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public List<Operation> getOperations() {
        return operations;
    }

    public void setOperations(List<Operation> operations) {
        this.operations = operations;
    }

    @Override
    public String toString() {
        return "Compte{" +
                "id=" + id +
                ", numero='" + numero + '\'' +
                ", solde=" + solde +
                ", client=" + client +
                ", operations=" + operations +
                '}';
    }
    public void addOperation(Operation operation) {
        if (!operations.contains(operation)) {
            operations.add(operation);
            operation.setCompte(this); // lie l’opération au compte
        }
    }

    public void removeOperation(Operation operation) {
        operations.remove(operation);
        operation.setCompte(null);
    }


}
