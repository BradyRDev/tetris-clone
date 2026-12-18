package models.pieces;

import models.Tetromino;
import java.awt.Color;

/**
 * Represents the T-shaped tetromino.
 * The T-piece contains four rotation states and is displayed in magenta.
 *
 * @author Brady Reitmeyer
 * @see java.awt.Color
 */
public class TPiece extends Tetromino {

    /*
     * Relative block coordinates for each possible rotation state
     * of the T-piece.
     */
    private static final int[][][] STATES = {
            //State 0 - Up
            {
                {0, 1},
                {1, 0},
                {1, 1},
                {1, 2}
            },
            //State 1 - Right
            {
                {0, 1},
                {1, 1},
                {1, 2},
                {2, 1}
            },
            //State 2 - Down
            {
                {1, 0},
                {1, 1},
                {1, 2},
                {2, 1}
            },
            //State 3 - Left
            {
                {0, 1},
                {1, 0},
                {1, 1},
                {2, 1}
            }
    };

    /**
     * Constructs a T-piece at the specified board position.
     *
     * @param row the starting row of the piece
     * @param column the starting column of the piece
     */
    public TPiece(int row, int column) {
        super(row, column, STATES, Color.MAGENTA);
    }
}
