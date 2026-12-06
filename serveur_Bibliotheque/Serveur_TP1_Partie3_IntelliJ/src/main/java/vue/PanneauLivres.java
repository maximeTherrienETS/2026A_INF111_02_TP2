package vue;

import gestionnaireBibliotheque.GestionnaireBibliotheque;
import gestionnaireBibliotheque.ListeLivres;
import gestionnaireBibliotheque.Livre;
import observer.Observable;
import observer.Observateur;

import javax.swing.*;
import java.awt.*;
import java.util.Vector;

public class PanneauLivres extends JPanel implements Observateur {
    private final GestionnaireBibliotheque gestionnaireBibliotheque;
    private ComposantTable tableLivres;

    public PanneauLivres(GestionnaireBibliotheque gestionnaireBibliotheque) {
        this.gestionnaireBibliotheque = gestionnaireBibliotheque;
        Vector<Vector<String>> data = new Vector<>();

        for (Livre livre : this.gestionnaireBibliotheque.getLivres()) {
            Vector<String> row = new Vector<>();
            row.add(Integer.toString(livre.getId()));
            row.add(livre.getTitre());
            row.add(livre.getAuteur());
            row.add(livre.getCategorie());
            row.add(livre.getStatut().toString());
            data.add(row);
        }

        ComposantTable composantTable = new ComposantTable("Liste des livres", 380, 500, new String[]{"Id", "Titre", "Auteur", "Categorie", "Statut"});
        composantTable.mettreAJour(data);
        this.add(composantTable);
        tableLivres = composantTable;
        gestionnaireBibliotheque.ajouterObservateur(this);

        this.setVisible(true);
    }

    @Override
    public void seMettreAJour(Observable observable) {
        if (observable == gestionnaireBibliotheque) {
            Vector<Vector<String>> data = new Vector<>();

            for (Livre livre : this.gestionnaireBibliotheque.getLivres()) {
                Vector<String> row = new Vector<>();
                row.add(Integer.toString(livre.getId()));
                row.add(livre.getTitre());
                row.add(livre.getAuteur());
                row.add(livre.getCategorie());
                row.add(livre.getStatut().toString());
                data.add(row);
            }

            EventQueue.invokeLater(new Runnable() {
                @Override
                public void run() {
                    tableLivres.mettreAJour(data);
                }
            });
        }
    }
}

