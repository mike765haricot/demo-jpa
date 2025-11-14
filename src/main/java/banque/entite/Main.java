package banque.entite;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("banque");
        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();


        Banque banque = new Banque("MaBanque");

        // Client
        Client c1 = new Client("Dupont", "Jean");
        Client c2 = new Client("Durand", "Marie");
        //Adresse
        Adresse a1 = new Adresse("10 rue A", "Nantes", "44000", "France");
        c1.setAdresse(a1);


        //Comptes
        LivretA comp1 = new LivretA("FR1234567890", 1500.0, 0.01);
        AssuranceVie assuranceVie = new AssuranceVie("AV456", 12000.0, 0.03, LocalDate.of(2030, 1, 1));

        //relation client - comptes
        c1.addCompte(comp1);
        c1.addCompte(assuranceVie);

        //compte partage
        Compte comptePartage = new LivretA("LAPART", 8000.0, 0.015);
        c1.addCompte(comptePartage);
        c2.addCompte(comptePartage);

        Operation op1 = new Operation(LocalDate.now(), 100.0, "Frais bancaires", comp1);
        comp1.addOperation(op1);
        Virement v1 = new Virement(LocalDate.now(), 200.0, "Loyer", comp1, "Propriétaire");

        comp1.getOperations().add(v1);
        comp1.getOperations().add(op1);



        c1.addCompte(comp1);


        banque.addClient(c1);

        //persistance
        em.persist(c1);
        em.persist(c2);


        em.getTransaction().commit();



        em.close();
        emf.close();

        System.out.println("Données persistées avec succès.");

    }

}
