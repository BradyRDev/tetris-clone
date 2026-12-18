package models.pieces;

import models.Tetromino;
import java.awt.Color;

/**
 * Represents the L-shaped tetromino.
 * The L-piece contains four rotation states and is displayed in orange.
 *
 * @author Brady Reitmeyer
 * @see java.awt.Color
 */
public class LPiece extends Tetromino {

    /*
     * Relative block coordinates for each possible rotation state
     * of the L-piece.
     */
    private static final int[][][] STATES = {
            //State 0
            {
                {0, 2},
                {1, 0},
                {1, 1},
                {1, 2}
            },
            //State 1
            {
                {0, 1},
                {1, 1},
                {2, 1},
                {2, 2}
            },
            //State 2
            {
                {1, 0},
                {1, 1},
                {1, 2},
                {2, 0}
            },
            //State 3
            {
                {0, 0},
                {0, 1},
                {1, 1},
                {2, 1}
            }
    };

    /**
     * Constructs an L-piece at the specified board position.
     *
     * @param row the starting row of the piece
     * @param column the starting column of the piece
     */
    public LPiece(int row, int column) {
        super(row, column, STATES, Color.ORANGE);
    }
}
