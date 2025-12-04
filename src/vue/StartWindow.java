package vue;

import javax.swing.*;
import java.awt.*;
import model.*;
import model.strategy.*;

/**
 * Fenêtre de démarrage du jeu proposant différents modes de jeu.
 * Affiche une interface utilisateur moderne avec des boutons stylisés
 * permettant de choisir entre : Partie Sérialisée, Partie Aléatoire, ou Mode 2 Joueurs.
 */
public class StartWindow extends JFrame {

    private JButton btnSerialisation;
    private JButton btnAleatoire;
    private JButton btnDeuxJoueurs;

    /**
     * Constructeur de la fenêtre de démarrage.
     * Initialise l'interface graphique et configure les boutons et les actions.
     */
    public StartWindow() {
        setTitle("Menu Principal - Jeu de Mémorisation");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        setResizable(false);

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Panel principal avec fond moderne
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Dégradé de fond
                GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(35, 43, 56), 
                    getWidth(), getHeight(), new Color(25, 30, 40)
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
                
                // Effet de lumière subtile
                g2d.setColor(new Color(255, 255, 255, 10));
                g2d.fillOval(getWidth() / 2 - 150, -100, 500, 300);
            }
        };
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        // Titre principal
        JLabel titleLabel = new JLabel("Jeu de Mémorisation de Formes", SwingConstants.CENTER);
        titleLabel.setFont(loadCustomFont("fonts/Rajdhani-Bold.ttf", 35f));
        titleLabel.setForeground(new Color(220, 220, 220));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 60, 0));
        
        // Sous-titre
        JLabel subtitleLabel = new JLabel("Choisissez votre mode de jeu", SwingConstants.CENTER);
        subtitleLabel.setFont(loadCustomFont("fonts/Rajdhani-Medium.ttf", 18f));
        subtitleLabel.setForeground(new Color(180, 180, 180));
        subtitleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 40, 0));
        
        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setOpaque(false);
        titlePanel.add(titleLabel, BorderLayout.NORTH);
        titlePanel.add(subtitleLabel, BorderLayout.CENTER);
        
        mainPanel.add(titlePanel, BorderLayout.NORTH);

        // Panel contenant les boutons de mode de jeu
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(3, 1, 15, 20));
        buttonPanel.setOpaque(false);

        // Style partagé des boutons
        Font buttonFont = loadCustomFont("fonts/Orbitron-Medium.ttf", 18f);
        Color buttonColor = new Color(50, 60, 80);
        Color buttonHoverColor = new Color(70, 100, 150);
        Color buttonTextColor = new Color(240, 240, 240);

        btnSerialisation = createModernButton("Partie Sérialisée", buttonFont, buttonColor, buttonHoverColor, buttonTextColor);
        btnAleatoire = createModernButton("Partie Aléatoire", buttonFont, buttonColor, buttonHoverColor, buttonTextColor);
        btnDeuxJoueurs = createModernButton("Mode 2 Joueurs", buttonFont, buttonColor, buttonHoverColor, buttonTextColor);

        buttonPanel.add(btnSerialisation);
        buttonPanel.add(btnAleatoire);
        buttonPanel.add(btnDeuxJoueurs);

        mainPanel.add(buttonPanel, BorderLayout.CENTER);

        // Ajout des actions aux boutons
        btnSerialisation.addActionListener(e -> ouvrirVueJeu(new ModeleJeuStrategySerialisation()));
        btnAleatoire.addActionListener(e -> ouvrirVueJeu(new ModeleJeuStrategyAleatoire()));
        btnDeuxJoueurs.addActionListener(e -> ouvrirVueJeu(new ModeleJeuStrategyDeuxJoueurs()));

        setContentPane(mainPanel);
        setVisible(true);
    }

    /**
     * Crée un bouton moderne personnalisé avec un style arrondi et des effets au survol.
     *
     * @param text Texte du bouton.
     * @param font Police du texte.
     * @param bgColor Couleur de fond par défaut.
     * @param hoverColor Couleur de fond au survol.
     * @param textColor Couleur du texte.
     * @return Le bouton stylisé.
     */
    private JButton createModernButton(String text, Font font, Color bgColor, Color hoverColor, Color textColor) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Fond du bouton
                if (getModel().isRollover()) {
                    g2.setColor(hoverColor);
                } else {
                    g2.setColor(bgColor);
                }
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);

                // Bordure semi-transparente
                g2.setColor(new Color(255, 255, 255, 50));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 15, 15);

                // Texte centré
                g2.setColor(textColor);
                FontMetrics fm = g2.getFontMetrics();
                Rectangle r = getBounds();
                String texte = getText();
                g2.drawString(texte, 
                    (r.width - fm.stringWidth(texte)) / 2, 
                    (r.height - fm.getHeight()) / 2 + fm.getAscent());

                g2.dispose();
            }
        };

        button.setFont(font);
        button.setForeground(textColor);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));
        button.setPreferredSize(new Dimension(300, 60));

        return button;
    }

    /**
     * Charge une police personnalisée à partir d'un fichier.
     * Si une erreur survient, une police par défaut est utilisée.
     *
     * @param path Chemin vers le fichier de police.
     * @param size Taille souhaitée.
     * @return La police chargée ou une police de secours.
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
     * Ouvre la fenêtre de jeu correspondant au mode choisi.
     * 
     * @param strategie La stratégie de génération de formes.
     */
    private void ouvrirVueJeu(ModeleJeuStrategy strategie) {
        ModeleJeu modele = new ModeleJeu(strategie);
        new VueJeu(modele);
        this.dispose();
    }

    /**
     * Point d'entrée de l'application.
     * Lance la fenêtre principale du jeu.
     *
     * @param args Arguments de ligne de commande.
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new StartWindow();
        });
    }
}
