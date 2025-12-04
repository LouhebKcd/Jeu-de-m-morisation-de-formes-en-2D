package model.strategy;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import model.formes.Forme;

/**
 * Stratégie pour générer des formes de manière totalement aléatoire,
 * en évitant les superpositions entre elles.
 */
public class ModeleJeuStrategyAleatoire implements ModeleJeuStrategy {
    private List<Forme> formes;
    private final Random random;

    /**
     * Constructeur par défaut.
     */
    public ModeleJeuStrategyAleatoire() {
        formes = new ArrayList<>();
        random = new Random();
    }

    /**
     * Génère aléatoirement entre 1 et 5 formes sans superposition.
     */
    @Override
    public void genererFormes() {
        formes.clear();
        int nombreFormes = random.nextInt(5) + 1;

        for (int i = 0; i < nombreFormes; i++) {
            Forme forme = genererFormeAleatoire();
            if (forme != null) {
                formes.add(forme);
            }
        }
    }

    /**
     * Génère une forme aléatoire, avec plusieurs tentatives si nécessaire
     * pour éviter les superpositions.
     *
     * @return la forme générée ou null si toutes les tentatives échouent
     */
    private Forme genererFormeAleatoire() {
        int maxTentatives = 10;
        int tentatives = 0;

        while (tentatives < maxTentatives) {
            Forme forme = genererForme();

            if (!StrategyUtils.verifierSuperposition(forme, formes)) {
                return forme;
            }

            tentatives++;
        }

        return null;
    }

    /**
     * Sélectionne aléatoirement le type de forme à générer (cercle, rectangle, triangle).
     *
     * @return une nouvelle forme générée
     */
    private Forme genererForme() {
        int type = random.nextInt(3);

        switch (type) {
            case 0:
                return StrategyUtils.genererCercle(random);
            case 1:
                return StrategyUtils.genererRectangle(random);
            case 2:
                return StrategyUtils.genererTriangle(random);
            default:
                return null;
        }
    }

    /**
     * Retourne la liste des formes générées.
     *
     * @return liste de formes
     */
    @Override
    public List<Forme> getFormes() {
        return formes;
    }
}
