package models.pieces;

import models.Tetromino;
import java.awt.Color;

/**
 * Represents the Z-shaped tetromino.
 * The Z-piece contains two rotation states and is displayed in red.
 *
 * @author Brady Reitmeyer
 * @see java.awt.Color
 */
public class ZPiece extends Tetromino {

    /*
     * Relative block coordinates for each possible rotation state
     * of the Z-piece.
     */
    private static final int[][][] STATES = {
            //State 0 - Horizontal
            {
                {0, 0},
                {0, 1},
                {1, 1},
                {1, 2}
            },
            //State 1 - Vertical
            {
                {0, 2},
                {1, 1},
                {1, 2},
                {2, 1}
            }
    };

    /**
     * Constructs a Z-piece at the specified board position.
     *
     * @param row the starting row of the piece
     * @param column the starting column of the piece
     */
    public ZPiece(int row, int column) { super(row, column, STATES, Color.RED); }
}
