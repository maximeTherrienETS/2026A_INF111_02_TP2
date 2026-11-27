package vue;

import javax.swing.*;
import java.awt.*;

public class AjoutLivreDialogue extends JDialog {
    private String nom;
    private String auteur;
    private String categorie;

    public AjoutLivreDialogue(JFrame parent) {
        super(parent, "Ajouter un livre");
        configurerFenetrePrincipal(parent);
        initialiserComposants(parent);
    }
        private void configurerFenetrePrincipal(JFrame parent) {
            this.setSize(400, 170);
            this.setLocationRelativeTo(parent);
            this.setFont((Config.fonte));
            this.setResizable(false);
        }

        private void initialiserComposants(JFrame parent) {
            JLabel lblNom = new JLabel("Nom");
            JLabel lblAuteur = new JLabel("Auteur");
            JLabel lblCategorie = new JLabel("Categorie");
            JTextField txtNom = new JTextField();
            JTextField txtAuteur = new JTextField();
            JTextField txtCategorie = new JTextField();
            JPanel panel = new JPanel(new GridLayout(3, 2, 5, 15));

            panel.add(lblNom);
            panel.add(txtNom);
            panel.add(lblAuteur);
            panel.add(txtAuteur);
            panel.add(lblCategorie);
            panel.add(txtCategorie);
            add(panel, BorderLayout.CENTER);

            JPanel panelbutton = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            JButton btnAjouter = new JButton("Ajouter");
            JButton btnAnnuler = new JButton("Annuler");

            panelbutton.add(btnAjouter);
            panelbutton.add(btnAnnuler);
            add(panelbutton, BorderLayout.SOUTH);



            setVisible(true);
        }
    }

