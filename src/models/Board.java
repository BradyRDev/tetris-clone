package models;

import java.awt.Color;

/**
 * Represents the Tetris game board and manages all cells occupied by
 * locked tetrominoes.
 *
 * The board is responsible for determining whether tetrominoes can occupy
 * positions, move, or rotate. It also locks landed pieces into the board
 * and handles completed row detection, removal, and gravity.
 *
 * @author Brady Reitmeyer
 * @see java.awt.Color
 */
public class Board {
    // Class constants to define board size
    public static final int ROW_COUNT = 24;
    public static final int COLUMN_COUNT = 10;

    /*
     * Stores the color of each occupied board cell.
     * A null value represents an empty cell.
     */
    private final Color[][] cells;

    /**
     * Initializes an empty Tetris board.
     */
    public Board(){
        this.cells = new Color[ROW_COUNT][COLUMN_COUNT];
    }

    /**
     * Returns the color stored in the specified board cell.
     * An empty cell contains a null value.
     *
     * @param row the row of the requested cell
     * @param col the column of the requested cell
     * @return the color of the cell, or null if the cell is empty
     */
    public Color getCellColor(int row, int col){
        return this.cells[row][col];
    }

    /**
     * Determines whether the specified row and column are located
     * within the bounds of the game board.
     *
     * @param row the row to check
     * @param col the column to check
     * @return true if the position is inside the board, false otherwise
     */
    private boolean isInsideBoard(int row, int col){
        return row >= 0 && row < ROW_COUNT && col >= 0 && col < COLUMN_COUNT;
    }

    /**
     * Determines whether the specified board cell is already occupied
     * by a locked tetromino block.
     *
     * @param row the row to check
     * @param col the column to check
     * @return true if the cell is occupied, false otherwise
     */
    private boolean isOccupiedCell(int row, int col){
        return this.cells[row][col] != null;
    }

    /**
     * Determines whether a board position is invalid because it is
     * outside the board or already occupied.
     *
     * @param row the row to check
     * @param col the column to check
     * @return true if the position cannot be occupied, false otherwise
     */
    private boolean invalidPosition(int row, int col){
        return !this.isInsideBoard(row, col) || this.isOccupiedCell(row, col);
    }

    /**
     * Determines whether every coordinate in the supplied set can
     * legally occupy the game board.
     *
     * This method provides the common collision check used when placing,
     * moving, or rotating a tetromino.
     *
     * @param coordinates the board coordinates to validate
     * @return true if every coordinate can be occupied, false otherwise
     */
    private boolean canOccupy(int[][] coordinates) {
        for (int[] coordinate : coordinates) {
            int row = coordinate[Tetromino.ROW];
            int col = coordinate[Tetromino.COLUMN];

            if (this.invalidPosition(row, col)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Determines whether a tetromino can occupy its current position
     * on the board.
     *
     * @param piece the tetromino to check
     * @return true if the piece can be placed, false otherwise
     */
    public boolean canPlacePiece(Tetromino piece) {
        return this.canOccupy(piece.getBlockCoordinates());
    }

    /**
     * Determines whether a tetromino can rotate into its next state
     * using the specified horizontal offset.
     *
     * The column offset allows the controller to test wall-kick positions
     * without changing the tetromino's actual position.
     *
     * @param piece the tetromino attempting to rotate
     * @param colOffset the horizontal offset to test
     * @return true if the rotated piece can occupy the tested position, false otherwise
     */
    public boolean canRotate(Tetromino piece, int colOffset) {
        return this.canOccupy(piece.getNextStateCoordinates(colOffset));
    }

    /**
     * Determines whether a tetromino could occupy a position after
     * applying the specified row and column offsets.
     *
     * The offsets are applied only to the temporary coordinate array
     * returned by the tetromino, allowing movement to be tested without
     * modifying the tetromino itself.
     *
     * @param piece the tetromino attempting to move
     * @param rowOffset the number of rows to offset the tested position
     * @param colOffset the number of columns to offset the tested position
     * @return true if the piece can occupy the offset position, false otherwise
     */
    private boolean canMove(Tetromino piece, int rowOffset, int colOffset) {
        int[][] coordinates = piece.getBlockCoordinates();

        for (int[] coordinate : coordinates) {
            coordinate[Tetromino.ROW] += rowOffset;
            coordinate[Tetromino.COLUMN] += colOffset;
        }
        return this.canOccupy(coordinates);
    }

    /**
     * Determines whether a tetromino can move down by one row.
     *
     * @param piece the tetromino attempting to move
     * @return true if the piece can move down, false otherwise
     */
    public boolean canMoveDown(Tetromino piece){
        return this.canMove(piece, 1, 0);
    }

    /**
     * Determines whether a tetromino can move left by one column.
     *
     * @param piece the tetromino attempting to move
     * @return true if the piece can move left, false otherwise
     */
    public boolean canMoveLeft(Tetromino piece) {
        return this.canMove(piece, 0, -1);
    }

    /**
     * Determines whether a tetromino can move right by one column.
     *
     * @param piece the tetromino attempting to move
     * @return true if the piece can move right, false otherwise
     */
    public boolean canMoveRight(Tetromino piece) {
        return this.canMove(piece, 0, 1);
    }

    /**
     * Locks a tetromino into the game board by storing the piece's
     * color in each cell occupied by one of its blocks.
     *
     * @param piece the tetromino to lock into the board
     */
    public void lockPiece(Tetromino piece){
        int[][] coordinates = piece.getBlockCoordinates();

        for(int[] coordinate : coordinates){
            int row = coordinate[Tetromino.ROW];
            int col = coordinate[Tetromino.COLUMN];

            this.cells[row][col] = piece.getColor();
        }
    }

    /**
     * Determines whether every cell in the specified row is occupied.
     *
     * @param row the row to check
     * @return true if the row is completely filled, false otherwise
     */
    private boolean isRowFull(int row){
        for(int col = 0; col < COLUMN_COUNT; ++col){
            if(this.cells[row][col] == null){
                return false;
            }
        }
        return true;
    }

    /**
     * Removes a completed row and shifts every row above it downward
     * by one position.
     *
     * After the rows have been shifted, the top row is cleared because
     * no row exists above it to provide replacement cells.
     *
     * @param fullRow the completed row to remove
     */
    private void removeRow(int fullRow){
        /*
         * Copy each row above the completed row downward. Because row zero
         * represents the top of the board, row - 1 is always the row
         * directly above the current row.
         */
        for(int row = fullRow; row > 0; --row){
            for(int col = 0; col < COLUMN_COUNT; ++col){
                this.cells[row][col] = this.cells[row - 1][col];
            }
        }
        // Nothing exists above row zero, so the new top row is assigned null.
        for(int col = 0; col < COLUMN_COUNT; ++col){
            this.cells[0][col] = null;
        }
    }

    /**
     * Finds and removes all completed rows from the game board.
     *
     * Rows are checked from bottom to top. When a completed row is removed,
     * all rows above it shift downward. The same row index is then checked
     * again because it now contains the row that was previously above it.
     *
     * @return the number of completed rows that were removed
     */
    public int clearCompletedRows(){
        int clearedRows = 0;

        for(int row = ROW_COUNT - 1; row >= 0; --row){
            if(this.isRowFull(row)){
                this.removeRow(row);
                ++clearedRows;
                ++row;
            }
        }
        return clearedRows;
    }
}
