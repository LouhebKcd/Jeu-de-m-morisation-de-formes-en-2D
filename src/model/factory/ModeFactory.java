package model.factory;

import model.ModeleJeu;
import model.state.Mode;
import model.state.ModeCreationCercle;
import model.state.ModeCreationRectangle;
import model.state.ModeCreationTriangle;

/**
 * Fabrique (Factory) permettant de créer dynamiquement des instances de Mode.
 * <p>
 * En fonction du type demandé, cette classe instancie un mode spécifique 
 * (Cercle, Rectangle, Triangle) en lui passant les paramètres nécessaires.
 * <p>
 * Cela suit le design pattern "Factory Method" pour centraliser 
 * la création des modes sans exposer directement leur logique de construction.
 */
public class ModeFactory {

    /**
     * Crée une instance de {@link Mode} en fonction du type spécifié.
     *
     * @param type      Chaîne représentant le type de mode à instancier. 
     *                  Valeurs acceptées : "Cercle", "Rectangle", "Triangle".
     * @param modele    Référence vers le modèle de jeu que le mode doit manipuler.
     * @param maxWidth  Largeur maximale autorisée pour les interactions.
     * @param maxHeight Hauteur maximale autorisée pour les interactions.
     * @return Une instance concrète de {@link Mode} correspondant au type demandé.
     * @throws IllegalArgumentException si le type n'est pas reconnu.
     */
    public static Mode createMode(String type, ModeleJeu modele, int maxWidth, int maxHeight) {
        switch (type) {
            case "Cercle":
                return new ModeCreationCercle(modele, maxWidth, maxHeight);
            case "Rectangle":
                return new ModeCreationRectangle(modele, maxWidth, maxHeight);
            case "Triangle":
                return new ModeCreationTriangle(modele, maxWidth, maxHeight);
            default:
                throw new IllegalArgumentException("Type de mode inconnu : " + type);
        }
    }
}
