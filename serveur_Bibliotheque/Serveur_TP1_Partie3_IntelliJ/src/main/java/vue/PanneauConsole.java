package vue;

import gestionnaireBibliotheque.GestionnaireBibliotheque;
import observer.Observable;
import observer.Observateur;

import javax.swing.*;
import java.awt.*;

public class PanneauConsole extends JPanel implements Observateur {
    private JTextArea console;
    private final GestionnaireBibliotheque gestionnaireBibliotheque;

    public PanneauConsole(GestionnaireBibliotheque gestionnaireBibliotheque) {
        this.gestionnaireBibliotheque = gestionnaireBibliotheque;
        setLayout(new BorderLayout());

        console = new JTextArea();
        console.setEditable(false);
        console.setBackground(Color.BLACK);
        console.setForeground(Color.GREEN);
        console.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        console.setLineWrap(true);
        console.setWrapStyleWord(true);

        JScrollPane defilement = new JScrollPane(console);
        defilement.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        add(defilement, BorderLayout.CENTER);

        gestionnaireBibliotheque.ajouterObservateur(this);
        ajouterMessage(gestionnaireBibliotheque.getDernierMessageActivite());
    }

    public void ajouterMessage(String message) {
        SwingUtilities.invokeLater(() -> {
            console.append(message + "\n");
            console.setCaretPosition(console.getDocument().getLength());
        });
    }

    @Override
    public void seMettreAJour(Observable observable) {
        if (observable == gestionnaireBibliotheque) {
            ajouterMessage(gestionnaireBibliotheque.getDernierMessageActivite());
        }
    }
}

