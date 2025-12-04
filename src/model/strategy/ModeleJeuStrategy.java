package model.strategy;

import model.formes.Forme;
import java.util.List;

/**
 * Interface pour les stratégies de génération de formes.
 * Chaque implémentation définit une manière différente de créer des formes pour le jeu.
 */
public interface ModeleJeuStrategy {

    /**
     * Génère un ensemble de formes selon la stratégie définie.
     */
    void genererFormes();

    /**
     * Retourne la liste des formes générées.
     *
     * @return une liste de Forme
     */
    List<Forme> getFormes();
}
