package vue;

import com.atoudeft.serveur.Serveur;
import controleur.ControleurAjoutLivre;
import controleur.ControleurStatistiquesBibliotheque;
import controleur.EcouteurMenuApplication;
import gestionnaireBibliotheque.GestionnaireBibliotheque;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MiniServerBibliothequeUI extends JFrame implements ActionListener {
    private JMenuItem miQuitter, miAjouterLivre, miAfficherLesStatistiques;
    private PanneauConsole panneauConsole;
    private PanneauUtilisateurs panneauUtilisateurs;
    private PanneauLivres panneauLivres;
    private final GestionnaireBibliotheque model;


    private void configurerFenetrePrincipale() {
        this.setSize(800, 600);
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

        miAjouterLivre.setActionCommand(EcouteurMenuApplication.ACTION_AJOUTER_LIVRE);
        miAfficherLesStatistiques.setActionCommand(EcouteurMenuApplication.ACTION_STATISTIQUES);
        EcouteurMenuApplication ecouteurMenu = new EcouteurMenuApplication(model, this);

        mApplication.add(miAjouterLivre);
        miAjouterLivre.addActionListener(ecouteurMenu);
        mApplication.add(miAfficherLesStatistiques);
        miAfficherLesStatistiques.addActionListener(ecouteurMenu);
        mApplication.addSeparator();
        mApplication.add(miQuitter);
        miQuitter.addActionListener(e -> System.exit(0));

        mb.add(mApplication);

        this.setJMenuBar(mb);


    }

    public MiniServerBibliothequeUI(GestionnaireBibliotheque gestionnaireBibliotheque) {
        model = gestionnaireBibliotheque;
        configurerFenetrePrincipale();
        initialiserComposants();

        JPanel jPanel = new JPanel(new GridLayout(1, 2));
        panneauUtilisateurs = new PanneauUtilisateurs(model);

        jPanel.add(panneauUtilisateurs, BorderLayout.WEST);
        panneauLivres = new PanneauLivres(model);

        jPanel.add(panneauLivres, BorderLayout.EAST);
        this.add(jPanel, BorderLayout.CENTER);


        panneauConsole = new PanneauConsole(model);
        panneauConsole.setPreferredSize(new Dimension(800, 150));
        this.add(panneauConsole, BorderLayout.SOUTH);

        panneauConsole.ajouterMessage("Console du serveur de la bibliotheques");
        panneauConsole.ajouterMessage("En attente des commandes des clients");
    }

    public static void main(String[] args) {
        GestionnaireBibliotheque gestionnaireBibliotheque = new GestionnaireBibliotheque();
        Serveur serveur = new Serveur(com.atoudeft.serveur.Config.PORT_SERVEUR, gestionnaireBibliotheque);
        serveur.demarrer();

        EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new MiniServerBibliothequeUI(gestionnaireBibliotheque).setVisible(true);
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
