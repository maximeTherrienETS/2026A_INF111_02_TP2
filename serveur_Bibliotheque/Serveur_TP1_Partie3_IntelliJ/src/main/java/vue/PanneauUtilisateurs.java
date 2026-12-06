package vue;

import controleur.EcouteurListeUtilisateurs;
import gestionnaireBibliotheque.GestionnaireBibliotheque;
import gestionnaireBibliotheque.Utilisateur;

import javax.crypto.spec.PSource;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.*;
import java.util.List;

public class PanneauUtilisateurs extends JPanel {
    private final GestionnaireBibliotheque gestionnaireBibliotheque;
    private ComposantTable tableUtilisateurs;
    private Map<Integer, Utilisateur> utilisateurAffiches;
    private Map<Integer, Utilisateur> utilisateursAuthentifie;


    public PanneauUtilisateurs(GestionnaireBibliotheque gestionnaireBibliotheque) {
        this.gestionnaireBibliotheque = gestionnaireBibliotheque;
        this.utilisateurAffiches = gestionnaireBibliotheque.getUtilisateurs();
        this.utilisateursAuthentifie = gestionnaireBibliotheque.getUtilisateursAuthentifies();

        PanneauUtilisateurs panneauUtilisateurs = this;

        Vector<Vector<String>> data = new Vector<>();

        for (Utilisateur utilisateur : utilisateurAffiches.values()) {
            Vector<String> row = new Vector<>();
            row.add(Integer.toString(utilisateur.getId()));
            row.add(utilisateur.getNom());
            row.add(utilisateur.getTypeUtilisateur().toString());
            row.add(this.utilisateursAuthentifie.containsValue(utilisateur) ? "Oui" : "Non");
            data.add(row);
        }

        ComposantTable composantTable = new ComposantTable("Liste des utilisateurs", 380, 500, new String[] {"Id", "Nom", "Type", "Authentifie"});
        composantTable.mettreAJour(data);
        composantTable.enregistrerEcouteur(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                JFrame parent = (JFrame) SwingUtilities.getWindowAncestor(composantTable);
                new EcouteurListeUtilisateurs(panneauUtilisateurs, parent, composantTable.ligneSelectionnee(), gestionnaireBibliotheque);
            }
        });
        this.add(composantTable);

        this.setVisible(true);
    }


}
