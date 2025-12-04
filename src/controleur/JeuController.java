package controleur;

import model.ModeleJeu;
import model.factory.ModeFactory;
import model.state.Mode;
import model.state.TypeEvenement;
import java.awt.event.MouseEvent;

/**
 * Contrôleur principal du jeu.
 * <p>
 * Cette classe fait l'interface entre la vue et le modèle.
 * Elle transmet les interactions utilisateur au modèle via un "mode" actif,
 * et permet de configurer dynamiquement le comportement de l'application
 * en fonction du type de mode choisi (cercle, rectangle, triangle...).
 */
public class JeuController {

    /** Mode actif en cours (définit le comportement d'interaction) */
    private Mode modeActuel;

    /** Référence au modèle du jeu contenant la logique métier */
    private ModeleJeu modele;

    /**
     * Constructeur du contrôleur.
     *
     * @param modele Le modèle du jeu que ce contrôleur pilote.
     */
    public JeuController(ModeleJeu modele) {
        this.modele = modele;
    }

    /**
     * Définit le mode actif pour gérer les interactions utilisateur.
     *
     * @param mode Le mode à activer (ex: Cercle, Rectangle, Triangle).
     */
    public void setMode(Mode mode) {
        this.modeActuel = mode;
    }

    /**
     * Configure et instancie un mode en fonction de son type via la factory.
     * Cela permet de changer dynamiquement le comportement d'interaction sans dépendre de la vue.
     *
     * @param typeMode     Nom du type de mode (ex: "Cercle", "Rectangle", "Triangle").
     * @param panelWidth   Largeur du panel de jeu (utile pour limiter les positions).
     * @param panelHeight  Hauteur du panel de jeu.
     */
    public void configureModeWithFactory(String typeMode, int panelWidth, int panelHeight) {
        this.setMode(ModeFactory.createMode(typeMode, modele, panelWidth, panelHeight));
    }

    /**
     * Gère un événement de souris reçu depuis la vue.
     * Le traitement est délégué au mode actif si les interactions ne sont pas verrouillées.
     *
     * @param e    L'événement souris à traiter.
     * @param type Le type d'événement détecté (PRESSED, RELEASED, DRAGGED).
     */
    public void gererMouseEvent(MouseEvent e, TypeEvenement type) {
        if (modele.estInteractionVerrouillee()) return;
        if (modeActuel != null) {
            modeActuel.gererEvenement(e, type);
        }
    }

}
