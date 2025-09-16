package model.pieces;

import model.board.Board;
import model.board.Position;

import java.util.ArrayList;
import java.util.List;

public class Knight extends Piece {

    public Knight(Board b, boolean w) {
        super(b, w);
    }

    @Override
    public String getSymbol() {
        return "N";
    }

    @Override
    public Piece copyFor(Board newBoard) {
        Knight copy = new Knight(newBoard, isWhite);
        copy.moved = this.moved;
        copy.position = this.position.copy(); // garante posição correta na cópia
        return copy;
    }

    @Override
    public List<Position> getPossibleMoves() {
        List<Position> moves = new ArrayList<>();
        int[][] offsets = {
            {-2, -1}, {-2, 1}, {-1, -2}, {-1, 2},
            {1, -2}, {1, 2}, {2, -1}, {2, 1}
        };

        for (int[] offset : offsets) {
            int r = position.getRow() + offset[0];
            int c = position.getColumn() + offset[1];
            addIfFreeOrEnemy(moves, r, c);
        }

        return moves;
    }
}
