# Jeu de mémorisation de formes en 2D

Ce projet est un jeu de mémorisation de formes en 2D développé en Java.  
Le joueur observe un ensemble de formes (rectangles, cercles, triangles) affichées pendant un temps limité, puis doit les reproduire de mémoire dans une zone de dessin.  
Un système de score évalue la fidélité de la reproduction (position, taille, type de forme).

---

## 📚 Contexte

Ce projet a été réalisé dans le cadre du module **« Patrons de conception, interactions H-M »** de l’année universitaire **2024-2025**.

Il a pour objectifs :

- d’appliquer et approfondir les **patrons de conception** (MVC, Strategy, State, Command, Factory),
- de concevoir une **application interactive**,
- de proposer une architecture **modulaire, robuste et maintenable**.

---

## 👥 Équipe

- **DJEHA Wassim**  
- **KACED Louheb**  
- **HALIT Rafik**

**Encadrant :**  
- **MATHET Yann**

---

## 🧩 Fonctionnement du jeu

1. L’utilisateur démarre le jeu depuis la **fenêtre de démarrage**.
2. Il choisit les paramètres (mode de jeu, etc.).
3. Un ensemble de formes est affiché pendant un certain temps.
4. L’utilisateur doit ensuite **reproduire les formes** dans une zone de dessin.
5. Le système calcule un **score** basé sur :
   - la **position** des formes (60 % du score),
   - la **taille** des formes (40 % du score),
   - le **type** de la forme (cercle avec cercle, etc.).

Certains cas particuliers sont gérés :
- aucune forme dessinée ⇒ score nul,
- nombre de formes différent de la cible ⇒ score nul,
- chaque forme originale ne peut être associée qu’une seule fois.

---

## 🏗️ Architecture et design patterns

Le projet suit une architecture **MVC (Model–View–Controller)** et utilise plusieurs patrons de conception.

### 1. MVC

- **Model (`model`)**
  - Gère la logique métier (formes, score, stratégies de génération, etc.).
  - Classe principale : `ModeleJeu`.
  - Hérite de `AbstractModeleEcoutable` pour notifier les vues.

- **View (`vue`)**
  - Interface graphique utilisateur.
  - Classes principales :
    - `StartWindow` : fenêtre de démarrage.
    - `VueJeu` : vue principale du jeu (zone de dessin, boutons, affichage des formes et du score).

- **Controller (`controleur`)**
  - Gestion des interactions utilisateur (événements souris, boutons…).
  - Classe principale : `JeuController`.

---

### 2. Strategy

Package : `model.strategy`

Gère plusieurs **stratégies de génération de formes / modes de jeu** via l’interface `ModeleJeuStrategy` :

- `ModeleJeuStrategyAleatoire` : génération aléatoire de formes sans superposition.
- `ModeleJeuStrategySerialisation` : chargement / génération depuis des fichiers sérialisés.
- `ModeleJeuStrategyDeuxJoueurs` : mode deux joueurs (alternance dessin / mémorisation).
- `StrategyUtils` : méthodes utilitaires (vérification de superposition, génération aléatoire de formes…).

---

### 3. State

Package : `model.state`

Gère les **différents modes de création de formes** selon l’état courant :

- Interface `Mode` avec la méthode  
  `gererEvenement(MouseEvent e, TypeEvenement typeEvenement)`
- Enum `TypeEvenement` : `PRESSED`, `DRAGGED`, `RELEASED`.

Implémentations de `Mode` :

- `ModeCreationCercle`
- `ModeCreationRectangle`
- `ModeCreationTriangle`

Chaque mode interprète les événements souris pour créer la forme correspondante.

---

### 4. Command

Package : `model.command`

Permet d’implémenter **undo/redo** via le patron **Command**.

- Interface `Commande` :
  - `execute()`
  - `compensate()` (annulation de la commande)

Commandes concrètes :

- `AjouterFormeCommand` : ajout d’une forme.
- `SupprimerFormeCommand` : suppression d’une forme.

Gestionnaire :

- `GestionnaireCommande` : gère les piles d’**annulation** et de **rétablissement** (undo/redo).

---

### 5. Factory

Package : `model.factory`

Utilisation d’une **Abstract Factory** pour créer les modes d’interaction souris :

- Classe `ModeFactory`
  - Méthode :  
    `createMode(String type, ModeleJeu modele, int maxWidth, int maxHeight)`

Types gérés :

- `"Cercle"` → `ModeCreationCercle`
- `"Rectangle"` → `ModeCreationRectangle`
- `"Triangle"` → `ModeCreationTriangle`

Le contrôleur (`JeuController`) utilise `ModeFactory` pour configurer dynamiquement le mode courant selon le type de forme choisi par l’utilisateur.

---

## 📁 Structure du projet (résumé)

```text
src/
├── controleur/
│   ├── AbstractModeleEcoutable.java
│   ├── EcouteurModele.java
│   ├── JeuController.java
│   └── ModeleEcoutable.java
├── model/
│   ├── ModeleJeu.java
│   ├── command/
│   ├── factory/
│   ├── formes/
│   ├── state/
│   └── strategy/
└── vue/
    ├── StartWindow.java
    └── VueJeu.java
