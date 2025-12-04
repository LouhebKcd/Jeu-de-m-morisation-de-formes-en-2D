package model;

import model.formes.*;
import vue.VueJeu;

import java.util.ArrayList;
import java.util.List;

/**
 * La classe {@code ScoreEvaluator} est responsable de l'évaluation de la précision 
 * avec laquelle un joueur a reproduit un ensemble de formes générées par le système.
 * <p>
 * Le score final est calculé en comparant la position et la taille de chaque forme.
 * Plus la correspondance est précise, plus le score attribué est élevé.
 * <p>
 * Cette logique est utilisée dans des jeux d'observation et de mémorisation où le joueur
 * doit replacer des formes le plus fidèlement possible.
 */
public class ScoreEvaluator {

    /**
     * Calcule le score global du joueur en comparant chaque forme placée avec celles 
     * attendues. Le score est normalisé par le nombre de formes.
     *
     * @param formesOriginales liste des formes générées par le système.
     * @param formesJoueur     liste des formes placées par le joueur.
     * @param windowWidth      largeur de la fenêtre de jeu (utilisée pour le calcul de la tolérance de position).
     * @param windowHeight     hauteur de la fenêtre de jeu (utilisée pour le calcul de la tolérance de position).
     * @return le score moyen sur 100, ou 0 si les listes sont incompatibles (taille différente ou vide).
     */
    public int calculerScore(List<Forme> formesOriginales, List<Forme> formesJoueur, int windowWidth, int windowHeight) {
        if (formesJoueur.isEmpty() || formesOriginales.size() != formesJoueur.size()) {
            return 0;
        }

        int totalScore = 0;
        int nombreFormes = formesOriginales.size();
        List<Forme> formesRestantes = new ArrayList<>(formesOriginales);

        for (Forme forme : formesJoueur) {
            Forme meilleureCorrespondance = trouverMeilleureCorrespondance(forme, formesRestantes);
            if (meilleureCorrespondance != null) {
                totalScore += comparerFormes(meilleureCorrespondance, forme, windowWidth, windowHeight);
                formesRestantes.remove(meilleureCorrespondance);
            }
        }
        return totalScore / nombreFormes;
    }

    /**
     * Recherche parmi les formes originales la forme du même type qui maximise le score 
     * de correspondance avec la forme donnée.
     *
     * @param forme             la forme placée par le joueur.
     * @param formesOriginales  liste des formes originales encore disponibles.
     * @return la forme la plus proche en termes de position et de taille, ou {@code null} si aucune n'est trouvée.
     */
    private Forme trouverMeilleureCorrespondance(Forme forme, List<Forme> formesOriginales) {
        Forme meilleureForme = null;
        int meilleurScore = -1;

        for (Forme originale : formesOriginales) {
            if (originale.getClass() == forme.getClass()) {
                int score = comparerFormes(originale, forme, VueJeu.LARGEUR_PANNEAU, VueJeu.HAUTEUR_PANNEAU); 
                if (score > meilleurScore) {
                    meilleurScore = score;
                    meilleureForme = originale;
                }
            }
        }
        return meilleureForme;
    }

    /**
     * Compare deux formes du même type et calcule un score basé sur la précision 
     * de leur position et de leur taille.
     *
     * @param originale     la forme d'origine générée par le système.
     * @param forme         la forme placée par le joueur.
     * @param windowWidth   largeur de la fenêtre de jeu.
     * @param windowHeight  hauteur de la fenêtre de jeu.
     * @return un score compris entre 0 (aucune correspondance) et 100 (identique).
     */
    private int comparerFormes(Forme originale, Forme forme, int windowWidth, int windowHeight) {
        if (originale.getClass() != forme.getClass()) {
            return 0;
        }
        if (originale instanceof Cercle && forme instanceof Cercle) {
            return comparerCercles((Cercle) originale, (Cercle) forme, windowWidth, windowHeight);
        } else if (originale instanceof Rectangle && forme instanceof Rectangle) {
            return comparerRectangles((Rectangle) originale, (Rectangle) forme, windowWidth, windowHeight);
        } else if (originale instanceof Triangle && forme instanceof Triangle) {
            return comparerTriangles((Triangle) originale, (Triangle) forme, windowWidth, windowHeight);
        }
        return 0;
    }

