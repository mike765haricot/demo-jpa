package banque.entite;
import jakarta.persistence.*;
import banque.entite.Client;
import java.util.ArrayList;
import java.util.List;
@Entity
@Table(name = "banque")

public class Banque {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String nom;


    @OneToMany(mappedBy = "banque", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Client> clients = new ArrayList<>();


    public Banque() {}


    public Banque(String nom) {
        this.nom = nom;
    }

    public Banque(Long id, String nom, List<Client> clients) {
        this.id = id;
        this.nom = nom;
        this.clients = clients;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public List<Client> getClients() {
        return clients;
    }

    public void setClients(List<Client> clients) {
        this.clients = clients;
    }
    public void addClient(Client client) {
        if (!clients.contains(client)) {
            clients.add(client);
            client.setBanque(this); // lie le client à la banque
        }
    }

    public void removeClient(Client client) {
        clients.remove(client);
        client.setBanque(null);
    }


}
