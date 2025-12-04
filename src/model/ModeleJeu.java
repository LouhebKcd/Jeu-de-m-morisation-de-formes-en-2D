package model;

import javax.swing.JOptionPane;
import controleur.*;
import model.command.*;
import model.formes.*;
import model.strategy.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/**
 * Classe principale gérant la logique du jeu.
 * Supporte le mode solo ainsi que le mode deux joueurs basé sur la mémoire et la reproduction de formes.
 */
public class ModeleJeu extends AbstractModeleEcoutable {

    private static final int DUREE_AFFICHAGE = 5000;

    private ModeleJeuStrategy strategie;
    private GestionnaireCommande gestionnaireCommande;
    private ScoreEvaluator scoreEvaluator;
    private Timer timer;
    private List<Forme> formesGeneres, formesJoueur;
    private Forme formeTemporaire;
    private int nombre_manches;

    private boolean memorisationEnCours, verrouillageInteraction, jeuEnCours = false, modeDeuxJoueurs, phaseCreation;
    private int nombreParties = 0;
    private double totalScoreJ1 = 0, totalScoreJ2 = 0;

    /**
     * Constructeur principal du modèle.
     * 
     * @param strategie La stratégie de génération de formes à utiliser.
     */
    public ModeleJeu(ModeleJeuStrategy strategie) {
        this.strategie = strategie;
        this.modeDeuxJoueurs = strategie instanceof ModeleJeuStrategyDeuxJoueurs;
        this.formesGeneres = new ArrayList<>();
        this.formesJoueur = new ArrayList<>();
        this.formeTemporaire = null;
        this.memorisationEnCours = false;
        this.verrouillageInteraction = true;
        this.timer = new Timer();
        this.gestionnaireCommande = new GestionnaireCommande();
        this.scoreEvaluator = new ScoreEvaluator();
        this.phaseCreation = true;
    }

    /**
     * Lance le jeu : initialise et commence une nouvelle phase.
     */
    public void demarrerJeu() {
        if (nombreParties == 0 && nombre_manches == 0) {
            String[] options = {"2 manches", "4 manches", "10 manches"};
            int choix = JOptionPane.showOptionDialog(null, 
                "Choisissez le nombre de manches", 
                "Nombre de manches", 
                JOptionPane.DEFAULT_OPTION, 
                JOptionPane.INFORMATION_MESSAGE, 
                null, 
                options, 
                options[0]);
    
            if (choix == 0) {
                nombre_manches = 2;
            } else if (choix == 1) {
                nombre_manches = 4;
            } else if (choix == 2) {
                nombre_manches = 10;
            }
        }
        
        if (memorisationEnCours)
            return;

        gestionnaireCommande.vider();
        formesJoueur.clear();

        if (modeDeuxJoueurs) {
            gererDemarrageDeuxJoueurs();
        } else {
            gererDemarrageSolo();
        }

        fireChange();
    }

    /**
     * Gère le démarrage de la phase dans le mode deux joueurs.
     */
    private void gererDemarrageDeuxJoueurs() {
        ModeleJeuStrategyDeuxJoueurs strategie2J = (ModeleJeuStrategyDeuxJoueurs) strategie;
        if (phaseCreation) {
            preparerPhaseCreationDeuxJoueurs();
        } else {
            preparerPhaseMemoireDeuxJoueurs(strategie2J);
        }
    }

    /**
     * Prépare la phase de création pour le joueur actif.
     */
    private void preparerPhaseCreationDeuxJoueurs() {
        formesGeneres.clear();
        memorisationEnCours = false;
        verrouillageInteraction = false;
    }

    /**
     * Prépare la phase mémoire en affichant les formes du joueur précédent.
     * 
     * @param strategie2J stratégie utilisée pour le mode deux joueurs.
     */
    private void preparerPhaseMemoireDeuxJoueurs(ModeleJeuStrategyDeuxJoueurs strategie2J) {
        formesGeneres = new ArrayList<>(strategie2J.getFormes());
        lancerPhaseMemoire();
    }

