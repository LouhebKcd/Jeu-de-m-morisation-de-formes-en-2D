package controleur;

import java.util.ArrayList;

/**
 * Classe abstraite représentant un modèle écoutable.
 * Cette classe permet d'ajouter et de supprimer des écouteurs qui sont notifiés lors de changements dans le modèle.
 * Elle fournit également un mécanisme pour notifier tous les écouteurs lorsque l'état du modèle change.
 */
public abstract class AbstractModeleEcoutable {

    /**
     * Liste des écouteurs attachés au modèle.
     */
    protected ArrayList<EcouteurModele> list = new ArrayList<EcouteurModele>();

    /**
     * Ajoute un écouteur au modèle.
     * 
     * @param e L'écouteur à ajouter.
     */
    public void addEcouteur(EcouteurModele e) {
        list.add(e);
    }

    /**
     * Supprime un écouteur du modèle.
     * 
     * @param e L'écouteur à supprimer.
     */
    public void deleteEcouteur(EcouteurModele e) {
        list.remove(e);
    }

    /**
     * Notifie tous les écouteurs enregistrés que l'état du modèle a changé.
     * Chaque écouteur appelle la méthode {@code modeleMisAJour()}.
     */
    protected void fireChange() {
        for (EcouteurModele listener : list) {
            listener.modeleMisAJour();
        }
    }
}
