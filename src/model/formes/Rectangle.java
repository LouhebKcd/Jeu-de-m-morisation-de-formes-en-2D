package model.formes;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;

/**
 * Classe représentant une forme géométrique de type rectangle.
 * Un rectangle est défini par un point supérieur gauche, une largeur et une hauteur.
 */
public class Rectangle extends Forme {
    private int largeur, hauteur;

    /**
     * Constructeur pour créer un rectangle avec un point, une largeur, une hauteur et une couleur.
     * 
     * @param p Le point supérieur gauche du rectangle.
     * @param largeur La largeur du rectangle.
     * @param hauteur La hauteur du rectangle.
     * @param couleur La couleur du rectangle.
     */
    public Rectangle(Point p, int largeur, int hauteur, Color couleur) {
        super(p, couleur);
        this.largeur = largeur;
        this.hauteur = hauteur;
    }

    /**
     * Obtient la largeur du rectangle.
     * 
     * @return La largeur du rectangle.
     */
    public int getLargeur() {
        return largeur;
    }

    /**
     * Obtient la hauteur du rectangle.
     * 
     * @return La hauteur du rectangle.
     */
    public int getHauteur() {
        return hauteur;
    }

    /**
     * Dessine le rectangle sur le composant graphique.
     * 
     * @param g L'objet Graphics utilisé pour dessiner le rectangle.
     */
    @Override
    public void dessiner(Graphics g) {
        g.setColor(couleur);
        g.fillRect(point.x, point.y, largeur, hauteur);
    }
}
