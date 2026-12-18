package models.pieces;

import models.Tetromino;
import java.awt.Color;

/**
 * Represents the J-shaped tetromino.
 * The J-piece contains four rotation states and is displayed in blue.
 *
 * @author Brady Reitmeyer
 * @see java.awt.Color
 */
public class JPiece extends Tetromino {

    /*
     * Relative block coordinates for each possible rotation state
     * of the J-piece.
     */
    private static final int[][][] STATES = {
            //State 0
            {
                {0, 0},
                {1, 0},
                {1, 1},
                {1, 2}
            },
            //State 1
            {
                {0, 1},
                {0, 2},
                {1, 1},
                {2, 1}
            },
            //State 2
            {
                {1, 0},
                {1, 1},
                {1, 2},
                {2, 2}
            },
            //State 3
            {
                {0, 1},
                {1, 1},
                {2, 0},
                {2, 1}
            }
    };

    /**
     * Constructs a J-piece at the specified board position.
     *
     * @param row the starting row of the piece
     * @param column the starting column of the piece
     */
    public JPiece(int row, int column) {
        super(row, column, STATES, Color.BLUE);
    }
}
