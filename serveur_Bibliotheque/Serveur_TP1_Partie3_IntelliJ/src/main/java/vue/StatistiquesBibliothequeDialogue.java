package vue;

import javax.swing.*;
import java.awt.*;
import java.util.Vector;

public class StatistiquesBibliothequeDialogue extends JDialog {
    private ComposantTable tableStatistiques;

    public StatistiquesBibliothequeDialogue(JFrame parent, Vector<Vector<String>> donnees) {
        super(parent, "Statistiques de la bibliothèque");
        configurerFenetrePrincipal(parent);
        initialiserComposants(parent, donnees);
    }

    private void configurerFenetrePrincipal(JFrame parent) {
        this.setSize(400, 350);
        this.setLocationRelativeTo(parent);
        this.setFont((Config.fonte));
        this.setResizable(false);
    }

    private void initialiserComposants(JFrame parent, Vector<Vector<String>> donnees) {
        JPanel panel = new JPanel(new BorderLayout());
        ComposantTable table = new ComposantTable("Statistiques", 390,200, new String[]{"Statistique", "Valeur"});
        table.mettreAJour(donnees);
        tableStatistiques = table;
        panel.add(table);
        add(panel, BorderLayout.CENTER);

        JPanel panelbutton = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton btnFermer = new JButton("Fermer");

        panelbutton.add(btnFermer);
        add(panelbutton, BorderLayout.SOUTH);
        btnFermer.addActionListener(e -> dispose());
    }

    public void mettreAJour(Vector<Vector<String>> donnees) {
        EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                tableStatistiques.mettreAJour(donnees);
            }
        });
    }
}
