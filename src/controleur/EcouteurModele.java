package controleur;

/**
 * Interface définissant un écouteur pour un modèle.
 * Les classes qui implémentent cette interface doivent définir la méthode {@code modeleMisAJour()}.
 * Cette méthode est appelée lorsque le modèle écouté a subi un changement.
 */
public interface EcouteurModele {

    /**
     * Méthode appelée lorsque l'état du modèle a changé.
     * Elle doit être implémentée par toute classe qui veut être notifiée des changements dans le modèle.
     */
    public void modeleMisAJour();
}
