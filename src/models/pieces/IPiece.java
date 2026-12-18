package models.pieces;

import models.Tetromino;
import java.awt.Color;

/**
 * Represents the I-shaped tetromino.
 * The I-piece contains two rotation states and is displayed in cyan.
 *
 * @author Brady Reitmeyer
 * @see java.awt.Color
 */

public class IPiece extends Tetromino {

    /*
     * Relative block coordinates for each possible rotation state
     * of the I-piece.
     */
    private static final int[][][] STATES = {
            //State 0 - Horizontal
            {
                {0,0},
                {0,1},
                {0,2},
                {0,3}
            },
            //State 1 - Vertical
            {
                {0,1},
                {1,1},
                {2,1},
                {3,1}
            }
    };

    /**
     * Constructs an I-piece at the specified board position.
     *
     * @param row the starting row of the piece
     * @param column the starting column of the piece
     */
    public IPiece(int row, int column) {
        super(row, column, STATES, Color.CYAN);
    }
}
