package controleur;

import gestionnaireBibliotheque.GestionnaireBibliotheque;
import gestionnaireBibliotheque.Livre;
import vue.AjoutLivreDialogue;

import javax.swing.*;

public class ControleurAjoutLivre {
    private final GestionnaireBibliotheque model;
    private final JFrame parent;
    public ControleurAjoutLivre(GestionnaireBibliotheque model, JFrame parent) {
        this.model = model;
        this.parent = parent;
        ouvrirDialogue();
    }

    private void ouvrirDialogue() {
        AjoutLivreDialogue dialogue  = new AjoutLivreDialogue(parent);
        dialogue.addAjoutListener(e -> {
            if(dialogue.getNom().isEmpty() || dialogue.getAuteur().isEmpty() || dialogue.getCategorie().isEmpty()) {
                JOptionPane.showMessageDialog(dialogue, "Veuillez remplir le titre, l'auteur et la catégorie.", "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }
            model.ajouterLivre(new Livre(dialogue.getNom(), dialogue.getAuteur(), dialogue.getCategorie()));
            JOptionPane.showMessageDialog(dialogue, "Le livre a été ajouté avec succès.", "Succès", JOptionPane.INFORMATION_MESSAGE);
            dialogue.dispose();
        });
        dialogue.setVisible(true);
    }
}
