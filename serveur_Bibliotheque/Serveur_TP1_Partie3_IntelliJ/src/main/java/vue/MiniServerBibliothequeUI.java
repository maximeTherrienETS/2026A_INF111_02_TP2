package vue;

import javax.swing.*;
import java.awt.*;

public class MiniServerBibliothequeUI extends JFrame {
    private JMenuItem miQuitter, miAjouterLivre, miAfficherLesStatistiques;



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
        mApplication.add(miAfficherLesStatistiques);
        mApplication.addSeparator();
        mApplication.add(miQuitter);

        mb.add(mApplication);

        this.setJMenuBar(mb);


    }

    public MiniServerBibliothequeUI() {
        configurerFenetrePrincipale();
        initialiserComposants();

        ComposantTable composantTable = new ComposantTable("Yolo", 50, 10, new String[]{"saefwe", "awffefae"});

        this.getContentPane().add(composantTable);
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new MiniServerBibliothequeUI().setVisible(true);
            }
        });
    }
}
