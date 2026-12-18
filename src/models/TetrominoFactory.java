package models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

import models.pieces.*;

/**
 * Creates tetrominoes and manages the order in which new pieces are
 * provided to the game.
 *
 * The factory implements a seven-bag randomizer similar to the original Tetris game.
 * Each bag contains exactly one of every tetromino type and is shuffled before pieces are selected.
 * Once all seven pieces have been used, a new bag is created and shuffled.
 * This prevents excessively long periods in which a particular piece
 * never appears while still providing a randomized piece order.
 *
 * @author Brady Reitmeyer
 * @see java.util.ArrayList
 * @see java.util.Collections
 * @see java.util.Random
 */
public class TetrominoFactory {
    // starting positions used for creating new tetrominos
    private final int spawnRow;
    private final int spawnCol;

    /*  Contains the seven different tetrominos. This acts as our "bag"
     *  for the seven-bag randomizer
     */
    private final ArrayList<TetrominoType> bag;
    private final Random random;

    /**
     * Constructs a tetromino factory using the specified spawn position
     * and creates a new random number generator.
     *
     * @param spawnRow the starting row for newly created pieces
     * @param spawnCol the starting column for newly created pieces
     */
    public TetrominoFactory(int spawnRow, int spawnCol){
        this.spawnRow = spawnRow;
        this.spawnCol = spawnCol;

        this.random = new Random();
        this.bag = new ArrayList<>();
        this.refillBag();
    }

    /**
     * Refills the seven-bag with one of each tetromino type and randomly
     * shuffles their order.
     */
    private void refillBag(){
        this.bag.clear();

        this.bag.add(TetrominoType.I);
        this.bag.add(TetrominoType.O);
        this.bag.add(TetrominoType.T);
        this.bag.add(TetrominoType.L);
        this.bag.add(TetrominoType.J);
        this.bag.add(TetrominoType.S);
        this.bag.add(TetrominoType.Z);

        // Randomize the order in which pieces will be selected from this bag.
        Collections.shuffle(this.bag, this.random);
    }

    /**
     * Removes and returns the next tetromino type from the current bag.
     * If the bag is empty, it is refilled and shuffled before a type
     * is selected.
     *
     * @return the next tetromino type
     */
    private TetrominoType getNextType() {
        if (this.bag.isEmpty()) {
            this.refillBag();
        }
        return this.bag.remove(this.bag.size() - 1);
    }

    /**
     * Creates and returns the next tetromino from the current seven-bag.
     *
     * @return the next tetromino to be used by the game
     * @throws IllegalStateException if an unknown tetromino type is encountered
     */
    public Tetromino getNextPiece() {
        TetrominoType type = this.getNextType();

        switch (type) {
            case I:
                return new IPiece(this.spawnRow, this.spawnCol);
            case O:
                return new OPiece(this.spawnRow, this.spawnCol);
            case T:
                return new TPiece(this.spawnRow, this.spawnCol);
            case L:
                return new LPiece(this.spawnRow, this.spawnCol);
            case J:
                return new JPiece(this.spawnRow, this.spawnCol);
            case S:
                return new SPiece(this.spawnRow, this.spawnCol);
            case Z:
                return new ZPiece(this.spawnRow, this.spawnCol);
            default:
                throw new IllegalStateException("Unknown tetromino type: " + type);
        }
    }

}