    /**
     * Évalue la similarité entre deux cercles en comparant leur distance et leur rayon.
     *
     * @param original      le cercle d'origine.
     * @param forme         le cercle placé par le joueur.
     * @param windowWidth   largeur de la fenêtre de jeu.
     * @param windowHeight  hauteur de la fenêtre de jeu.
     * @return un score entre 0 et 100 reflétant la précision de la correspondance.
     */
    private int comparerCercles(Cercle original, Cercle forme, int windowWidth, int windowHeight) {
        double distanceCentres = original.distance(forme);
        int scorePosition = calculerScorePosition(distanceCentres, windowWidth, windowHeight);

        double diffTaille = Math.abs(original.getRayon() - forme.getRayon());
        int scoreTaille = (int) Math.max(0, 100 - diffTaille * 3);

        return (int) (scorePosition * 0.6 + scoreTaille * 0.4);
    }

    /**
     * Évalue la similarité entre deux rectangles en comparant leur position et dimensions.
     *
     * @param original      le rectangle d'origine.
     * @param forme         le rectangle placé par le joueur.
     * @param windowWidth   largeur de la fenêtre de jeu.
     * @param windowHeight  hauteur de la fenêtre de jeu.
     * @return un score entre 0 et 100 reflétant la précision de la correspondance.
     */
    private int comparerRectangles(Rectangle original, Rectangle forme, int windowWidth, int windowHeight) {
        double distanceCentres = original.distance(forme);
        int scorePosition = calculerScorePosition(distanceCentres, windowWidth, windowHeight);

        double diffLargeur = Math.abs(original.getLargeur() - forme.getLargeur());
        double diffHauteur = Math.abs(original.getHauteur() - forme.getHauteur());
        int scoreTaille = (int) Math.max(0, 100 - (diffLargeur + diffHauteur) * 1.5);

        return (int) (scorePosition * 0.65 + scoreTaille * 0.35);
    }

    /**
     * Évalue la similarité entre deux triangles en comparant leur position et longueur de côté.
     *
     * @param original      le triangle d'origine.
     * @param forme         le triangle placé par le joueur.
     * @param windowWidth   largeur de la fenêtre de jeu.
     * @param windowHeight  hauteur de la fenêtre de jeu.
     * @return un score entre 0 et 100 reflétant la précision de la correspondance.
     */
    private int comparerTriangles(Triangle original, Triangle forme, int windowWidth, int windowHeight) {
        double distanceCentres = original.distance(forme);
        int scorePosition = calculerScorePosition(distanceCentres, windowWidth, windowHeight);

        double diffCote = Math.abs(original.getCote() - forme.getCote());
        int scoreTaille = (int) Math.max(0, 100 - diffCote * 2);

        return (int) (scorePosition * 0.6 + scoreTaille * 0.4);
    }

    /**
     * Calcule un score de position basé sur la distance entre deux formes,
     * normalisé par la diagonale de la fenêtre de jeu.
     *
     * @param distance      distance euclidienne entre les centres des deux formes.
     * @param windowWidth   largeur de la fenêtre.
     * @param windowHeight  hauteur de la fenêtre.
     * @return un score de 0 (distance maximale) à 100 (distance nulle).
     */
    private int calculerScorePosition(double distance, int windowWidth, int windowHeight) {
        double diagonale = Math.sqrt(windowWidth * windowWidth + windowHeight * windowHeight);
        if (distance >= diagonale) {
            return 0;
        }
        return Math.max((int) (100 * (1 - (distance / diagonale))), 0);
    }
}
