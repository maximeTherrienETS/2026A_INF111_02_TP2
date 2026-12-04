package vue;

import gestionnaireBibliotheque.GestionnaireBibliotheque;

import javax.swing.*;

public class PanneauLivres extends JPanel {
    private final GestionnaireBibliotheque gestionnaireBibliotheque;
    private ComposantTable tableLivres;

    public PanneauLivres(GestionnaireBibliotheque gestionnaireBibliotheque) {
        this.gestionnaireBibliotheque = gestionnaireBibliotheque;

        ComposantTable composantTable = new ComposantTable("Liste des livres", 380, 500, new String[]{"Id", "Titre", "Auteur", "Categorie", "Statut"});
        this.add(composantTable);

        this.setVisible(true);
    }
}

