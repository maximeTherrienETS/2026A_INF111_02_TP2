package controleur;

import gestionnaireBibliotheque.*;
import observer.Observable;
import observer.Observateur;
import vue.StatistiquesBibliothequeDialogue;

import javax.swing.*;
import java.util.Map;
import java.util.Vector;

public class ControleurStatistiquesBibliotheque implements Observateur {
    private final GestionnaireBibliotheque model;
    private final JFrame parent;
    private final StatistiquesBibliothequeDialogue dialogue;

    public ControleurStatistiquesBibliotheque(GestionnaireBibliotheque model, JFrame parent){
        this.model = model;
        this.parent = parent;
        dialogue = new StatistiquesBibliothequeDialogue(parent, getDonnees(model));
        model.ajouterObservateur(this);
        ouvrirDialogue();
    }

    private void ouvrirDialogue(){
        dialogue.setVisible(true);
    }

    public Vector<Vector<String>> getDonnees(GestionnaireBibliotheque model){
        Vector<Vector<String>> data = new Vector<>();
        Vector<String> row = new Vector<>();
        ListeLivres livres = model.getLivres();
        int livredispo = 0, livreemprunte = 0,livrereserve, empruntencours = 0, emprunttermine = 0, reservation;

        for(Livre l : livres){
            if(l.getStatut() == StatutLivre.DISPONIBLE)
                livredispo++;
            if(l.getStatut() == StatutLivre.EMPRUNTE)
                livreemprunte++;
        }
        livrereserve = livres.taille() - livredispo - livreemprunte;

        for(Utilisateur u : model.getUtilisateurs().values()){
            empruntencours += u.getEmpruntsEnCours().taille();
            emprunttermine += u.getEmpruntsTermines().taille();
        }


        row.add("Total Livres");
        row.add(Integer.toString(livres.taille()));
        data.add(row);
        row = new Vector<>();
        row.add("Livres disponibles");
        row.add(Integer.toString(livredispo));
        data.add(row);
        row = new Vector<>();
        row.add("Livres empruntes");
        row.add(Integer.toString(livreemprunte));
        data.add(row);
        row = new Vector<>();
        row.add("Livres reserves");
        row.add(Integer.toString(livrereserve));
        data.add(row);
        row = new Vector<>();
        row.add("Utilisateurs inscrits");
        row.add(Integer.toString(model.getUtilisateurs().size()));
        data.add(row);
        row = new Vector<>();
        row.add("Utilisateurs authentifies");
        row.add(Integer.toString(model.getUtilisateursAuthentifies().size()));
        data.add(row);
        row = new Vector<>();
        row.add("Emprunts en cours");
        row.add(Integer.toString(empruntencours));
        data.add(row);
        row = new Vector<>();
        row.add("Emprunts terminés");
        row.add(Integer.toString(emprunttermine));
        data.add(row);
        row = new Vector<>();
        row.add("Réservations en attente");
        row.add(Integer.toString(model.getReservationsEnAttente().taille()));
        data.add(row);

        return data;
    }

    @Override
    public void seMettreAJour(Observable observable) {
        dialogue.mettreAJour(getDonnees((GestionnaireBibliotheque)observable));
    }
}
