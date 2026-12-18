package models;

import java.awt.Color;

/**
 * Represents a tetromino piece within the Tetris game.
 * A tetromino maintains its position on the board, its current rotation
 * state, the possible states of its shape, and its display color.
 *
 * Concrete tetromino types provide their unique state coordinates and
 * color through the constructor.
 *
 * @author Brady Reitmeyer
 * @see java.awt.Color
 */
public class Tetromino {
    // Class constants to make usage in methods easier
    public static final int ROW = 0;
    public static final int COLUMN = 1;

    // Holds current data of the tetromino
    private int row;
    private int col;
    private int currentState;

    /*
     * All possible rotation states for the tetromino.
     * Each state contains relative row and column coordinates for its blocks.
     */
    private final int[][][] states;
    private final Color color;

    /**
     * Constructs a tetromino with the specified starting position,
     * rotation states, and color.
     *
     * @param row the starting row of the tetromino
     * @param col the starting column of the tetromino
     * @param states the possible rotation states of the tetromino
     * @param color the display color of the tetromino
     */
    protected Tetromino(int row, int col, int[][][] states, Color color){
        this.row = row;
        this.col = col;
        this.currentState = 0;
        this.states = states;
        this.color = color;
    }

    /**
     * Builds the absolute board coordinates for each block of the
     * tetromino using a specified rotation state and position offsets.
     *
     * The coordinates stored in states are relative to the tetromino.
     * This method converts those relative coordinates into actual
     * row and column positions on the game board.
     *
     * @param state the rotation state to use
     * @param rowOffset the temporary row offset
     * @param colOffset the temporary column offset
     * @return the absolute board coordinates of the tetromino's blocks
     */
    private int[][] buildCoordinates(int state, int rowOffset, int colOffset) {
        int[][] relativeCoordinates = this.states[state];
        int[][] boardCoordinates = new int[relativeCoordinates.length][2];

        for (int i = 0; i < relativeCoordinates.length; i++) {
            boardCoordinates[i][ROW] = this.row + rowOffset + relativeCoordinates[i][ROW];
            boardCoordinates[i][COLUMN] = this.col + colOffset + relativeCoordinates[i][COLUMN];
        }
        return boardCoordinates;
    }

    /**
     * Returns the current board coordinates occupied by the tetromino.
     *
     * @return the current coordinates of each block in the tetromino
     */
    public int[][] getBlockCoordinates(){
        return this.buildCoordinates(this.currentState, 0, 0);
    }

    /**
     * Returns the board coordinates the tetromino would occupy after
     * rotating to its next state and applying a horizontal offset.
     * The offset allows the board to test possible wall kicks without
     * changing the tetromino's actual position.
     *
     * @param colOffset the temporary horizontal offset to apply
     * @return the coordinates of the next rotation state with the offset
     */
    public int[][] getNextStateCoordinates(int colOffset) {
        int nextState = (this.currentState + 1) % this.states.length;
        return this.buildCoordinates(nextState, 0, colOffset);
    }

    /**
     * Moves the tetromino down by one row.
     */
    public void moveDown() {
        this.row++;
    }

    /**
     * Moves the tetromino horizontally by the specified column offset.
     * A negative offset moves left and a positive offset moves right.
     *
     * @param colOffset the number of columns to move
     */
    public void moveHorizontal(int colOffset) {
        this.col += colOffset;
    }

    /**
     * Rotates the tetromino to its next rotation state.
     */
    public void rotate() {
        this.currentState = (this.currentState + 1) % this.states.length;
    }

    /**
     * Returns the current row of the tetromino.
     *
     * @return the current row
     */
    public int getRow() {
        return this.row;
    }

    /**
     * Returns the current column of the tetromino.
     *
     * @return the current column
     */
    public int getColumn() {
        return this.col;
    }

    /**
     * Returns the color of the tetromino.
     *
     * @return the tetromino's color
     */
    public Color getColor(){
        return this.color;
    }
}
