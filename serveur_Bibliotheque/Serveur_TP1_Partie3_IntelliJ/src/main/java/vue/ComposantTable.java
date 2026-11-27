package vue;

import javax.swing.*;
import javax.swing.table.TableColumn;

public class ComposantTable extends JPanel {
    private JTable table;
    private String[] nomsColonnes;

    public ComposantTable(String titre, int largeur, int hauteur,
                          String[] nomsColonnes) {
        this.nomsColonnes = nomsColonnes;
        this.table = new JTable();
        this.table.setFont(Config.fonte);


        this.table.setSize(150, 200);
        this.table.setLocation(100, 100);

        for (int i = 0; i < this.nomsColonnes.length; i++) {
            this.table.addColumn(new TableColumn(i));
        }

    }
}
