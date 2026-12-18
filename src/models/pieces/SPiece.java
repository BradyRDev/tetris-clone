package models.pieces;

import models.Tetromino;
import java.awt.Color;

/**
 * Represents the S-shaped tetromino.
 * The S-piece contains two rotation states and is displayed in green.
 *
 * @author Brady Reitmeyer
 * @see java.awt.Color
 */
public class SPiece extends Tetromino {

    /*
     * Relative block coordinates for each possible rotation state
     * of the S-piece.
     */
    private static final int[][][] STATES = {
            //State 0 - Horizontal
            {
                {0, 1},
                {0, 2},
                {1, 0},
                {1, 1}
            },
            //State 1 - Vertical
            {
                {0, 1},
                {1, 1},
                {1, 2},
                {2, 2}
            }
    };

    /**
     * Constructs an S-piece at the specified board position.
     *
     * @param row the starting row of the piece
     * @param column the starting column of the piece
     */
    public SPiece(int row, int column) { super(row, column, STATES, Color.GREEN); }
}
