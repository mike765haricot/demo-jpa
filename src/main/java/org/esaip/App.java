package org.esaip;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class App {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("demo");
        EntityManager em = emf.createEntityManager();
        System.out.println("JPA EMF :" +em.getClass().getName());


        // EXTRAIRE UN LIVRE EN FONCTION DE SON IDENTIFIANT

        em.getTransaction().begin();
        Livre livre = em.find(Livre.class, 1);
        if (livre != null) {
            System.out.println("Livre trouvé : " + livre.getTitre() + " par " + livre.getAuteur());
        }
        em.getTransaction().commit();


        //INSERER UN NOUVEAU LIVRE

        em.getTransaction().begin();
        Livre nouveaulivre = new Livre("Sangoku" ,"Akira");
        em.persist(nouveaulivre);
        em.getTransaction().commit();


        //MODIFIER LE TITRE DU LIVRE DONT L'IDENTIFIANT EST 5 QUI POSSEDE UNE ERREUR
        em.getTransaction().begin();
        Livre livreModif5 = em.find(Livre.class, 5);
        if (livreModif5 != null) {
            livreModif5.setTitre("Du plaisir dans la cuisine");
            em.merge(livreModif5);
        }
        em.getTransaction().commit();


        //SUPPRESSION D'UN LIVRE DE MON CHOIX
        em.getTransaction().begin();
        Livre livreASupprimer = em.find(Livre.class, 4);
        if (livreASupprimer != null) {
            em.remove(livreASupprimer);
            System.out.println("Livre supprimé : " + livreASupprimer);
        }
        em.getTransaction().commit();

        //EXTRAIRE DE LA BASE UN LIVRE EN FONCTION DE SON TITRE

        em.getTransaction().begin();
        Livre livreT = em.find(Livre.class, 2);
        if (livre != null) {
            System.out.println("Livre trouvé : " + livre.getTitre());
        }
        em.getTransaction().commit();


        //EXTRAIRE DE LA BASE UN LIVRE EN FONCTION DE SON AUTEUR
        em.getTransaction().begin();
        Livre livreA = em.find(Livre.class, 3);
        if (livre != null) {
            System.out.println("Livre trouvé avec pour auteur : "  + livre.getAuteur());
        }
        em.getTransaction().commit();


        //Emprunt livres

        em.getTransaction().begin();
        Emprunt emprunt = em.find(Emprunt.class, 1);
        System.out.println("Emprunt n°" + emprunt.getId());
        for (Livre l : emprunt.getLivres()) {
            System.out.println(" - Livre : " + l.getTitre() + " (" + l.getAuteur() + ")");
        }
        em.getTransaction().commit();

        em.close();
        emf.close();







    }
}
