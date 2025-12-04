package model.formes;

import java.awt.Point;

/**
 * Utilitaire pour vérifier les intersections entre différentes formes géométriques.
 * Cette classe fournit des méthodes statiques pour tester les intersections entre des cercles, des rectangles et des triangles.
 */
public class IntersectionUtils {

    /**
     * Vérifie si deux formes s'intersectent.
     * 
     * @param f1 La première forme.
     * @param f2 La deuxième forme.
     * @return true si les formes s'intersectent, false sinon.
     */
    public static boolean intersecte(Forme f1, Forme f2) {
        if (f1 instanceof Cercle) {
            Cercle c1 = (Cercle) f1;
            if (f2 instanceof Cercle) return cercleCercle(c1, (Cercle) f2);
            if (f2 instanceof Rectangle) return cercleRectangle(c1, (Rectangle) f2);
            if (f2 instanceof Triangle) return cercleTriangle(c1, (Triangle) f2);
        }
    
        if (f1 instanceof Rectangle) {
            Rectangle r1 = (Rectangle) f1;
            if (f2 instanceof Cercle) return cercleRectangle((Cercle) f2, r1);
            if (f2 instanceof Rectangle) return rectangleRectangle(r1, (Rectangle) f2);
            if (f2 instanceof Triangle) return rectangleTriangle(r1, (Triangle) f2);
        }
    
        if (f1 instanceof Triangle) {
            Triangle t1 = (Triangle) f1;
            if (f2 instanceof Cercle) return cercleTriangle((Cercle) f2, t1);
            if (f2 instanceof Rectangle) return rectangleTriangle((Rectangle) f2, t1);
            if (f2 instanceof Triangle) return triangleTriangle(t1, (Triangle) f2);
        }
    
        return false;
    }
    

    // Méthodes privées pour tester des intersections spécifiques
    private static boolean cercleCercle(Cercle c1, Cercle c2) {
        return c1.getPoint().distance(c2.getPoint()) < (c1.getRayon() + c2.getRayon());
    }

    private static boolean rectangleRectangle(Rectangle r1, Rectangle r2) {
        return (r1.getPoint().x < r2.getPoint().x + r2.getLargeur() &&
                r1.getPoint().x + r1.getLargeur() > r2.getPoint().x &&
                r1.getPoint().y < r2.getPoint().y + r2.getHauteur() &&
                r1.getPoint().y + r1.getHauteur() > r2.getPoint().y);
    }

    private static boolean cercleRectangle(Cercle c, Rectangle r) {
        int cx = c.getPoint().x;
        int cy = c.getPoint().y;
        int closestX = Math.max(r.getPoint().x, Math.min(cx, r.getPoint().x + r.getLargeur()));
        int closestY = Math.max(r.getPoint().y, Math.min(cy, r.getPoint().y + r.getHauteur()));
        return Point.distance(cx, cy, closestX, closestY) < c.getRayon();
    }

    private static boolean cercleTriangle(Cercle c, Triangle t) {
        return rectangleTriangle(getBoundingBox(t), t) &&
               cercleRectangle(c, getBoundingBox(t));
    }

    private static boolean rectangleTriangle(Rectangle r, Triangle t) {
        Rectangle tb = getBoundingBox(t);
        return rectangleRectangle(r, tb);
    }

    private static boolean triangleTriangle(Triangle t1, Triangle t2) {
        return rectangleRectangle(getBoundingBox(t1), getBoundingBox(t2));
    }

    private static Rectangle getBoundingBox(Triangle t) {
        int minX = t.getPoint().x - t.getCote() / 2;
        int minY = t.getPoint().y;
        int width = t.getCote();
        int height = (int)(Math.sqrt(3) * t.getCote() / 2);
        return new Rectangle(new Point(minX, minY), width, height, t.getCouleur());
    }
}