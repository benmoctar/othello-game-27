package fr.univ_amu.m1info.board_game_library;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public final class OthelloModelStub implements OthelloModel {

    private static final int BOARD_SIZE = 8;

    private final Cell[][] board = new Cell[BOARD_SIZE][BOARD_SIZE];
    private DiscColor currentSide = DiscColor.BLACK;

    private static final int[][] DIRECTIONS = {
            {-1,-1}, {-1,0}, {-1,1},
            { 0,-1},          { 0,1},
            { 1,-1}, { 1,0},  { 1,1}
    };

    private static final class MoveRecord {
        final int row;
        final int col;
        final DiscColor whoPlayed;
        final List<int[]> flipped;
        final boolean autoPass;

        MoveRecord(int row, int col, DiscColor whoPlayed, List<int[]> flipped, boolean autoPass) {
            this.row = row;
            this.col = col;
            this.whoPlayed = whoPlayed;
            this.flipped = flipped;
            this.autoPass = autoPass;
        }
    }

    private final Deque<MoveRecord> history = new ArrayDeque<>();

    public OthelloModelStub() {
        reset();
    }


    @Override
    public int rows() {
        return BOARD_SIZE;
    }

    @Override
    public int cols() {
        return BOARD_SIZE;
    }

    @Override
    public Cell get(int row, int col) {
        return board[row][col];
    }

    @Override
    public DiscColor current() {
        return currentSide;
    }

    @Override
    public int count(DiscColor side) {
        int count = 0;
        for (Cell[] row : board) {
            for (Cell cell : row) {
                if ((side == DiscColor.BLACK && cell == Cell.BLACK) ||
                        (side == DiscColor.WHITE && cell == Cell.WHITE)) {
                    count++;
                }
            }
        }
        return count;
    }

    @Override
    public boolean play(int row, int col) {
        // Utilisé par le contrôleur : applique les règles complètes.
        if (!isMoveLegal(row, col, currentSide)) {
            return false;
        }

        List<int[]> flips = stonesToFlip(row, col, currentSide);
        board[row][col] = colorOf(currentSide);
        // Retourne les pions
        for (int[] pos : flips) {
            board[pos[0]][pos[1]] = colorOf(currentSide);
        }

        // Gestion du changement de joueur + auto-pass
        DiscColor next = currentSide.opposite();
        boolean autoPass = false;
        if (!hasAnyLegalMove(next) && hasAnyLegalMove(currentSide)) {
            // Le prochain joueur ne peut pas jouer mais l'actuel oui → on reste sur le même camp
            autoPass = true;
            next = currentSide;
        }

        history.push(new MoveRecord(row, col, currentSide, flips, autoPass));
        currentSide = next;
        return true;
    }

    @Override
    public void pass() {

        currentSide = currentSide.opposite();
    }

    @Override
    public void undo() {
        if (history.isEmpty()) {
            return;
        }
        MoveRecord m = history.pop();

        currentSide = m.autoPass ? m.whoPlayed.opposite() : m.whoPlayed;
        board[m.row][m.col] = Cell.EMPTY;

        Cell backColor = colorOf(m.whoPlayed.opposite());
        for (int[] pos : m.flipped) {
            board[pos[0]][pos[1]] = backColor;
        }
    }

    @Override
    public void reset() {
        history.clear();

        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                board[row][col] = Cell.EMPTY;
            }
        }

        // Position de départ Othello
        board[3][3] = Cell.WHITE;
        board[3][4] = Cell.BLACK;
        board[4][3] = Cell.BLACK;
        board[4][4] = Cell.WHITE;

        currentSide = DiscColor.BLACK;
    }

    public boolean isMoveLegal(int row, int col, DiscColor side) {
        if (!inside(row, col) || board[row][col] != Cell.EMPTY) {
            return false;
        }
        return !stonesToFlip(row, col, side).isEmpty();
    }

    public List<int[]> getLegalMoves(DiscColor side) {
        List<int[]> moves = new ArrayList<>();
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                if (isMoveLegal(row, col, side)) {
                    moves.add(new int[]{row, col});
                }
            }
        }
        return moves;
    }
    public boolean canPlay(DiscColor side) {
        return hasAnyLegalMove(side);
    }

    public boolean isGameOver() {
        return !canPlay(DiscColor.BLACK) && !canPlay(DiscColor.WHITE);
    }

    private List<int[]> stonesToFlip(int row, int col, DiscColor side) {
        List<int[]> flips = new ArrayList<>();
        if (board[row][col] != Cell.EMPTY) {
            return flips;
        }

        Cell me = colorOf(side);
        Cell opp = colorOf(side.opposite());

        for (int[] d : DIRECTIONS) {
            int dr = d[0];
            int dc = d[1];
            int r = row + dr;
            int c = col + dc;

            List<int[]> line = new ArrayList<>();

            // Tant qu'on voit des pions adverses dans cette direction
            while (inside(r, c) && board[r][c] == opp) {
                line.add(new int[]{r, c});
                r += dr;
                c += dc;
            }

            // On termine sur un pion à nous ET on a vu au moins 1 pion adverse
            if (inside(r, c) && board[r][c] == me && !line.isEmpty()) {
                flips.addAll(line);
            }
        }
        return flips;
    }

    private boolean hasAnyLegalMove(DiscColor side) {
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                if (isMoveLegal(row, col, side)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean inside(int row, int col) {
        return row >= 0 && row < BOARD_SIZE && col >= 0 && col < BOARD_SIZE;
    }

    private static Cell colorOf(DiscColor side) {
        return (side == DiscColor.BLACK) ? Cell.BLACK : Cell.WHITE;
    }
}
