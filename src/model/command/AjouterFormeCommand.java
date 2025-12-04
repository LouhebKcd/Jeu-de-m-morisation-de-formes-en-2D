package model.command;

import model.ModeleJeu;
import model.formes.Forme;

/**
 * Commande permettant d'ajouter une forme au modèle du jeu.
 * Elle implémente l'interface Commande et effectue l'ajout ou l'annulation de cette forme.
 */
public class AjouterFormeCommand implements Commande {

    private ModeleJeu modele;
    private Forme forme;

    /**
     * Constructeur pour initialiser la commande d'ajout d'une forme.
     * 
     * @param modele Le modèle du jeu auquel la forme sera ajoutée.
     * @param forme  La forme à ajouter au modèle.
     */
    public AjouterFormeCommand(ModeleJeu modele, Forme forme) {
        this.modele = modele;
        this.forme = forme;
    }

    /**
     * Exécute la commande en ajoutant la forme au modèle.
     */
    @Override
    public void execute() {
        modele.getFormesJoueur().add(forme);
    }

    /**
     * Annule la commande en supprimant la forme du modèle.
     */
    @Override
    public void compensate() {
        modele.getFormesJoueur().remove(forme);
    }
}
