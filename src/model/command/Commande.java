package model.command;

/**
 * Interface représentant une commande qui peut être exécutée et annulée.
 * Elle définit les actions à effectuer (execute) et à annuler (compensate).
 */
public interface Commande {
    
    /**
     * Exécute la commande, modifiant l'état du modèle.
     */
    void execute();

    /**
     * Annule la commande, rétablissant l'état du modèle avant son exécution.
     */
    void compensate();
}
