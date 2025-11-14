package org.esaip;

import java.time.LocalDateTime;
import jakarta.persistence.*;
import jakarta.persistence.Table;

import java.io.Serializable;
import java.util.List;

@Entity
@Table (name= "Emprunt")

public class Emprunt implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private String Id;
    @Column(name = "DATE_DEBUT")
    private LocalDateTime Date_Debut;
    @Column(name = "DATE_FIN")
    private LocalDateTime Date_Fin;
    @Column(name = "DELAI")
    private int Delai;

    @ManyToOne
    @JoinColumn(name = "ID_CLIENT")
    private Client client;

    @ManyToMany
    @JoinTable(
           name = "COMPO",
            joinColumns = @JoinColumn(name = "ID_EMP"),
            inverseJoinColumns = @JoinColumn(name = "ID_LIV")
    )
    private List<Livre> livres;



    public Emprunt(String id, LocalDateTime date_Debut, LocalDateTime date_Fin, int delai) {
        Id = id;
        Date_Debut = date_Debut;
        Date_Fin = date_Fin;
        Delai = delai;
    }

    public Emprunt() {

    }

    public String getId() {
        return Id;
    }

    public LocalDateTime getDate_Debut() {
        return Date_Debut;
    }

    public LocalDateTime getDate_Fin() {
        return Date_Fin;
    }

    public int getDelai() {
        return Delai;
    }

    public void setId(String id) {
        Id = id;
    }

    public void setDate_Debut(LocalDateTime date_Debut) {
        Date_Debut = date_Debut;
    }

    public void setDate_Fin(LocalDateTime date_Fin) {
        Date_Fin = date_Fin;
    }

    public void setDelai(int delai) {
        Delai = delai;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public List<Livre> getLivres() {
        return livres;
    }

    public void setLivres(List<Livre> livres) {
        this.livres = livres;
    }

    public Emprunt(String id, LocalDateTime date_Debut, LocalDateTime date_Fin, int delai, Client client, List<Livre> livres) {
        Id = id;
        Date_Debut = date_Debut;
        Date_Fin = date_Fin;
        Delai = delai;
        this.client = client;
        this.livres = livres;
    }

    @Override
    public String toString() {
        return "Emprunt{" +
                "Id='" + Id + '\'' +
                ", Date_Debut=" + Date_Debut +
                ", Date_Fin=" + Date_Fin +
                ", Delai=" + Delai +
                '}';
    }

}
