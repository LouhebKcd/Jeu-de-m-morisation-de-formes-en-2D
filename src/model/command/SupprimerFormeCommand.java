package model.command;

import model.ModeleJeu;
import model.formes.Forme;

/**
 * Commande permettant de supprimer une forme du modèle du jeu.
 * Elle implémente l'interface Commande et effectue la suppression ou l'annulation de cette suppression.
 */
public class SupprimerFormeCommand implements Commande {

    private ModeleJeu modele;
    private Forme forme;

    /**
     * Constructeur pour initialiser la commande de suppression d'une forme.
     * 
     * @param modele Le modèle du jeu duquel la forme sera supprimée.
     * @param forme  La forme à supprimer du modèle.
     */
    public SupprimerFormeCommand(ModeleJeu modele, Forme forme) {
        this.modele = modele;
        this.forme = forme;
    }

    /**
     * Exécute la commande en supprimant la forme du modèle.
     */
    @Override
    public void execute() {
        modele.supprimerForme(forme);
    }

    /**
     * Annule la commande en réajoutant la forme au modèle.
     */
    @Override
    public void compensate() {
        modele.ajouterForme(forme);
    }
}
