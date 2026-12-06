package vue;

import gestionnaireBibliotheque.GestionnaireBibliotheque;
import gestionnaireBibliotheque.Utilisateur;

import javax.swing.*;
import java.awt.*;
import java.util.Vector;

public class InfosUtilisateurDialogue extends JDialog {
    private final GestionnaireBibliotheque gestionnaireBibliotheque;
    private final int idUtilisateur;
    private ComposantTable grilleEmpruntsEnCours;
    private ComposantTable grilleEmpruntsTermines;
    private ComposantTable grilleReserva;

    public InfosUtilisateurDialogue(JFrame parent, int idUtilisateur, GestionnaireBibliotheque gestionnaireBibliotheque) {
        super(parent, "Information d'utilisateurs");
        this.idUtilisateur = idUtilisateur;
        this.gestionnaireBibliotheque = gestionnaireBibliotheque;
        configurerFenetrePrincipal(parent);
        initialiserComposants(parent);
    }

    public void configurerFenetrePrincipal(JFrame parent) {
        this.setSize(1150, 500);
        this.setLocationRelativeTo(parent);
        this.setFont((Config.fonte));
        this.setResizable(false);
    }

    private void initialiserComposants(JFrame parent) {
        int cpt = 0;

        Utilisateur utilisateurChoisi = null;

        for (Utilisateur utilisateur : gestionnaireBibliotheque.getUtilisateurs().values()) {
            if (idUtilisateur == cpt) {
                utilisateurChoisi = utilisateur;
                break;
            }

            cpt++;
        }

        JPanel jPanelGauche = new JPanel(new GridLayout(3, 1, 0, 40));
        jPanelGauche.setVisible(true);

        JLabel jLabelId = new JLabel("Id : " + utilisateurChoisi.getId());
        JLabel jLabelNom = new JLabel("Nom : " + utilisateurChoisi.getNom());
        JLabel jLabelType = new JLabel("Type : " + utilisateurChoisi.getTypeUtilisateur().toString());

        jPanelGauche.add(jLabelId);
        jPanelGauche.add(jLabelNom);
        jPanelGauche.add(jLabelType);

        this.add(jPanelGauche, BorderLayout.WEST);

        JPanel jPanelDroite = new JPanel(new GridLayout(1, 3));
        jPanelDroite.setVisible(true);

        this.grilleEmpruntsEnCours = new ComposantTable("Emprunts en cours", 300, 750, new String[] {"Id", "Livre", "Jour", "Retour", "Statut"});
        jPanelDroite.add(this.grilleEmpruntsEnCours, BorderLayout.EAST);

        this.grilleEmpruntsTermines = new ComposantTable("Emprunts termines", 300, 750, new String[] {"Id", "Livre", "Jour Retour", "Statut"});
        jPanelDroite.add(this.grilleEmpruntsTermines, BorderLayout.CENTER);

        this.grilleReserva = new ComposantTable("Reservations", 300, 750, new String[] {"Id", "Livre", "Statut"});
        jPanelDroite.add(this.grilleReserva, BorderLayout.WEST);

        this.add(jPanelDroite, BorderLayout.EAST);

        JPanel jPanelBottom = new JPanel();
        jPanelBottom.setVisible(true);

        JButton jBoutonAnnuler = new JButton("Fermer");
        jBoutonAnnuler.setVisible(true);
        jPanelBottom.add(jBoutonAnnuler, BorderLayout.CENTER);

        jBoutonAnnuler.addActionListener(e -> dispose());

        this.add(jPanelBottom, BorderLayout.SOUTH);



    }
}
