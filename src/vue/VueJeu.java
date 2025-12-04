package vue;

import javax.swing.*;
import java.awt.*;
import java.awt.Rectangle;
import java.awt.event.*;
import model.*;
import model.formes.*;
import model.state.TypeEvenement;
import model.strategy.ModeleJeuStrategyDeuxJoueurs;
import controleur.*;
import java.util.List;

/**
 * Classe représentant la vue principale du jeu de mémorisation de formes.
 * Elle gère l'affichage graphique et l'interaction utilisateur.
 */
public class VueJeu extends JFrame implements EcouteurModele {
    /** Largeur du panneau de jeu */
    public static final int LARGEUR_PANNEAU = 1000;
    /** Hauteur du panneau de jeu */
    public static final int HAUTEUR_PANNEAU = 600;
    /** Durée de la phase de mémorisation en millisecondes */
    private static final int DUREE_PHASE_MEMOIRE_MS = 5000;
    /** Intervalle de mise à jour de la barre de progression */
    private static final int INTERVALLE_TIMER_MS = 100;

    private JPanel panelJeu;
    private ModeleJeu modele;
    private JeuController jeuController;
    private JButton btnDémarrer, btnAnnuler, btnCercle, btnRectangle, btnValider, btnRetablir, btnRejouer, btnTriangle;
    private JLabel lblInfoJoueur;
    private JProgressBar barreMemoire;
    private Timer timerProgression;

