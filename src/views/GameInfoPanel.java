package views;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;

import controllers.TetrisController;
import models.Tetromino;

/**
 * Displays additional information about the current Tetris game.
 *
 * The information panel displays the player's current score and a preview
 * of the tetromino that will become active after the current piece is
 * locked into the board.
 *
 * @author Brady Reitmeyer
 * @see javax.swing.JPanel;
 * @see java.awt.Color;
 * @see java.awt.Dimension;
 * @see java.awt.Font;
 * @see java.awt.Graphics;
 */
public class GameInfoPanel extends JPanel {
    // Class constants for rendering the GameInfoPanel
    private static final int PANEL_WIDTH = 150;
    private static final int PANEL_HEIGHT = TetrisPanel.BOARD_HEIGHT * TetrisPanel.CELL_SIZE;

    private final TetrisController controller;

    /**
     * Constructs an information panel using the specified game controller.
     *
     * @param controller the controller containing the current game state
     */
    public GameInfoPanel(TetrisController controller){
        this.controller = controller;
        this.setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));
        this.setBackground(new Color(25,25,25));
    }

    /**
     * Paints the current score and next-piece preview onto the panel.
     *
     * @param graphics the graphics context used to draw the panel
     */
    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);

        this.drawScore(graphics);
        this.drawNextPieceArea(graphics);
        this.drawNextPiece(graphics);
    }

    /**
     * Draws the player's current score near the top of the information panel.
     *
     * @param graphics the graphics context used to draw the score
     */
    private void drawScore(Graphics graphics) {
        graphics.setColor(Color.WHITE);
        graphics.setFont(new Font("SansSerif", Font.BOLD, 20));

        graphics.drawString("SCORE", 35, 45);
        graphics.setFont(new Font("SansSerif", Font.PLAIN, 24));

        String score = String.valueOf(this.controller.getScore());

        int scoreWidth = graphics.getFontMetrics().stringWidth(score);
        int scoreX = (this.getWidth() - scoreWidth) / 2;

        graphics.drawString(score, scoreX, 80);
    }

    /**
     * Draws the labeled area used to contain the next-piece preview.
     *
     * @param graphics the graphics context used to draw the preview area
     */
    private void drawNextPieceArea(Graphics graphics) {
        graphics.setColor(Color.WHITE);
        graphics.setFont(new Font("SansSerif", Font.BOLD, 20));

        graphics.drawString("NEXT", 45, 150);

        graphics.setColor(Color.DARK_GRAY);
        graphics.fillRect(20, 175, 110, 110);

        graphics.setColor(Color.BLACK);
        graphics.drawRect(20, 175, 110, 110);
    }

    /**
     * Calculates the minimum and maximum rows and columns occupied by
     * the tetromino's coordinates.
     *
     * The returned bounds are used to determine the dimensions of the
     * tetromino so that pieces of different shapes can be centered within
     * the "next piece" preview area.
     *
     * @param coordinates the board coordinates of the tetromino's blocks
     * @return an array containing the minimum row, maximum row,
     * minimum column, and maximum column
     */
    private int[] calculateBounds(int[][] coordinates) {
        int minRow = coordinates[0][Tetromino.ROW];
        int maxRow = minRow;
        int minCol = coordinates[0][Tetromino.COLUMN];
        int maxCol = minCol;

        for (int[] coordinate : coordinates) {
            minRow = Math.min(minRow, coordinate[Tetromino.ROW]);
            maxRow = Math.max(maxRow, coordinate[Tetromino.ROW]);
            minCol = Math.min(minCol, coordinate[Tetromino.COLUMN]);
            maxCol = Math.max(maxCol, coordinate[Tetromino.COLUMN]);
        }

        return new int[] { minRow, maxRow, minCol, maxCol };
    }

    /**
     * Draws the next tetromino centered within the preview area.
     *
     * The piece's bounding dimensions are calculated before drawing so
     * that its normal board spawn position does not affect its position
     * within the preview.
     *
     * @param graphics the graphics context used to draw the next piece
     */
    private void drawNextPiece(Graphics graphics) {
        Tetromino nextPiece = this.controller.getNextPiece();

        int[][] coordinates = nextPiece.getBlockCoordinates();
        Color pieceColor = nextPiece.getColor();

        int previewCellSize = 20;
        int[] bounds = this.calculateBounds(coordinates);

        /*
         * The bounds array contains:
         * [0] minimum row, [1] maximum row,
         * [2] minimum column, [3] maximum column.
         *
         * Adding one converts the difference between the minimum and
         * maximum coordinates into the number of cells occupied.
         */
        int pieceWidth = (bounds[3] - bounds[2] + 1) * previewCellSize;
        int pieceHeight = (bounds[1] - bounds[0] + 1) * previewCellSize;

        int previewX = 20;
        int previewY = 175;
        int previewWidth = 110;
        int previewHeight = 110;

        // Center the piece's bounding box inside the preview area.
        int startX = previewX + (previewWidth - pieceWidth) / 2;
        int startY = previewY + (previewHeight - pieceHeight) / 2;

        /*
         * Convert the piece's board coordinates into coordinates
         * relative to its own bounding box. This removes the piece's
         * normal spawn-position offset from the preview.
         */
        for (int[] coordinate : coordinates) {
            int relativeRow = coordinate[Tetromino.ROW] - bounds[0];
            int relativeCol = coordinate[Tetromino.COLUMN] - bounds[2];

            int x = startX + relativeCol * previewCellSize;
            int y = startY + relativeRow * previewCellSize;

            graphics.setColor(pieceColor);
            graphics.fillRect(x, y, previewCellSize, previewCellSize);
            graphics.setColor(Color.BLACK);
            graphics.drawRect(x, y, previewCellSize, previewCellSize);
        }
    }
}
