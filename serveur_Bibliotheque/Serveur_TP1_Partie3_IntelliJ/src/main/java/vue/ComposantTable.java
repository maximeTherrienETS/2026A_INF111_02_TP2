package vue;

import gestionnaireBibliotheque.GestionnaireBibliotheque;
import gestionnaireBibliotheque.Utilisateur;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import java.awt.*;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Vector;

public class ComposantTable extends JPanel {
    private JTable table;
    private DefaultTableModel model;
    private Vector<String> nomColonnes;

    public ComposantTable(String titre, int largeur, int hauteur,
                          String[] nomsColonnes) {
        this.nomColonnes = new Vector<>(Arrays.asList(nomsColonnes));

        Vector<Vector<String>> donnees = new Vector<>(0);
        this.model = new DefaultTableModel(donnees, this.nomColonnes) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };;

        this.table = new JTable(model);
        this.table.getTableHeader().setReorderingAllowed(false);
        this.table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        this.table.setFont(Config.fonte);

        JScrollPane jScrollPane = new JScrollPane(table);
        jScrollPane.setBorder(BorderFactory.createTitledBorder(titre));
        jScrollPane.setPreferredSize(new Dimension(largeur, hauteur));
        this.add(jScrollPane);



        //Object[][] donnees = new Object[listeUtilisateurs.size()][];
        //int cpt = 0;

        /*for (Map.Entry<Integer, Utilisateur> utilisateur : listeUtilisateurs.entrySet()) {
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
        }*/



        //jScrollPane = new JScrollPane(table);
    }

    public int ligneSelectionnee() {
        return this.table.getSelectedRow();
    }

    public void mettreAJour(Vector<Vector<String>> donnees) {
        this.model.setDataVector(donnees, this.nomColonnes);
    }
}
