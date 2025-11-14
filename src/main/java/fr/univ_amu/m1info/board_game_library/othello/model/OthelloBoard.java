package fr.univ_amu.m1info.board_game_library.othello.model;

import java.util.ArrayList;
import java.util.List;


public class OthelloBoard {
    // ========== CONSTANTES PUBLIQUES ==========
    /** Représente une case vide sur le plateau */
    public static final int EMPTY = 0;

    /** Représente un pion blanc */
    public static final int WHITE = 1;

    /** Représente un pion noir */
    public static final int BLACK = 2;

    /** Taille du plateau (8x8 pour Othello) */
    public static final int BOARD_SIZE = 8;


    // ========== ATTRIBUTS PRIVÉS (ENCAPSULATION) ==========
    /**
     * Tableau representant l'état du plateau
     * plateau[ligne][colonne] contient EMPTY, WHITE ou BLACK
     */
    private final int[][] plateau;

    /** Joueur courant (BLACK ou WHITE) */
    private int joueurCourant;

    /** Liste des observateurs à notifier lors des changements */
    private final List<OthelloBoardObserver> observateurs;

    // ========== CONSTRUCTEUR ==========

    public OthelloBoard() {
        this.plateau = new int[BOARD_SIZE][BOARD_SIZE];
        this.joueurCourant = BLACK;
        this.observateurs = new ArrayList<>();
        initialiserPlateau();
    }

    // ========== INITIALISATION DU PLATEAU ==========
    /**
     * Initialise le plateau avec les pions de depart.
     */
    public void initialiserPlateau() {
        // Vider toutes les cases
        for (int ligne = 0; ligne < BOARD_SIZE; ligne++) {
            for (int colonne = 0; colonne < BOARD_SIZE; colonne++) {
                plateau[ligne][colonne] = EMPTY;
            }
        }

        // Placer les quatre pions initiaux au centre du plateau
        plateau[3][3] = WHITE;
        plateau[3][4] = BLACK;
        plateau[4][3] = BLACK;
        plateau[4][4] = WHITE;

        // Notifier les observateurs du changement
        notifierObservateurs();
    }

    // ========== GESTION DU JOUEUR COURANT ==========
    /**
     * Récupère le joueur courant.
     */
    public int getJoueurCourant() {
        return joueurCourant;
    }

    /**
     * Change le joueur courant et notifie les observateurs du changement..
     */
    public void changerJoueur() {
        joueurCourant = (joueurCourant == BLACK) ? WHITE : BLACK;
        notifierObservateurs();
    }

    // ========== ACCÈS AU PLATEAU (API PUBLIQUE) ==========
    /**
     * Récupère le contenu d'une case du plateau.
     */
    public int getPion(int ligne, int colonne) {
        if (!estPositionValide(ligne, colonne)) {
            return EMPTY;
        }
        return plateau[ligne][colonne];
    }

    /**
     * Retourne une copie défensive du plateau.
     */
    public int[][] getPlateauCopie() {
        int[][] copie = new int[BOARD_SIZE][BOARD_SIZE];
        for (int ligne = 0; ligne < BOARD_SIZE; ligne++) {
            System.arraycopy(plateau[ligne], 0, copie[ligne], 0, BOARD_SIZE);
        }
        return copie;
    }

    /**
     * Compte le nombre de pions d'un joueur sur le plateau.
     * Utile pour afficher le score et déterminer le gagnant.
     */
    public int compterPions(int joueur) {
        int compteur = 0;
        for (int ligne = 0; ligne < BOARD_SIZE; ligne++) {
            for (int colonne = 0; colonne < BOARD_SIZE; colonne++) {
                if (plateau[ligne][colonne] == joueur) {
                    compteur++;
                }
            }
        }
        return compteur;
    }

