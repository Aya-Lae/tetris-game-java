# 🎮 Tetris Game - Java Edition

## 📌 Description
Classic Tetris game implementation in Java using object-oriented programming principles and Swing for the graphical user interface.

## 🎯 Objectif du Projet
Projet académique visant à maîtriser les concepts de programmation orientée objet (POO) en développant un jeu complet avec interface graphique, gestion d'événements et logique de jeu complexe.

## 🛠️ Technologies Utilisées
- **Java** - Langage principal
- **Swing** - Interface graphique (GUI)
- **AWT** - Gestion des événements
- **Java Collections Framework**

## ✨ Fonctionnalités

- ✅ Génération aléatoire de pièces (Tetrominos)
- ✅ Rotation des pièces (90°, 180°, 270°)
- ✅ Déplacement fluide (gauche, droite, bas)
- ✅ Détection de collision
- ✅ Suppression de lignes complètes
- ✅ Système de score
- ✅ Augmentation progressive de la vitesse
- ✅ Game Over et restart
- ✅ Aperçu de la prochaine pièce
- ✅ Contrôles clavier intuitifs

## 🎮 Contrôles

- **Flèche Gauche** ← : Déplacer à gauche
- **Flèche Droite** → : Déplacer à droite
- **Flèche Bas** ↓ : Descente rapide
- **Flèche Haut** ↑ : Rotation
- **Espace** : Drop instantané
- **P** : Pause
- **R** : Restart

## 🏗️ Architecture & Concepts POO

### Classes Principales
- **`TetrisGame`** - Classe principale, gestion du jeu
- **`TetrisBoard`** - Plateau de jeu et logique
- **`Tetromino`** - Représentation des pièces
- **`Block`** - Unité de base des pièces
- **`GamePanel`** - Affichage graphique
- **`ScoreManager`** - Gestion du score

### Principes POO appliqués
- ✅ **Encapsulation** - Attributs privés, getters/setters
- ✅ **Héritage** - Hiérarchie de classes pour les pièces
- ✅ **Polymorphisme** - Différents types de Tetrominos
- ✅ **Abstraction** - Interfaces pour les composants
- ✅ **Composition** - Assemblage de classes

## 🚀 Installation & Lancement

### Prérequis
- Java JDK 8 ou supérieur
- Eclipse IDE (ou tout autre IDE Java)

### Compilation & Exécution
```bash
# Compiler
javac -d bin src/*.java

# Exécuter
java -cp bin TetrisGame
```

### Depuis Eclipse
1. Importer le projet
2. Clique droit sur `TetrisGame.java`
3. **Run As** → **Java Application**

## 📊 Logique du Jeu

### Algorithme de détection de collision
```java
// Vérifie si la pièce peut se déplacer
boolean checkCollision(int newX, int newY, int[][] shape) {
    // Parcourir la forme de la pièce
    // Vérifier les limites du plateau
    // Vérifier les collisions avec d'autres blocs
}
```

### Système de scoring
- Ligne simple: 100 points
- Double ligne: 300 points
- Triple ligne: 500 points
- Tetris (4 lignes): 800 points
- Bonus de vitesse selon le niveau

## 🎓 Compétences Développées

- Programmation Orientée Objet (POO)
- Design patterns (MVC, Observer)
- Gestion d'événements utilisateur
- Thread management (timer pour la descente automatique)
- Algorithmes de collision et rotation
- Interface graphique avec Swing
- Gestion de la logique de jeu complexe
- Debugging et tests

## 🔮 Améliorations Futures

- [ ] Sauvegarde des high scores
- [ ] Niveaux de difficulté
- [ ] Effets sonores et musique
- [ ] Mode multijoueur
- [ ] Thèmes personnalisables
- [ ] Power-ups spéciaux
- [ ] Version mobile (Android)

## 📚 Contexte Académique

Projet réalisé à l'**ENSA Berrechid** dans le cadre du cycle ingénieur en Génie Informatique, pour approfondir la maîtrise de Java et des principes de programmation orientée objet.

## 👨‍💻 Auteur

**Aya Laaouine**  
Étudiante Ingénieur en Informatique - ENSA Berrechid  
- GitHub: [@Aya-Lae](https://github.com/Aya-Lae)
- LinkedIn: [Aya Laaouine](https://linkedin.com/in/aya-laaouine830222360)
- Email: ayalaaouine2@gmail.com

## 📸 Screenshots

[Ajoute des captures d'écran du jeu ici si tu en as]

## 📄 License

Projet développé à des fins éducatives.

---