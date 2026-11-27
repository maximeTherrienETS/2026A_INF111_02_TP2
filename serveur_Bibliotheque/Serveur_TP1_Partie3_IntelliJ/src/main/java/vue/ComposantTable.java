package vue;

import gestionnaireBibliotheque.GestionnaireBibliotheque;
import gestionnaireBibliotheque.Utilisateur;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import java.awt.*;
import java.util.Map;
import java.util.Vector;

public class ComposantTable extends JPanel {
    private JTable table;
    private String[] nomsColonnes;
    private JScrollPane jScrollPane;

    private Map<Integer, Utilisateur> listeUtilisateurs;
    private Map<Integer, Utilisateur> listeUtilisateursAuthentifie;

    public ComposantTable(String titre, int largeur, int hauteur,
                          String[] nomsColonnes) {
        this.nomsColonnes = nomsColonnes;

        GestionnaireBibliotheque gestionnaireBibliotheque = new GestionnaireBibliotheque();
        listeUtilisateurs = gestionnaireBibliotheque.getUtilisateurs();
        listeUtilisateursAuthentifie = gestionnaireBibliotheque.getUtilisateursAuthentifies();

        Object[][] donnees = new Object[listeUtilisateurs.size()][];
        int cpt = 0;

        for (Map.Entry<Integer, Utilisateur> utilisateur : listeUtilisateurs.entrySet()) {
            String estAuthentifie;

            Integer key = utilisateur.getKey();

            if (listeUtilisateursAuthentifie.containsKey(key)) {
                estAuthentifie = "Oui";
            } else {
                estAuthentifie = "Non";
            }

            Utilisateur donneeUtilisateur = utilisateur.getValue();

            donnees[cpt] = new Object[] { key, donneeUtilisateur.getNom(), donneeUtilisateur.getTypeUtilisateur().toString(), estAuthentifie };
            cpt++;
        }

        DefaultTableModel model = new DefaultTableModel(donnees, nomsColonnes);
        this.table = new JTable(model);
        this.table.setFont(Config.fonte);

        jScrollPane = new JScrollPane(table);
    }

    public int ligneSelectionnee() {
        return this.table.getSelectedRow();
    }

    public void mettreAJour(Vector<Vector<String>> donnees) {

    }

    public JScrollPane getjScrollPane() {
        return jScrollPane;
    }




}
