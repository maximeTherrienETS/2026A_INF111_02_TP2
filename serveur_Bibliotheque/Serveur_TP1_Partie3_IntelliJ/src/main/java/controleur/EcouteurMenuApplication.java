package controleur;

import gestionnaireBibliotheque.GestionnaireBibliotheque;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EcouteurMenuApplication implements ActionListener {
    public static final String ACTION_AJOUTER_LIVRE = "AJOUTER_LIVRE";
    public static final String ACTION_STATISTIQUES = "STATISTIQUES";

    private final GestionnaireBibliotheque gestionnaireBibliotheque;
    private final JFrame fenetre;

    public EcouteurMenuApplication(GestionnaireBibliotheque gestionnaireBibliotheque, JFrame fenetre) {
        this.gestionnaireBibliotheque = gestionnaireBibliotheque;
        this.fenetre = fenetre;
    }

    @Override
    public void actionPerformed(ActionEvent evt) {
        Object source = evt.getSource();
        if (source instanceof JMenuItem) {
            String action = ((JMenuItem) source).getActionCommand();
            if (ACTION_AJOUTER_LIVRE.equals(action)) {
                new ControleurAjoutLivre(gestionnaireBibliotheque, fenetre);
            } else if (ACTION_STATISTIQUES.equals(action)) {
                new ControleurStatistiquesBibliotheque(gestionnaireBibliotheque, fenetre);
            }
        }
    }
}
