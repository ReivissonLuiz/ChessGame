package model.board;

import model.pieces.Piece;
import model.pieces.King; // Importe a classe King
import java.util.ArrayList;
import java.util.List;

public class Board {
    private final Piece[][] grid = new Piece[8][8];

    /** Verifica se a posição está dentro do tabuleiro (0..7). */
    public boolean isInside(Position p) {
        return p != null && p.isValid();
    }

    public Piece get(Position p) {
        return isInside(p) ? grid[p.getRow()][p.getColumn()] : null;
    }

    public void set(Position p, Piece piece) {
        if (!isInside(p)) return;
        grid[p.getRow()][p.getColumn()] = piece;
        if (piece != null) {
            piece.setPosition(p);
        }
    }

    /** Atalho usado no setup inicial. */
    public void placePiece(Piece piece, Position p) {
        set(p, piece);
    }

    /** Lista todas as peças de uma cor. */
    public List<Piece> pieces(boolean white) {
        List<Piece> out = new ArrayList<>();
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                Piece pc = grid[r][c];
                if (pc != null && pc.isWhite() == white) out.add(pc);
            }
        }
        return out;
    }

    /**
     * Encontra a posição do rei de uma cor específica.
     * @param isWhite true se for o rei branco, false se for o rei preto.
     * @return a posição do rei ou null se não for encontrado.
     */
    public Position findKing(boolean isWhite) {
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Piece piece = grid[row][col];
                // Verifica se a peça é um rei e se a cor corresponde
                if (piece instanceof King && piece.isWhite() == isWhite) {
                    return new Position(row, col);
                }
            }
        }
        return null;
    }

    /** Cópia profunda do tabuleiro (clona peças para o novo Board). */
    public Board copy() {
        Board b = new Board();
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                Piece p = grid[r][c];
                if (p != null) {
                    Piece cp = p.copyFor(b);
                    b.grid[r][c] = cp;
                    cp.setPosition(new Position(r, c));
                }
            }
        }
        return b;
    }
}