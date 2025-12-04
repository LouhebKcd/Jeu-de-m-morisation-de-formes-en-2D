package model.strategy;

import java.util.ArrayList;
import java.util.List;
import model.formes.Forme;

/**
 * Stratégie de jeu pour le mode Deux Joueurs.
 * Chaque joueur possède sa propre liste de formes.
 * Le jeu alterne entre les deux joueurs, mémorisation et reproduction.
 */
public class ModeleJeuStrategyDeuxJoueurs implements ModeleJeuStrategy {

    private List<Forme> formesJoueur1;
    private List<Forme> formesJoueur2;
    private boolean tourJoueur1;

    /**
     * Constructeur initialisant les listes de formes pour les deux joueurs.
     * Le jeu commence par défaut avec le joueur 1.
     */
    public ModeleJeuStrategyDeuxJoueurs() {
        formesJoueur1 = new ArrayList<>();
        formesJoueur2 = new ArrayList<>();
        tourJoueur1 = true;
    }

    /**
     * Méthode non utilisée dans le mode Deux Joueurs,
     * car les formes sont créées par les joueurs eux-mêmes.
     */
    @Override
    public void genererFormes() {
        // Pas de génération automatique dans ce mode
    }

    /**
     * Retourne la liste des formes associée au joueur actif.
     *
     * @return la liste de Forme du joueur courant.
     */
    @Override
    public List<Forme> getFormes() {
        return tourJoueur1 ? formesJoueur1 : formesJoueur2;
    }

    /**
     * Retourne la liste des formes de l'adversaire du joueur actif.
     *
     * @return la liste de Forme de l'autre joueur.
     */
    public List<Forme> getFormesAdversaire() {
        return tourJoueur1 ? formesJoueur2 : formesJoueur1;
    }

    /**
     * Enregistre une nouvelle liste de formes pour le joueur actif.
     *
     * @param formes la liste de Forme à enregistrer.
     */
    public void enregistrerFormes(List<Forme> formes) {
        if (tourJoueur1) {
            formesJoueur1 = new ArrayList<>(formes);
        } else {
            formesJoueur2 = new ArrayList<>(formes);
        }
    }

    /**
     * Change de joueur en inversant le tour.
     */
    public void changerJoueur() {
        tourJoueur1 = !tourJoueur1;
    }

    /**
     * Indique si c'est le tour du joueur 1.
     *
     * @return true si c'est le tour du joueur 1, sinon false.
     */
    public boolean estTourJoueur1() {
        return tourJoueur1;
    }

    /**
     * Réinitialise les listes de formes des deux joueurs.
     */
    public void clearFormes() {
        formesJoueur1.clear();
        formesJoueur2.clear();
    }
}
