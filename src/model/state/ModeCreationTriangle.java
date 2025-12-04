package model.state;

import model.ModeleJeu;
import model.formes.Forme;
import model.formes.Triangle;

import java.awt.*;
import java.awt.event.MouseEvent;

/**
 * Mode de création de triangles via des interactions souris.
 * L'utilisateur clique pour définir la base, puis glisse pour définir la taille.
 */
public class ModeCreationTriangle implements Mode {
    private Point pointInitial;
    private final int maxWidth;
    private final int maxHeight;
    private final ModeleJeu modele;

    /**
     * Constructeur.
     *
     * @param modele     le modèle de jeu
     * @param maxWidth   largeur maximale autorisée
     * @param maxHeight  hauteur maximale autorisée
     */
    public ModeCreationTriangle(ModeleJeu modele, int maxWidth, int maxHeight) {
        this.modele = modele;
        this.maxWidth = maxWidth;
        this.maxHeight = maxHeight;
    }

    /**
     * Gère un événement souris spécifique pour la création de triangles.
     */
    @Override
    public void gererEvenement(MouseEvent e, TypeEvenement type) {
        switch (type) {
            case PRESSED:
                handlePressed(e);
                break;
            case DRAGGED:
                handleDragged(e);
                break;
            case RELEASED:
                handleReleased();
                break;
        }
    }

    /**
     * Déclenché à l'appui : initialise le point de départ du triangle.
     */
    private void handlePressed(MouseEvent e) {
        pointInitial = e.getPoint();
    }

    /**
     * Déclenché lors du glissement : crée et affiche un triangle temporaire.
     */
    private void handleDragged(MouseEvent e) {
        if (pointInitial == null) return;

        int base = Math.abs(pointInitial.x - e.getX());
        int hauteur = Math.abs(pointInitial.y - e.getY());

        base = Math.min(base, maxWidth - pointInitial.x);
        hauteur = Math.min(hauteur, maxHeight - pointInitial.y);

        Forme temp = new Triangle(pointInitial, base, Color.GREEN);
        modele.setFormeTemporaire(temp);
    }

    /**
     * Déclenché au relâchement : valide le triangle si pas de superposition.
     */
    private void handleReleased() {
        Forme formeFinale = modele.getFormeTemporaire();
        if (formeFinale != null && !modele.verifierSuperposition(formeFinale)) {
            modele.ajouterForme(formeFinale);
        }
        modele.setFormeTemporaire(null);
    }
}
