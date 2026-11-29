/*package vue;

import gestionnaireBibliotheque.GestionnaireBibliotheque;
import gestionnaireBibliotheque.Utilisateur;

import javax.swing.*;
import java.util.List;
import java.util.Map;

public class PanneauUtilisateurs extends JPanel {
    private final GestionnaireBibliotheque gestionnaireBibliotheque;
    private ComposantTable tableUtilisateurs;
    private List<Utilisateur> utilisateurAffiches;

    public PanneauUtilisateurs(GestionnaireBibliotheque gestionnaireBibliotheque) {
        this.gestionnaireBibliotheque = gestionnaireBibliotheque;

        for (Map.Entry<Integer, Utilisateur> utilisateur : gestionnaireBibliotheque.getUtilisateurs().entrySet()) {
            utilisateurAffiches.add(utilisateur.getValue());
        }

        ComposantTable composantTable = new ComposantTable("Liste des utilisateurs", 50, 100, new String[] {"Id", "Nom", "Type", "Authentifie"});

    }
}*/
