package vue;

<<<<<<< Updated upstream
import gestionnaireBibliotheque.Emprunt;
import gestionnaireBibliotheque.GestionnaireBibliotheque;
import gestionnaireBibliotheque.Reservation;
import gestionnaireBibliotheque.Utilisateur;
import observer.Observable;
import observer.Observateur;
=======
import gestionnaireBibliotheque.*;
>>>>>>> Stashed changes

import javax.swing.*;
import java.awt.*;
import java.util.Vector;

public class InfosUtilisateurDialogue extends JDialog implements Observateur {
    private final GestionnaireBibliotheque gestionnaireBibliotheque;
    private final int idUtilisateur;
    private ComposantTable grilleEmpruntsEnCours;
    private ComposantTable grilleEmpruntsTermines;
    private ComposantTable grilleReserva;
    private Utilisateur utilisateur;

    public InfosUtilisateurDialogue(JFrame parent, int idUtilisateur, GestionnaireBibliotheque gestionnaireBibliotheque) {
        super(parent, "Information d'utilisateurs");
        this.idUtilisateur = idUtilisateur;
        this.gestionnaireBibliotheque = gestionnaireBibliotheque;
        configurerFenetrePrincipal(parent);
        initialiserComposants(parent);
        gestionnaireBibliotheque.ajouterObservateur(this);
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

        /*Vector<Vector<String>> dataEmprunt = new Vector<>();
        Vector<Vector<String>> dataEmpruntTermines = new Vector<>();
        Vector<Vector<String>> dataReservationTermines = new Vector<>();

        for (Emprunt emprunt : utilisateurChoisi.getEmpruntsEnCours()) {
            Vector<String> row = new Vector<>();
            row.add(Integer.toString(emprunt.getId()));
            row.add(emprunt.getLivre().getTitre());
            row.add(Integer.toString(emprunt.getJourEmprunt()));
            row.add(Integer.toString(emprunt.getJourRetour()));
            row.add(emprunt.getStatut().toString());
            dataEmprunt.add(row);
        }*/

        //this.grilleEmpruntsEnCours.mettreAJour(dataEmprunt);
        jPanelDroite.add(this.grilleEmpruntsEnCours, BorderLayout.EAST);

        this.grilleEmpruntsTermines = new ComposantTable("Emprunts termines", 300, 750, new String[] {"Id", "Livre", "Jour Retour", "Statut"});


        /*for (Emprunt emprunt : utilisateurChoisi.getEmpruntsTermines()) {
            Vector<String> row = new Vector<>();
            row.add(Integer.toString(emprunt.getId()));
            row.add(emprunt.getLivre().getTitre());
            row.add(Integer.toString(emprunt.getJourRetour()));
            row.add(emprunt.getStatut().toString());
            dataEmpruntTermines.add(row);
        }

        this.grilleEmpruntsTermines.mettreAJour(dataEmpruntTermines);*/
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
<<<<<<< Updated upstream

        utilisateur = utilisateurChoisi;
        gestionnaireBibliotheque.ajouterObservateur(this);
        mettreAJour();


=======
>>>>>>> Stashed changes
    }

    private void mettreAJour() {
        Vector<Vector<String>> donneesEnCours = new Vector<>();
        for (Emprunt emprunt : utilisateur.getEmpruntsEnCours()) {
            Vector<String> row = new Vector<>();
            row.add(Integer.toString(emprunt.getId()));
            row.add(emprunt.getLivre().getTitre());
            row.add(Integer.toString(emprunt.getJourEmprunt()));
            row.add(Integer.toString(emprunt.getJourRetourPrevu()));
            row.add(emprunt.getStatut().toString());
            donneesEnCours.add(row);
        }

        Vector<Vector<String>> donneesTermines = new Vector<>();
        for (Emprunt emprunt : utilisateur.getEmpruntsTermines()) {
            Vector<String> row = new Vector<>();
            row.add(Integer.toString(emprunt.getId()));
            row.add(emprunt.getLivre().getTitre());
            row.add(Integer.toString(emprunt.getJourRetour()));
            row.add(emprunt.getStatut().toString());
            donneesTermines.add(row);
        }

        Vector<Vector<String>> donneesReservations = new Vector<>();
        for (Reservation reservation : utilisateur.getReservations()) {
            Vector<String> row = new Vector<>();
            row.add(Integer.toString(reservation.getId()));
            row.add(reservation.getLivre().getTitre());
            row.add(reservation.getStatut().toString());
            donneesReservations.add(row);
        }

        EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                grilleEmpruntsEnCours.mettreAJour(donneesEnCours);
                grilleEmpruntsTermines.mettreAJour(donneesTermines);
                grilleReserva.mettreAJour(donneesReservations);
            }
        });
    }

    @Override
    public void seMettreAJour(Observable observable) {
        if (observable == gestionnaireBibliotheque) {
            mettreAJour();
        }
    }
}
