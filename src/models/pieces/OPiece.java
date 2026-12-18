package models.pieces;

import models.Tetromino;
import java.awt.Color;

/**
 * Represents the O-shaped tetromino.
 * The O-piece is displayed in yellow and has only one rotation state
 * because rotating a square does not change its shape.
 *
 * @author Brady Reitmeyer
 * @see java.awt.Color
 */

public class OPiece extends Tetromino {

    /*
     * Relative block coordinates for the O-piece.
     * Only one state is required because the piece is rotationally symmetric.
     */
    private static final int[][][] STATES = {
            //State 0
            {
                {0, 0},
                {0, 1},
                {1, 0},
                {1, 1}
            }
    };

    /**
     * Constructs an O-piece at the specified board position.
     *
     * @param row the starting row of the piece
     * @param column the starting column of the piece
     */
    public OPiece(int row, int column) {
        super(row, column, STATES, Color.YELLOW);
    }
}
