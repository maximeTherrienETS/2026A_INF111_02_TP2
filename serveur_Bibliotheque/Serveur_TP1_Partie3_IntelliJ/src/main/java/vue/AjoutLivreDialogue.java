package vue;

import gestionnaireBibliotheque.Livre;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AjoutLivreDialogue extends JDialog {
    private JTextField txtNom, txtAuteur, txtCategorie;
    private JButton btnAjouter, btnAnnuler;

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
        txtNom = new JTextField();
        txtAuteur = new JTextField();
        txtCategorie = new JTextField();
        JPanel panel = new JPanel(new GridLayout(3, 2, 5, 15));

        panel.add(lblNom);
        panel.add(txtNom);
        panel.add(lblAuteur);
        panel.add(txtAuteur);
        panel.add(lblCategorie);
        panel.add(txtCategorie);
        add(panel, BorderLayout.CENTER);

        JPanel panelbutton = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnAjouter = new JButton("Ajouter");
        btnAnnuler = new JButton("Annuler");

        panelbutton.add(btnAjouter);
        panelbutton.add(btnAnnuler);
        add(panelbutton, BorderLayout.SOUTH);
        btnAnnuler.addActionListener(e -> dispose());
    }

    public String getNom() {
        return txtNom.getText().replace(" ", "_");
    }

    public String getAuteur() {
        return txtAuteur.getText().replace(" ", "_");
    }

    public String getCategorie() {
        return txtCategorie.getText().replace(" ", "_");
    }

    public void addAjoutListener(ActionListener e) {
        btnAjouter.addActionListener(e);
    }
}

