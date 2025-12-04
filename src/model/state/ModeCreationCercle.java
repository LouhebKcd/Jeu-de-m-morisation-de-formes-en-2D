package model.state;

import model.ModeleJeu;
import model.formes.Cercle;
import model.formes.Forme;

import java.awt.*;
import java.awt.event.MouseEvent;

/**
 * Mode de création de cercles via des interactions souris.
 * L'utilisateur clique pour définir le centre, puis fait glisser pour définir le rayon.
 */
public class ModeCreationCercle implements Mode {
    private Point centre;
    private final int maxWidth;
    private final int maxHeight;
    private final ModeleJeu modele;

    /**
     * Constructeur.
     *
     * @param modele     le modèle de jeu
     * @param maxWidth   largeur maximale autorisée pour les formes
     * @param maxHeight  hauteur maximale autorisée pour les formes
     */
    public ModeCreationCercle(ModeleJeu modele, int maxWidth, int maxHeight) {
        this.modele = modele;
        this.maxWidth = maxWidth;
        this.maxHeight = maxHeight;
    }

    /**
     * Gère un événement souris spécifique pour la création de cercles.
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
     * Déclenché à l'appui de la souris : initialise le centre du cercle.
     */
    private void handlePressed(MouseEvent e) {
        centre = e.getPoint();
    }

    /**
     * Déclenché lors du glissement : met à jour la forme temporaire du cercle.
     */
    private void handleDragged(MouseEvent e) {
        if (centre == null) return;

        int rayon = (int) centre.distance(e.getPoint());
        int rayonLimite = calculerRayonLimite(rayon);

        Forme temp = new Cercle(centre, rayonLimite, Color.RED);
        modele.setFormeTemporaire(temp);
    }

    /**
     * Déclenché au relâchement : valide le cercle si pas de superposition.
     */
    private void handleReleased() {
        Forme formeFinale = modele.getFormeTemporaire();
        if (formeFinale != null && !modele.verifierSuperposition(formeFinale)) {
            modele.ajouterForme(formeFinale);
        }
        modele.setFormeTemporaire(null);
    }

    /**
     * Calcule le rayon maximum possible sans dépasser les limites de l'aire de dessin.
     *
     * @param rayon  rayon actuel proposé
     * @return       rayon ajusté aux limites
     */
    private int calculerRayonLimite(int rayon) {
        int maxRayonX = Math.min(centre.x, maxWidth - centre.x);
        int maxRayonY = Math.min(centre.y, maxHeight - centre.y);
        return Math.min(rayon, Math.min(maxRayonX, maxRayonY));
    }
}
