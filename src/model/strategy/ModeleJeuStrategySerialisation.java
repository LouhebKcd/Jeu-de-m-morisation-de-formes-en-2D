package model.strategy;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import model.formes.*;

/**
 * Classe qui implémente la stratégie de génération de formes à partir de la sérialisation des ensembles.
 * Les ensembles de formes sont soit chargés depuis un fichier de sérialisation, soit générés aléatoirement
 * et sauvegardés pour une utilisation ultérieure.
 */
public class ModeleJeuStrategySerialisation implements ModeleJeuStrategy {
    private List<List<Forme>> ensembles;  // Toutes les listes de formes
    private List<Forme> formes;           // La liste actuelle
    private int indexActuel;              // Index courant
    private final String fichierSerialisation = "formes.ser";
    private final Random rand;

    /**
     * Constructeur par défaut de la classe. Charge les ensembles de formes depuis un fichier de sérialisation
     * ou les génère si le fichier n'existe pas, puis sauvegarde ces ensembles.
     */
    public ModeleJeuStrategySerialisation() {
        formes = new ArrayList<>();
        ensembles = new ArrayList<>();
        indexActuel = 0;
        rand = new Random();

        // Charger ou générer les ensembles
        ensembles = chargerFormes();
        if (ensembles.isEmpty()) {
            ensembles = genererEnsemblesDeFormes();
            sauvegarderFormes(ensembles);
        }
    }

    /**
     * Génère la liste des formes actuelles en choisissant l'ensemble correspondant à l'index actuel,
     * puis incrémente l'index pour le prochain appel.
     */
    @Override
    public void genererFormes() {
        formes.clear();

        if (ensembles.isEmpty()) return;

        // Répète en boucle
        formes = ensembles.get(indexActuel % ensembles.size());
        indexActuel++;
    }

    /**
     * Retourne la liste actuelle des formes chargées.
     *
     * @return la liste des formes actuellement chargées
     */
    @Override
    public List<Forme> getFormes() {
        return formes;
    }

    /**
     * Génère 10 ensembles distincts de formes valides, avec des formes aléatoires à chaque fois.
     * Chaque ensemble contient des formes qui ne se superposent pas.
     *
     * @return une liste de 10 ensembles de formes
     */
    private List<List<Forme>> genererEnsemblesDeFormes() {
        List<List<Forme>> ensembles = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            List<Forme> nouvelEnsemble = new ArrayList<>();
            genererFormesAleatoires(nouvelEnsemble);
            ensembles.add(nouvelEnsemble);
        }
        return ensembles;
    }

    /**
     * Ajoute des formes (Cercle, Rectangle, Triangle) à un ensemble donné, tout en s'assurant qu'il n'y a pas
     * de superposition entre elles.
     *
     * @param ensemble l'ensemble de formes auquel ajouter les nouvelles formes
     */
    private void genererFormesAleatoires(List<Forme> ensemble) {
        ajouterFormeSiValide(ensemble, StrategyUtils.genererCercle(rand));
        ajouterFormeSiValide(ensemble, StrategyUtils.genererRectangle(rand));
        ajouterFormeSiValide(ensemble, StrategyUtils.genererTriangle(rand));
    }

    /**
     * Ajoute une forme à l'ensemble donné si elle ne se superpose pas aux autres formes présentes dans l'ensemble.
     *
     * @param ensemble l'ensemble de formes
     * @param forme la forme à ajouter
     */
    private void ajouterFormeSiValide(List<Forme> ensemble, Forme forme) {
        if (!StrategyUtils.verifierSuperposition(forme, ensemble)) {
            ensemble.add(forme);
        }
    }

    /**
     * Sauvegarde les ensembles de formes dans un fichier de sérialisation pour une utilisation future.
     *
     * @param ensemblesDeFormes la liste des ensembles de formes à sauvegarder
     */
    private void sauvegarderFormes(List<List<Forme>> ensemblesDeFormes) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fichierSerialisation))) {
            oos.writeObject(ensemblesDeFormes);
            System.out.println("Ensembles de formes sauvegardés avec succès !");
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Erreur lors de la sauvegarde des ensembles de formes.");
        }
    }

    /**
     * Charge les ensembles de formes depuis un fichier sérialisé si ce fichier existe.
     * Si le fichier n'existe pas ou est invalide, retourne une liste vide.
     *
     * @return la liste des ensembles de formes chargés, ou une liste vide si le chargement échoue
     */
    private List<List<Forme>> chargerFormes() {
        List<List<Forme>> ensembles = new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fichierSerialisation))) {
            Object obj = ois.readObject();

            if (obj instanceof List<?>) {
                List<?> listeBrute = (List<?>) obj;

                for (Object sousListe : listeBrute) {
                    if (sousListe instanceof List<?>) {
                        boolean valide = true;
                        for (Object element : (List<?>) sousListe) {
                            if (!(element instanceof Forme)) {
                                valide = false;
                                break;
                            }
                        }
                        if (valide) {
                            @SuppressWarnings("unchecked")
                            List<Forme> formesValides = (List<Forme>) sousListe;
                            ensembles.add(formesValides);
                        }
                    }
                }
            } else {
                System.out.println("Le fichier ne contient pas une liste valide de listes de Formes.");
            }
        } catch (FileNotFoundException e) {
            System.out.println("Fichier de sauvegarde non trouvé. Aucune forme chargée.");
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return ensembles;
    }
}
