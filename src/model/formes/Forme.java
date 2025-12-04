package model.formes;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;
import java.io.Serializable;

/**
 * Classe abstraite représentant une forme géométrique.
 * Toutes les formes héritent de cette classe et définissent leur propre méthode de dessin.
 */
public abstract class Forme implements Serializable {
    private static final long serialVersionUID = 1L;

    protected Point point;
    protected Color couleur;

    /**
     * Constructeur de la classe Forme.
     * 
     * @param p Le point de référence de la forme.
     * @param couleur La couleur de la forme.
     */
    public Forme(Point p, Color couleur) {
        this.point = p;
        this.couleur = couleur;
    }

    /**
     * Obtient le point de référence de la forme.
     * 
     * @return Le point de la forme.
     */
    public Point getPoint() {
        return point;
    }

    /**
     * Définit un nouveau point de référence pour la forme.
     * 
     * @param point Le nouveau point de la forme.
     */
    public void setPoint(Point point) {
        this.point = point;
    }

    /**
     * Obtient la couleur de la forme.
     * 
     * @return La couleur de la forme.
     */
    public Color getCouleur() {
        return couleur;
    }

    /**
     * Définit une nouvelle couleur pour la forme.
     * 
     * @param couleur La nouvelle couleur de la forme.
     */
    public void setCouleur(Color couleur) {
        this.couleur = couleur;
    }

    /**
     * Méthode abstraite pour dessiner la forme.
     * Chaque forme spécifique doit implémenter cette méthode.
     * 
     * @param g L'objet Graphics pour dessiner la forme.
     */
    public abstract void dessiner(Graphics g);

    /**
     * Vérifie si cette forme intersecte avec une autre forme.
     * 
     * @param autre La forme à comparer.
     * @return true si les formes s'intersectent, false sinon.
     */
    public boolean intersecte(Forme autre) {
        return IntersectionUtils.intersecte(this, autre);
    }

    /**
     * Calcule la distance entre cette forme et une autre.
     * 
     * @param autre La forme à comparer.
     * @return La distance entre les deux formes.
     */
    public double distance(Forme autre) {
        return this.point.distance(autre.getPoint());
    }
}
