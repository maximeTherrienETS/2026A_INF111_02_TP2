package controleur;

import gestionnaireBibliotheque.GestionnaireBibliotheque;
import gestionnaireBibliotheque.Utilisateur;
import vue.InfosUtilisateurDialogue;
import vue.PanneauUtilisateurs;

import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class EcouteurListeUtilisateurs extends MouseAdapter {
    private final int idUtilisateur;
    private final PanneauUtilisateurs panneauUtilisateurs;
    private final JFrame parent;
    private final GestionnaireBibliotheque gestionnaireBibliotheque;

    public EcouteurListeUtilisateurs(PanneauUtilisateurs panneauUtilisateurs, JFrame parent, int idUtilisateur, GestionnaireBibliotheque gestionnaireBibliotheque) {
        this.gestionnaireBibliotheque = gestionnaireBibliotheque;
        this.idUtilisateur = idUtilisateur;
        this.panneauUtilisateurs = panneauUtilisateurs;
        this.parent = parent;
        ouvrirDialogue();
    }

    private void ouvrirDialogue() {
        InfosUtilisateurDialogue dialogue = new InfosUtilisateurDialogue(parent, idUtilisateur, gestionnaireBibliotheque);
        dialogue.setVisible(true);
    }

}
