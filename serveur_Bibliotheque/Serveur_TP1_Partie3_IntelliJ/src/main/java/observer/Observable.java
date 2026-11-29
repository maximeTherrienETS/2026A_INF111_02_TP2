package observer;

import java.util.ArrayList;
import java.util.ListIterator;

public abstract class Observable {
    //Liste des objets qui observent cet Observable :
    private ArrayList<Observateur> observateurs = new ArrayList<>();

    //Ajoute un observateur à la liste, s'il n'y est pas déjà :
    public boolean ajouterObservateur(Observateur observateur) {
        boolean ajoutEffectue;

        if (this.observateurs.contains(observateur))
            ajoutEffectue = false;
        else {
            this.observateurs.add(observateur);
            ajoutEffectue = true;
        }
        return ajoutEffectue;
    }

    //Retire un observateur de la liste, s'il y est :
    public boolean retirerObservateur(Observateur observateur) {
        boolean retraitEffectue;

        if (this.observateurs.contains(observateur)) {
            this.observateurs.remove(observateur);
            retraitEffectue = true;
        }
        else
            retraitEffectue = false;
        return retraitEffectue;
    }

    //Demande à tous les observateurs de se mettre à jour (en appelant leur
    //méthode seMettreAJour() et en lui transmettant l'observable – this) :
    public void notifierObservateurs() {
        ListIterator<Observateur> iterateur = this.observateurs.listIterator();
        while (iterateur.hasNext())
            iterateur.next().seMettreAJour(this);
    }
}