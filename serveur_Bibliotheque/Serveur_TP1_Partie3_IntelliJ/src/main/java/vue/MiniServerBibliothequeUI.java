package vue;

import controleur.ControleurAjoutLivre;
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
        mApplication.addSeparator();
        mApplication.add(miQuitter);

        mb.add(mApplication);

        this.setJMenuBar(mb);


    }

    public MiniServerBibliothequeUI() {
        model = new GestionnaireBibliotheque();
        configurerFenetrePrincipale();
        initialiserComposants();

        /*String[] colonnes = {"ID", "Nom", "Âge"};

        Object[][] donnees = {
                {1, "Alex", 24},
                {2, "Marie", 22},
                {3, "Thomas", 25}
        };

        DefaultTableModel model =
                new DefaultTableModel(donnees, colonnes);

        JTable table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);

        this.add(scrollPane, BorderLayout.CENTER);
        this.setLocationRelativeTo(null);
        //frame.setVisible(true);*/

        ComposantTable composantTable = new ComposantTable("Liste des utilisateurs", 50, 100, new String[] {"Id", "Nom", "Type", "Authentifie"});
        composantTable.setLocation(0, 5);

        JScrollPane jScrollPane = composantTable.getjScrollPane();
        this.add(jScrollPane, BorderLayout.CENTER);
        this.setLocationRelativeTo(null);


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
    }
}
