package model.formes;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;

/**
 * Classe représentant une forme géométrique de type cercle.
 * Un cercle est défini par un point central et un rayon.
 */
public class Cercle extends Forme {
    private int rayon;

    /**
     * Constructeur pour créer un cercle avec un point, un rayon et une couleur.
     * 
     * @param p Le point central du cercle.
     * @param rayon Le rayon du cercle.
     * @param couleur La couleur du cercle.
     */
    public Cercle(Point p, int rayon, Color couleur) {
        super(p, couleur);
        this.rayon = rayon;
    }

    /**
     * Obtient le rayon du cercle.
     * 
     * @return Le rayon du cercle.
     */
    public int getRayon() {
        return rayon;
    }

    /**
     * Dessine le cercle sur le composant graphique.
     * 
     * @param g L'objet Graphics utilisé pour dessiner le cercle.
     */
    @Override
    public void dessiner(Graphics g) {
        g.setColor(couleur);
        g.fillOval(point.x - rayon, point.y - rayon, 2 * rayon, 2 * rayon);
    }
}
