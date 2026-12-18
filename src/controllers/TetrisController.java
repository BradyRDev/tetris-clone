package controllers;

import models.Board;
import models.Tetromino;
import models.TetrominoFactory;

/**
 * Controls the primary gameplay logic for the Tetris game.
 *
 * The controller coordinates interactions between the game board,
 * tetromino factory, and active tetrominoes. It manages piece movement,
 * rotation, scoring, piece spawning, and game-over detection.
 *
 * @author Brady Reitmeyer
 */
public class TetrisController {
    // Class constants for tetromino's initial positon
    private static final int SPAWN_ROW = 0;
    private static final int SPAWN_COLUMN = 3;

    // Class constant array used to test valid offsets when rotating a piece
    private static final int[] KICK_OFFSETS = {0, -1, 1, -2, 2};

    private final Board board;
    private final TetrominoFactory factory;

    /*
     * Used for tracking the current piece on the board and
     * the next piece for the "next piece" preview
     */
    private Tetromino currentPiece;
    private Tetromino nextPiece;

    private boolean gameOver;
    private int score;

    /**
     * Constructs a new Tetris controller and initializes the game state.
     *
     * A new board and tetromino factory are created, and the first two
     * tetrominoes are requested from the factory. The first becomes the
     * active piece while the second is stored for the next-piece preview.
     */
    public TetrisController(){
        this.board = new Board();
        this.factory = new TetrominoFactory(SPAWN_ROW, SPAWN_COLUMN);
        this.currentPiece = this.factory.getNextPiece();
        this.nextPiece = this.factory.getNextPiece();
        this.gameOver = false;
        this.score = 0;
    }

    /**
     * Returns the game board managed by the controller.
     *
     * @return the current game board
     */
    public Board getBoard() {
        return this.board;
    }

    /**
     * Returns the tetromino currently controlled by the player.
     *
     * @return the current tetromino
     */
    public Tetromino getCurrentPiece() {
        return this.currentPiece;
    }

    /**
     * Returns the player's current score.
     *
     * @return the current score
     */
    public int getScore() { return this.score; }

    /**
     * Determines whether the game has ended.
     *
     * @return true if the game is over, otherwise false
     */
    public boolean isGameOver(){ return this.gameOver; }

    /**
     * Returns the tetromino that will become active after the current
     * piece has been locked into the board.
     *
     * @return the next tetromino
     */
    public Tetromino getNextPiece(){
        return this.nextPiece;
    }

    /**
     * Updates the player's score based on the number of rows cleared
     * simultaneously.
     *
     * Each cleared row is worth 100 points. Clearing four rows
     * at once awards 800 points.
     *
     * @param clearedRows the number of rows cleared at the same time
     */
    private void updateScore(int clearedRows) {
        if (clearedRows == 4) {
            this.score += 800;
        }
        else {
            this.score += clearedRows * 100;
        }
    }

    /**
     * Advances the game by one timer tick.
     *
     * If the current piece can move downward, it is moved down one row.
     * Otherwise, the piece is locked into the board, completed rows are
     * cleared, the score is updated, and the next tetromino becomes active.
     * A new preview piece is then requested from the factory.
     *
     * If the newly activated piece cannot occupy its spawn position,
     * then gameover is triggered.
     */
    public void tick(){
        if(this.gameOver){
            return;
        }

        if (this.board.canMoveDown(this.currentPiece)) {
            this.currentPiece.moveDown();
        }
        else {
            this.board.lockPiece(this.currentPiece);

            int clearedRows = this.board.clearCompletedRows();
            this.updateScore(clearedRows);

            /*
             * Promote the preview piece to the active piece before requesting
             * another piece from the factory. This preserves the seven-bag
             * sequence while always keeping one piece available for preview.
             */
            this.currentPiece = this.nextPiece;
            this.nextPiece = this.factory.getNextPiece();

            /*
             * A newly spawned piece must be able to occupy its starting
             * position. If locked blocks prevent this, the board has filled
             * far enough to end the game.
             */
            if (!this.board.canPlacePiece(this.currentPiece)) {
                this.gameOver = true;
            }
        }
    }

    /**
     * Attempts to move the current tetromino one column to the left.
     * The movement is performed only if the destination is valid and
     * the game is still active.
     */
    public void moveLeft() {
        if (!this.gameOver && this.board.canMoveLeft(this.currentPiece)) {
            this.currentPiece.moveHorizontal(-1);
        }
    }

    /**
     * Attempts to move the current tetromino one column to the right.
     * The movement is performed only if the destination is valid and
     * the game is still active.
     */
    public void moveRight() {
        if (!this.gameOver && this.board.canMoveRight(this.currentPiece)) {
            this.currentPiece.moveHorizontal(1);
        }
    }

    /**
     * Attempts to move the current tetromino down by one row.
     * The movement is performed only if the destination is valid and
     * the game is still active.
     */
    public void moveDown() {
        if (!this.gameOver && this.board.canMoveDown(this.currentPiece)) {
            this.currentPiece.moveDown();
        }
    }

    /**
     * Attempts to rotate the current tetromino to its next state.
     *
     * Several horizontal offsets are tested to provide a simple wall-kick
     * system. The normal rotation position is tested first, followed by
     * positions one and two columns to either side. The first valid
     * position is used. If none are valid, the piece is not rotated.
     */
    public void rotate() {
        for (int columnOffset : KICK_OFFSETS) {
            if (!this.gameOver && this.board.canRotate(this.currentPiece, columnOffset)) {
                this.currentPiece.moveHorizontal(columnOffset);
                this.currentPiece.rotate();
                return;
            }
        }
    }


}
