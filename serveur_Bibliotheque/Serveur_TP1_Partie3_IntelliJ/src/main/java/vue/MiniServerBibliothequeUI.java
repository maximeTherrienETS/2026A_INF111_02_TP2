package vue;

import controleur.ControleurAjoutLivre;
import controleur.ControleurStatistiquesBibliotheque;
import gestionnaireBibliotheque.GestionnaireBibliotheque;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MiniServerBibliothequeUI extends JFrame implements ActionListener {
    private JMenuItem miQuitter, miAjouterLivre, miAfficherLesStatistiques;
    private PanneauConsole panneauConsole;
    private final GestionnaireBibliotheque model;


    private void configurerFenetrePrincipale() {
        this.setSize(800, 500);
        this.setLocation(100, 100);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setTitle("Gestionnaire de bibliothèque");
    }

    private void initialiserComposants() {
        JMenuBar mb = new JMenuBar();
        JMenu mApplication = new JMenu("Application");

        miAjouterLivre = new JMenuItem("Ajouter un livre");
        miAfficherLesStatistiques = new JMenuItem("Afficher les statistiques");
        miQuitter = new JMenuItem("Quitter l'application");

        mApplication.add(miAjouterLivre);
        miAjouterLivre.addActionListener(this);
        mApplication.add(miAfficherLesStatistiques);
        miAfficherLesStatistiques.addActionListener(this);
        mApplication.addSeparator();
        mApplication.add(miQuitter);
        miQuitter.addActionListener(e -> System.exit(0));

        mb.add(mApplication);

        this.setJMenuBar(mb);


    }

    public MiniServerBibliothequeUI() {
        model = new GestionnaireBibliotheque();
        configurerFenetrePrincipale();
        initialiserComposants();

        JPanel jPanel = new JPanel(new GridLayout(1, 2));
        PanneauUtilisateurs panneauUtilisateurs = new PanneauUtilisateurs(model);

        jPanel.add(panneauUtilisateurs, BorderLayout.WEST);
        PanneauLivres panneauLivres = new PanneauLivres(model);

        jPanel.add(panneauLivres, BorderLayout.EAST);
        this.add(jPanel, BorderLayout.CENTER);


        panneauConsole = new PanneauConsole(null);
        panneauConsole.setPreferredSize(new Dimension(800, 150));
        this.add(panneauConsole, BorderLayout.SOUTH);

        panneauConsole.ajouterMessage("Console du serveur de la bibliotheques");
        panneauConsole.ajouterMessage("En attente des commandes des clients");
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new MiniServerBibliothequeUI().setVisible(true);
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource() == miAjouterLivre){
            new ControleurAjoutLivre(model, this);
        }
        if(e.getSource() == miAfficherLesStatistiques){
            new ControleurStatistiquesBibliotheque(model, this);
        }
    }
}
