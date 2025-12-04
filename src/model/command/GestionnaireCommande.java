package model.command;

import java.util.Stack;

/**
 * Classe responsable de la gestion des commandes avec des fonctionnalités d'annulation (undo) et de rétablissement (redo).
 */
public class GestionnaireCommande {

    private Stack<Commande> pileAnnulation = new Stack<>();
    private Stack<Commande> pileRetablir = new Stack<>();

    /**
     * Exécute une commande et l'ajoute à la pile d'annulation.
     * Réinitialise la pile de rétablissement.
     * 
     * @param commande La commande à exécuter.
     */
    public void executer(Commande commande) {
        commande.execute();
        pileAnnulation.push(commande);
        pileRetablir.clear(); // Réinitialise la pile de rétablissement
    }

    /**
     * Annule la dernière commande exécutée, si disponible, et l'ajoute à la pile de rétablissement.
     */
    public void annuler() {
        if (!pileAnnulation.isEmpty()) {
            Commande commande = pileAnnulation.pop();
            commande.compensate();
            pileRetablir.push(commande);
        } else {
            System.out.println("Aucune action à annuler.");
        }
    }

    /**
     * Rétablit la dernière commande annulée, si disponible, et l'ajoute à la pile d'annulation.
     */
    public void retablir() {
        if (!pileRetablir.isEmpty()) {
            Commande commande = pileRetablir.pop();
            commande.execute();
            pileAnnulation.push(commande);
        } else {
            System.out.println("Aucune action à rétablir.");
        }
    }

    /**
     * Vide les piles d'annulation et de rétablissement.
     */
    public void vider() {
        pileAnnulation.clear();
        pileRetablir.clear();
    }
}
