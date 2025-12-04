package model.strategy;

import java.awt.Point;
import java.util.List;
import java.util.Random;
import java.awt.Color;
import model.formes.*;
import vue.VueJeu;

/**
 * Classe utilitaire fournissant des méthodes pour :
 * - vérifier les superpositions entre formes,
 * - générer des formes (Cercle, Rectangle, Triangle) avec des paramètres aléatoires.
 */
public class StrategyUtils {

    /**
     * Vérifie si une forme donnée entre en superposition avec une liste d'autres formes.
     *
     * @param nouvelleForme La nouvelle forme à tester.
     * @param autresFormes La liste des formes existantes à comparer.
     * @return true s'il y a une superposition (intersection), false sinon.
     */
    public static boolean verifierSuperposition(Forme nouvelleForme, List<Forme> autresFormes) {
        for (Forme formeExistante : autresFormes) {
            if (nouvelleForme.intersecte(formeExistante)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Génère un cercle avec un rayon et une position aléatoires dans une zone définie.
     *
     * @param random Générateur de nombres aléatoires.
     * @return Un objet {@link Cercle} aléatoire avec une couleur cyan.
     */
    public static Cercle genererCercle(Random random) {
        int rayon = random.nextInt(50) + 20;
        int x = random.nextInt(VueJeu.LARGEUR_PANNEAU - 2 * rayon) + rayon;
        int y = random.nextInt(VueJeu.HAUTEUR_PANNEAU - 2 * rayon) + rayon;
        return new Cercle(new Point(x, y), rayon, Color.RED);
    }

    /**
     * Génère un rectangle avec des dimensions et une position aléatoires dans une zone définie.
     *
     * @param random Générateur de nombres aléatoires.
     * @return Un objet {@link Rectangle} aléatoire avec une couleur magenta.
     */
    public static Rectangle genererRectangle(Random random) {
        int largeur = random.nextInt(100) + 20;
        int hauteur = random.nextInt(100) + 20;
        int x = random.nextInt(VueJeu.LARGEUR_PANNEAU - largeur);
        int y = random.nextInt(VueJeu.HAUTEUR_PANNEAU - hauteur);
        return new Rectangle(new Point(x, y), largeur, hauteur, Color.BLUE);
    }

    /**
     * Génère un triangle équilatéral avec un côté et une position aléatoires dans une zone définie.
     *
     * @param random Générateur de nombres aléatoires.
     * @return Un objet {@link Triangle} aléatoire avec une couleur orange.
     */
    public static Triangle genererTriangle(Random random) {
        int cote = random.nextInt(80) + 20;
        int x = random.nextInt(VueJeu.LARGEUR_PANNEAU - cote)+(cote/2);
        int y = random.nextInt(VueJeu.HAUTEUR_PANNEAU - cote)+(cote/2);
        return new Triangle(new Point(x, y), cote, Color.YELLOW);
    }
}
