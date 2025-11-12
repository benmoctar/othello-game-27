package fr.univ_amu.m1info.board_game_library;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public final class OthelloModelStub implements OthelloModel {
    private static final int N = 8;

    private final Cell[][] g = new Cell[N][N];
    private Player cur = Player.BLACK;

    private static final int[][] DIRS = {
            {-1,-1}, {-1,0}, {-1,1},
            { 0,-1},          { 0,1},
            { 1,-1}, { 1,0},  { 1,1}
    };

    private static final class Move {
        final int r, c;
        final Player who;
        final List<int[]> flipped;
        final boolean autoPass;
        Move(int r, int c, Player who, List<int[]> flipped, boolean autoPass) {
            this.r = r; this.c = c; this.who = who; this.flipped = flipped; this.autoPass = autoPass;
        }
    }
    private final Deque<Move> history = new ArrayDeque<>();

    public OthelloModelStub() { reset(); }

    @Override public int rows() { return N; }
    @Override public int cols() { return N; }
    @Override public Cell get(int r, int c) { return g[r][c]; }
    @Override public Player current() { return cur; }

    @Override
    public int count(Player p) {
        int k = 0;
        for (var row : g)
            for (var cell : row)
                if ((p == Player.BLACK && cell == Cell.BLACK) ||
                        (p == Player.WHITE && cell == Cell.WHITE)) k++;
        return k;
    }

    @Override
    public boolean play(int r, int c) {
        if (g[r][c] != Cell.EMPTY) return false;
        List<int[]> flips = stonesToFlip(r, c, cur);
        if (flips.isEmpty()) return false;

        g[r][c] = colorOf(cur);


        for (int[] pos : flips) {
            g[pos[0]][pos[1]] = colorOf(cur);
        }

        Player next = cur.opposite();
        boolean autoPass = false;
        if (!hasAnyLegalMove(next) && hasAnyLegalMove(cur)) {

            autoPass = true;
            next = cur;
        }
        history.push(new Move(r, c, cur, flips, autoPass));
        cur = next;
        return true;
    }

    @Override
    public void pass() {

        cur = cur.opposite();

    }

    @Override
    public void undo() {
        if (history.isEmpty()) return;
        Move m = history.pop();

        cur = m.autoPass ? m.who.opposite() : m.who;

        g[m.r][m.c] = Cell.EMPTY;

        Cell back = colorOf(m.who.opposite());
        for (int[] pos : m.flipped) {
            g[pos[0]][pos[1]] = back;
        }
    }

    @Override
    public void reset() {
        history.clear();
        for (int r = 0; r < N; r++)
            for (int c = 0; c < N; c++)
                g[r][c] = Cell.EMPTY;

        g[3][3] = Cell.WHITE; g[3][4] = Cell.BLACK;
        g[4][3] = Cell.BLACK; g[4][4] = Cell.WHITE;

        cur = Player.BLACK;
    }



    private List<int[]> stonesToFlip(int r, int c, Player p) {
        List<int[]> flips = new ArrayList<>();
        if (g[r][c] != Cell.EMPTY) return flips;

        Cell me = colorOf(p);
        Cell opp = colorOf(p.opposite());

        for (int[] d : DIRS) {
            int dr = d[0], dc = d[1];
            int i = r + dr, j = c + dc;

            // D'abord au moins un adversaire
            List<int[]> line = new ArrayList<>();
            while (inside(i, j) && g[i][j] == opp) {
                line.add(new int[]{i, j});
                i += dr; j += dc;
            }
            if (inside(i, j) && g[i][j] == me && !line.isEmpty()) {
                flips.addAll(line);
            }
        }
        return flips;
    }
    private boolean hasAnyLegalMove(Player p) {
        for (int r = 0; r < N; r++)
            for (int c = 0; c < N; c++)
                if (g[r][c] == Cell.EMPTY && !stonesToFlip(r, c, p).isEmpty())
                    return true;
        return false;
    }

    private boolean inside(int r, int c) { return r >= 0 && r < N && c >= 0 && c < N; }

    private static Cell colorOf(Player p) {
        return (p == Player.BLACK) ? Cell.BLACK : Cell.WHITE;
    }
}