    /**
     * Gère le démarrage d'une nouvelle manche en mode solo.
     */
    private void gererDemarrageSolo() {
        strategie.genererFormes();
        formesGeneres = new ArrayList<>(strategie.getFormes());
        lancerPhaseMemoire();
    }

    /**
     * Lance la phase d'observation des formes pour mémorisation.
     */
    private void lancerPhaseMemoire() {
        memorisationEnCours = true;
        verrouillageInteraction = true;
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                memorisationEnCours = false;
                verrouillageInteraction = false;
                fireChange();
            }
        }, DUREE_AFFICHAGE);
    }

    /**
     * Initialise une nouvelle partie complète.
     */
    public void demarrerNouvellePartie() {
        totalScoreJ1 = 0;
        totalScoreJ2 = 0;
        nombreParties = 0;
        jeuEnCours = true;
        phaseCreation = true;
        reinitialiser();
        demarrerJeu();
    }

    /**
     * Valide une étape et passe à la suivante ou termine la partie.
     */
    public void validerEtape() {
        if (modeDeuxJoueurs) {
            validerEtapeDeuxJoueurs();
        } else {
            validerEtapeSolo();
        }

        reinitialiser();

        if (jeuEnCours) {
            demarrerJeu();
        } else {
            fireChange();
        }
    }

    /**
     * Valide une étape dans le mode deux joueurs.
     */
    private void validerEtapeDeuxJoueurs() {
        ModeleJeuStrategyDeuxJoueurs strategie2J = (ModeleJeuStrategyDeuxJoueurs) strategie;

        if (phaseCreation) {
            if (!verifierFormesCreation())
                return;
            strategie2J.enregistrerFormes(new ArrayList<>(formesJoueur));
            phaseCreation = false;
            informerChangementDeJoueur();
        } else {
            enregistrerScoreDeuxJoueurs(strategie2J);
            strategie2J.changerJoueur();
            phaseCreation = true;
        }

        if (isFinPartie()) {
            terminerPartieDeuxJoueurs();
        }
    }

    /**
     * Vérifie que le nombre correct de formes a été créé par le joueur.
     * 
     * @return true si le nombre de formes est correct, sinon false.
     */
    private boolean verifierFormesCreation() {
        if (formesJoueur.size() != 4) {
            JOptionPane.showMessageDialog(null,
                    "Vous devez créer exactement 4 formes",
                    "Erreur",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    /**
     * Affiche un message pour indiquer le changement de joueur.
     */
    private void informerChangementDeJoueur() {
        JOptionPane.showMessageDialog(null,
                "Maintenant l'autre joueur doit mémoriser et reproduire ces formes",
                "Changement de joueur",
                JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Enregistre le score du joueur après une phase de mémorisation.
     * 
     * @param strategie2J stratégie deux joueurs en cours.
     */
    private void enregistrerScoreDeuxJoueurs(ModeleJeuStrategyDeuxJoueurs strategie2J) {
        double score = evaluerScore();
        if (strategie2J.estTourJoueur1()) {
            totalScoreJ2 += score;
        } else {
            totalScoreJ1 += score;
        }

        JOptionPane.showMessageDialog(null,
                "Score du " + (strategie2J.estTourJoueur1() ? "Joueur 2" : "Joueur 1") +
                        " pour cette manche : " + score,
                "Score",
                JOptionPane.INFORMATION_MESSAGE);

        nombreParties++;
    }

    /**
     * Termine la partie en mode deux joueurs et affiche le gagnant.
     */
    private void terminerPartieDeuxJoueurs() {
        jeuEnCours = false;
        String message = String.format(
                "Score final:\nJoueur 1: %.2f\nJoueur 2: %.2f\n%s",
                totalScoreJ1,
                totalScoreJ2,
                totalScoreJ1 > totalScoreJ2 ? "Joueur 1 gagne!"
                        : totalScoreJ2 > totalScoreJ1 ? "Joueur 2 gagne!" : "Égalité!");
        JOptionPane.showMessageDialog(null, message, "Résultat final", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Valide une étape dans le mode solo, calcule et affiche le score.
     */
    private void validerEtapeSolo() {
        double score = evaluerScore();
        totalScoreJ1 += score;
        nombreParties++;

        JOptionPane.showMessageDialog(null,
                "Score pour l'ensemble " + nombreParties + "/" + nombre_manches +" : " + score,
                "Score actuel",
                JOptionPane.INFORMATION_MESSAGE);

        if (isFinPartie()) {
            jeuEnCours = false;
            JOptionPane.showMessageDialog(null,
                    "Votre score final est : " + (totalScoreJ1 / nombre_manches),
                    "Score de la Partie",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    /**
     * Indique si la partie est terminée.
     * 
     * @return true si toutes les étapes ont été jouées.
     */
    public boolean isFinPartie() {
        return nombreParties >= nombre_manches;
    }

    public boolean isJeuEnCours() {
        return jeuEnCours;
    }

    public boolean isPhaseMemoire() {
        return memorisationEnCours;
    }

    public boolean estInteractionVerrouillee() {
        return verrouillageInteraction;
    }

    public boolean isModeDeuxJoueurs() {
        return modeDeuxJoueurs;
    }

    public boolean isPhaseCreation() {
        return phaseCreation;
    }

    /**
     * Ajoute une nouvelle forme à la liste des formes du joueur.
     * 
     * @param forme La forme à ajouter.
     */
    public void ajouterForme(Forme forme) {
        if (modeDeuxJoueurs && phaseCreation && formesJoueur.size() >= 4) {
            JOptionPane.showMessageDialog(null,
                    "Vous ne pouvez pas créer plus de 4 formes",
                    "Limite atteinte",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        gestionnaireCommande.executer(new AjouterFormeCommand(this, forme));
        fireChange();
    }

    /**
     * Supprime une forme de la liste.
     * 
     * @param forme La forme à supprimer.
     */
    public void supprimerForme(Forme forme) {
        gestionnaireCommande.executer(new SupprimerFormeCommand(this, forme));
        fireChange();
    }

    /**
     * Annule la dernière action effectuée.
     */
    public void annulerAction() {
        gestionnaireCommande.annuler();
        fireChange();
    }

    /**
     * Rétablit une action précédemment annulée.
     */
    public void retablirAction() {
        gestionnaireCommande.retablir();
        fireChange();
    }

    /**
     * Définit une forme temporaire pour affichage ou manipulation.
     * 
     * @param forme La forme temporaire.
     */
    public void setFormeTemporaire(Forme forme) {
        this.formeTemporaire = forme;
        fireChange();
    }

    /**
     * Retourne la forme temporaire en cours.
     * 
     * @return La forme temporaire.
     */
    public Forme getFormeTemporaire() {
        return this.formeTemporaire;
    }

    /**
     * Calcule le score basé sur la comparaison des formes mémorisées et recréées.
     * 
     * @return le score calculé.
     */
    public double evaluerScore() {
        return scoreEvaluator.calculerScore(formesGeneres, formesJoueur, 600, 400);
    }

    public List<Forme> getFormesGeneres() {
        return formesGeneres;
    }

    public List<Forme> getFormesJoueur() {
        return formesJoueur;
    }

    public ModeleJeuStrategy getStrategie() {
        return strategie;
    }

    /**
     * Vérifie si une forme donnée chevauche une des formes existantes.
     * 
     * @param nouvelleForme Forme à tester.
     * @return true si une superposition est détectée, sinon false.
     */
    public boolean verifierSuperposition(Forme nouvelleForme) {
        for (Forme f : formesJoueur) {
            if (nouvelleForme.intersecte(f)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Réinitialise l'état interne du modèle pour une nouvelle phase de jeu.
     */
    public void reinitialiser() {
        if (timer != null) {
            timer.cancel();
            timer.purge();
        }
        timer = new Timer();
        formesGeneres.clear();
        formesJoueur.clear();
        memorisationEnCours = false;
        verrouillageInteraction = true;
        gestionnaireCommande.vider();

        if (!modeDeuxJoueurs) {
            phaseCreation = true;
        }

        fireChange();
    }
}
