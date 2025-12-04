package model.formes;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;

/**
 * Classe représentant une forme géométrique de type triangle.
 * Un triangle est défini par un point de référence et un côté.
 */
public class Triangle extends Forme {
    private int cote;

    /**
     * Constructeur pour créer un triangle avec un point, un côté et une couleur.
     * 
     * @param point Le point de référence du triangle.
     * @param cote La longueur du côté du triangle.
     * @param couleur La couleur du triangle.
     */
    public Triangle(Point point, int cote, Color couleur) {
        super(point, couleur);
        this.cote = cote;
    }

    /**
     * Obtient la longueur du côté du triangle.
     * 
     * @return La longueur du côté du triangle.
     */
    public int getCote() {
        return cote;
    }

    /**
     * Dessine le triangle sur le composant graphique.
     * 
     * @param g L'objet Graphics utilisé pour dessiner le triangle.
     */
    @Override
    public void dessiner(Graphics g) {
        g.setColor(couleur);

        int x1 = point.x;
        int y1 = point.y;

        int x2 = point.x - cote / 2;
        int y2 = point.y + (int)(Math.sqrt(3) * cote / 2);

        int x3 = point.x + cote / 2;
        int y3 = y2;

        int[] xPoints = { x1, x2, x3 };
        int[] yPoints = { y1, y2, y3 };

        g.fillPolygon(xPoints, yPoints, 3);
    }
}
