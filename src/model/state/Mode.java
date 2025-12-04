package model.state;

import java.awt.event.MouseEvent;

/**
 * Interface représentant un mode d'interaction avec la souris.
 * Chaque implémentation définit comment réagir aux différents types d'événements souris
 * selon le type de forme à créer.
 */
public interface Mode {
    /**
     * Gère un événement souris en fonction de son type.
     *
     * @param e              l'événement souris déclenché
     * @param typeEvenement  le type d'événement (PRESSED, DRAGGED, RELEASED)
     */
    void gererEvenement(MouseEvent e, TypeEvenement typeEvenement);
}