    /**
     * Constructeur de la vue du jeu
     * @param modele Le modèle du jeu à afficher
     */
    public VueJeu(ModeleJeu modele) {
        this.modele = modele;
        this.jeuController = new JeuController(modele);
        this.modele.addEcouteur(this);

        setTitle("Jeu de Mémorisation");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setResizable(false);

        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        initUI();
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    /**
     * Initialise l'interface utilisateur
     */
    private void initUI() {
        initPanelJeu();
        initPanelControl();
    }

    /**
     * Initialise le panneau de jeu principal
     */
    private void initPanelJeu() {
        panelJeu = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Fond sombre avec effet dégradé
                GradientPaint gp = new GradientPaint(
                        0, 0, new Color(30, 35, 45),
                        getWidth(), getHeight(), new Color(20, 25, 35));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());

                // Bordure stylisée
                g2d.setColor(new Color(80, 140, 200, 50));
                g2d.setStroke(new BasicStroke(3));
                g2d.drawRoundRect(5, 5, getWidth() - 10, getHeight() - 10, 20, 20);

                if (modele.isPhaseMemoire())
                    dessinerFormes(g2d, modele.getFormesGeneres());
                dessinerFormes(g2d, modele.getFormesJoueur());
                if (modele.getFormeTemporaire() != null)
                    modele.getFormeTemporaire().dessiner(g2d);
            }
        };
        panelJeu.setPreferredSize(new Dimension(LARGEUR_PANNEAU, HAUTEUR_PANNEAU));

        panelJeu.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (modele.isJeuEnCours())
                    jeuController.gererMouseEvent(e, TypeEvenement.PRESSED);
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                if (modele.isJeuEnCours())
                    jeuController.gererMouseEvent(e, TypeEvenement.RELEASED);
            }
        });

        panelJeu.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                if (modele.isJeuEnCours())
                    jeuController.gererMouseEvent(e, TypeEvenement.DRAGGED);
            }
        });

        add(panelJeu, BorderLayout.CENTER);
    }

    /**
     * Initialise le panneau de contrôle avec les boutons
     */
    private void initPanelControl() {
        JPanel panelControl = new JPanel();
        panelControl.setLayout(new BoxLayout(panelControl, BoxLayout.Y_AXIS));
        panelControl.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        panelControl.setBackground(new Color(35, 40, 50));

        lblInfoJoueur = new JLabel("", SwingConstants.CENTER);
        lblInfoJoueur.setFont(loadCustomFont("fonts/Orbitron-Medium.ttf", 14f));
        lblInfoJoueur.setForeground(new Color(220, 220, 220));
        lblInfoJoueur.setBorder(BorderFactory.createEmptyBorder(5, 0, 10, 0));
        lblInfoJoueur.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblInfoJoueur.setBorder(BorderFactory.createEmptyBorder(5, 0, 10, 0));

        // Panel des boutons principaux (démarrage/rejouer)
        JPanel startPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        startPanel.setOpaque(false);

        btnDémarrer = createControlButton("DÉMARRER", e -> {
            if (!modele.isJeuEnCours())
                modele.demarrerNouvellePartie();
            else if (modele.isModeDeuxJoueurs())
                modele.demarrerJeu();
        });
        btnRejouer = createControlButton("REJOUER", e -> modele.demarrerNouvellePartie());

        startPanel.add(btnDémarrer);
        startPanel.add(btnRejouer);

        // Panel des boutons de formes
        JPanel shapePanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        shapePanel.setOpaque(false);

        btnCercle = createShapeButton("CERCLE",
                e -> jeuController.configureModeWithFactory("Cercle", panelJeu.getWidth(), panelJeu.getHeight()));
        btnRectangle = createShapeButton("RECTANGLE",
                e -> jeuController.configureModeWithFactory("Rectangle", panelJeu.getWidth(), panelJeu.getHeight()));
        btnTriangle = createShapeButton("TRIANGLE",
                e -> jeuController.configureModeWithFactory("Triangle", panelJeu.getWidth(), panelJeu.getHeight()));

        shapePanel.add(btnCercle);
        shapePanel.add(btnRectangle);
        shapePanel.add(btnTriangle);

        // Panel des boutons d'actions
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        actionPanel.setOpaque(false);

        btnAnnuler = createControlButton("ANNULER", e -> modele.annulerAction());
        btnRetablir = createControlButton("RÉTABLIR", e -> modele.retablirAction());
        btnValider = createControlButton("VALIDER", e -> modele.validerEtape());

        actionPanel.add(btnAnnuler);
        actionPanel.add(btnRetablir);
        actionPanel.add(btnValider);

        // Bouton retour
        JButton btnAccueil = createExitButton("RETOUR À L'ACCUEIL", e -> {
            int choix = JOptionPane.showConfirmDialog(
                    this,
                    "<html><div style='text-align: center;'>Voulez-vous vraiment revenir à l'accueil ?<br>Toute progression sera perdue.</div></html>",
                    "Confirmation",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);
            if (choix == JOptionPane.YES_OPTION) {
                this.dispose();
                new StartWindow();
            }
        });

        JPanel exitPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        exitPanel.setOpaque(false);
        exitPanel.add(btnAccueil);

        // Barre de progression
        barreMemoire = new JProgressBar(0, 100);
        barreMemoire.setValue(0);
        UIManager.put("nimbusOrange", new Color(51, 153, 255));
        barreMemoire.setForeground(new Color(51, 153, 255));
        barreMemoire.setBackground(new Color(20, 20, 30));
        barreMemoire.setPreferredSize(new Dimension(250, 20));
        barreMemoire.setStringPainted(false);
        barreMemoire.setVisible(false);

        JPanel panelBarre = new JPanel();
        panelBarre.setOpaque(false);
        panelBarre.add(barreMemoire);

        panelControl.add(panelBarre);
        panelControl.add(lblInfoJoueur);
        panelControl.add(startPanel);
        panelControl.add(shapePanel);
        panelControl.add(actionPanel);
        panelControl.add(Box.createVerticalStrut(10));
        panelControl.add(exitPanel);

        add(panelControl, BorderLayout.SOUTH);
    }

    /**
     * Crée un bouton de contrôle stylisé
     * @param text Le texte du bouton
     * @param action L'action à exécuter
     * @return Le bouton créé
     */
    private JButton createControlButton(String text, ActionListener action) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                if (getModel().isEnabled()) {
                    if (getModel().isRollover()) {
                        g2.setColor(new Color(70, 100, 150));
                    } else {
                        g2.setColor(new Color(50, 60, 80));
                    }
                } else {
                    g2.setColor(new Color(40, 45, 55));
                }

                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);

                // Bordure
                if (getModel().isEnabled()) {
                    g2.setColor(new Color(120, 160, 200, 80));
                    g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 10, 10);
                }

                // Texte
                g2.setColor(getModel().isEnabled() ? Color.WHITE : new Color(150, 150, 150));
                FontMetrics fm = g2.getFontMetrics();
                Rectangle r = getBounds();
                String text = getText();
                g2.drawString(text,
                        (r.width - fm.stringWidth(text)) / 2,
                        (r.height - fm.getHeight()) / 2 + fm.getAscent());

                g2.dispose();
            }
        };

        button.setFont(loadCustomFont("fonts/Orbitron-Medium.ttf", 12f));
        button.setPreferredSize(new Dimension(120, 40));
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.addActionListener(action);

        return button;
    }

    /**
     * Crée un bouton de forme stylisé
     * @param text Le texte du bouton
     * @param action L'action à exécuter
     * @return Le bouton créé
     */
    private JButton createShapeButton(String text, ActionListener action) {
        JButton button = createControlButton(text, action);
        button.setPreferredSize(new Dimension(100, 35));
        button.setFont(loadCustomFont("fonts/Orbitron-Medium.ttf", 11f));
        return button;
    }

    /**
     * Crée un bouton de sortie stylisé
     * @param text Le texte du bouton
     * @param action L'action à exécuter
     * @return Le bouton créé
     */
    private JButton createExitButton(String text, ActionListener action) {
        JButton button = createControlButton(text, action);
        button.setForeground(new Color(220, 100, 100));
        button.setPreferredSize(new Dimension(180, 35));
        return button;
    }

    /**
     * Charge une police personnalisée
     * @param path Chemin de la police
     * @param size Taille de la police
     * @return La police chargée ou une police par défaut en cas d'erreur
     */
    private Font loadCustomFont(String path, float size) {
        try {
            Font customFont = Font.createFont(Font.TRUETYPE_FONT, getClass().getResourceAsStream(path));
            return customFont.deriveFont(size);
        } catch (Exception e) {
            return new Font("Segoe UI", Font.BOLD, (int) size);
        }
    }

    /**
     * Dessine les formes sur le panneau
     * @param g Le contexte graphique
     * @param formes La liste des formes à dessiner
     */
    private void dessinerFormes(Graphics g, List<Forme> formes) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        for (Forme forme : formes) {
            forme.dessiner(g2d);
        }
    }

    /**
     * Met à jour l'état des boutons en fonction du modèle
     */
    private void mettreAJourBoutons() {
        boolean deuxJoueurs = modele.isModeDeuxJoueurs();
        boolean creation = modele.isPhaseCreation();
        boolean memoire = modele.isPhaseMemoire();
        boolean jeuActif = modele.isJeuEnCours();

        boolean formesActives = jeuActif && !memoire;
        btnCercle.setEnabled(formesActives);
        btnRectangle.setEnabled(formesActives);
        btnTriangle.setEnabled(formesActives);

        boolean validerActif = jeuActif && !memoire &&
                (!deuxJoueurs || (creation && modele.getFormesJoueur().size() == 4) || !creation);
        btnValider.setEnabled(validerActif);

        btnAnnuler.setEnabled(jeuActif && !memoire);
        btnRetablir.setEnabled(jeuActif && !memoire);

        btnDémarrer.setEnabled(!jeuActif || (deuxJoueurs && !creation && !memoire));
        btnRejouer.setEnabled(!jeuActif);
    }

    /**
     * Lance la barre de progression pendant la phase de mémorisation
     */
    private void lancerProgressionMemoire() {
        if (timerProgression != null && timerProgression.isRunning())
            timerProgression.stop();

        barreMemoire.setVisible(true);
        barreMemoire.setValue(0);

        int pas = 100 * INTERVALLE_TIMER_MS / DUREE_PHASE_MEMOIRE_MS;

        timerProgression = new Timer(INTERVALLE_TIMER_MS, new ActionListener() {
            int progression = 0;

            @Override
            public void actionPerformed(ActionEvent e) {
                progression += pas;
                barreMemoire.setValue(Math.min(progression, 100));
                if (progression >= 100) {
                    timerProgression.stop();
                    barreMemoire.setVisible(false);
                }
            }
        });

        timerProgression.start();
    }

    /**
     * Méthode appelée lorsque le modèle est mis à jour
     */
    @Override
    public void modeleMisAJour() {
        mettreAJourBoutons();

        if (modele.isModeDeuxJoueurs()) {
            ModeleJeuStrategyDeuxJoueurs strategie = (ModeleJeuStrategyDeuxJoueurs) modele.getStrategie();
            String message = modele.isPhaseCreation()
                    ? "<html><b>JOUEUR " + (strategie.estTourJoueur1() ? "1" : "2") + "</b> - Créez 4 formes</html>"
                    : "<html><b>JOUEUR " + (!strategie.estTourJoueur1() ? "1" : "2")
                            + "</b> - Reproduisez les formes</html>";
            lblInfoJoueur.setText(message);
        } else {
            lblInfoJoueur.setText("");
        }
        if (modele.isPhaseMemoire()) {
            lancerProgressionMemoire();
        }

        panelJeu.repaint();
    }
}