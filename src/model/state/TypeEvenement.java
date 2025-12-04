package model.state;

/**
 * Enumération représentant les types d'événements souris
 * utilisés dans les différents modes d'interaction.
 */
public enum TypeEvenement {
    /**
     * Appui sur un bouton de la souris.
     */
    PRESSED,

    /**
     * Déplacement de la souris tout en maintenant un bouton enfoncé.
     */
    DRAGGED,

    /**
     * Relâchement du bouton de la souris.
     */
    RELEASED
}