    // ========== MÉTHODES UTILITAIRES PROTÉGÉES ==========
    /**
     * Vérifie si une position est valide sur le plateau.
     * Une position est valide si elle est dans les limites du plateau (0-7).
     */
    protected boolean estPositionValide(int ligne, int colonne) {
        return ligne >= 0 && ligne < BOARD_SIZE &&
                colonne >= 0 && colonne < BOARD_SIZE;
    }

    /**
     * Retourne l'adversaire du joueur donné.
     */
    protected int getAdversaire(int joueur) {
        return (joueur == BLACK) ? WHITE : BLACK;
    }

    /**
     * Place un pion sur le plateau à la position spécifiée.
     * Méthode protégée utilisée par les sous-classes ou les stratégies de jeu.
     * Notifie les observateurs après le placement.
     */
    protected void placerPion(int ligne, int colonne, int joueur) {
        if (estPositionValide(ligne, colonne)) {
            plateau[ligne][colonne] = joueur;
            notifierObservateurs();
        }
    }

    /**
     * Retire un pion du plateau (remet la case à EMPTY).
     * Utilisé pour l'annulation de coups ou des opérations spéciales.
     */
    protected void retirerPion(int ligne, int colonne) {
        if (estPositionValide(ligne, colonne)) {
            plateau[ligne][colonne] = EMPTY;
            notifierObservateurs();
        }
    }

    // ========== PATTERN OBSERVER (SOLID - D) ==========
    /**
     * Ajoute un observateur qui sera notifié des changements du plateau.

     */
    public void ajouterObservateur(OthelloBoardObserver observateur) {
        if (observateur != null && !observateurs.contains(observateur)) {
            observateurs.add(observateur);
        }
    }

    /**
     * Retire un observateur de la liste.
     *
     * @param observateur l'observateur à retirer
     */
    public void retirerObservateur(OthelloBoardObserver observateur) {
        observateurs.remove(observateur);
    }

    /**
     * Notifie tous les observateurs d'un changement du plateau.
     * Permet une mise à jour automatique de la vue.
     */
    protected void notifierObservateurs() {
        for (OthelloBoardObserver observateur : observateurs) {
            observateur.onBoardChanged();
        }
    }

    // ========== MÉTHODES À IMPLÉMENTER (EXTENSION FUTURE) ==========
    /*
     public boolean estCoupValide(int ligne, int colonne, int joueur) {
        // On va l'implementer
        // Vérifications nécessaires :
        // 1. La case doit être vide
        // 2. Au moins un pion adverse doit pouvoir être retourné
        return false;
    }

    public boolean jouerCoup(int ligne, int colonne, int joueur) {
        // On va l'implementer
        // Actions nécessaires :
        // 1. Valider le coup
        // 2. Placer le pion
        // 3. Retourner les pions adverses
        // 4. Notifier les observateurs
        return false;
    }
*/
    // ========== MÉTHODES UTILITAIRES ==========
    /**
     * Réinitialise complètement le plateau.
     * Remet le jeu dans son état initial.
     */
    public void reinitialiser() {
        joueurCourant = BLACK;
        initialiserPlateau();
    }

    /**
     * Affiche le plateau dans la console.
     */
    public void afficherPlateau() {
        System.out.println("  0 1 2 3 4 5 6 7");
        for (int ligne = 0; ligne < BOARD_SIZE; ligne++) {
            System.out.print(ligne + " ");
            for (int colonne = 0; colonne < BOARD_SIZE; colonne++) {
                char symbole = '.';
                if (plateau[ligne][colonne] == WHITE) {
                    symbole = 'W';
                } else if (plateau[ligne][colonne] == BLACK) {
                    symbole = 'B';
                }
                System.out.print(symbole + " ");
            }
            System.out.println();
        }
        System.out.println("Joueur courant : " +
                (joueurCourant == BLACK ? "NOIR (B)" : "BLANC (W)"));
        System.out.println("Score - Noir: " + compterPions(BLACK) +
                " | Blanc: " + compterPions(WHITE));
    }
}

