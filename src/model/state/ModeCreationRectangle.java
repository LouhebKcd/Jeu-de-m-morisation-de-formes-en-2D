package model.state;

import model.ModeleJeu;
import model.formes.Forme;
import model.formes.Rectangle;

import java.awt.*;
import java.awt.event.MouseEvent;

/**
 * Mode de création de rectangles via des interactions souris.
 * L'utilisateur clique pour définir un coin, puis fait glisser pour définir la largeur et la hauteur.
 */
public class ModeCreationRectangle implements Mode {
    private Point premierCoin;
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
    public ModeCreationRectangle(ModeleJeu modele, int maxWidth, int maxHeight) {
        this.modele = modele;
        this.maxWidth = maxWidth;
        this.maxHeight = maxHeight;
    }

    /**
     * Gère un événement souris spécifique pour la création de rectangles.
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
     * Déclenché à l'appui : enregistre le premier coin du rectangle.
     */
    private void handlePressed(MouseEvent e) {
        premierCoin = e.getPoint();
    }

    /**
     * Déclenché lors du glissement : calcule et affiche le rectangle temporaire.
     */
    private void handleDragged(MouseEvent e) {
        if (premierCoin == null) return;

        int x = Math.min(premierCoin.x, e.getX());
        int y = Math.min(premierCoin.y, e.getY());
        int largeur = Math.abs(e.getX() - premierCoin.x);
        int hauteur = Math.abs(e.getY() - premierCoin.y);

        largeur = Math.min(largeur, maxWidth - x);
        hauteur = Math.min(hauteur, maxHeight - y);

        Forme temp = new Rectangle(new Point(x, y), largeur, hauteur, Color.BLUE);
        modele.setFormeTemporaire(temp);
    }

    /**
     * Déclenché au relâchement : valide le rectangle si pas de superposition.
     */
    private void handleReleased() {
        Forme formeFinale = modele.getFormeTemporaire();
        if (formeFinale != null && !modele.verifierSuperposition(formeFinale)) {
            modele.ajouterForme(formeFinale);
        }
        modele.setFormeTemporaire(null);
    }
}
