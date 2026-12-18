package views;

import javax.swing.JFrame;
import java.awt.BorderLayout;

import controllers.TetrisController;

/**
 * Represents the main application window for the Tetris game.
 *
 * The frame creates the game's controller and view panels, then arranges
 * the game board and information panel within the application window.
 *
 * @author Brady Reitmeyer
 * @see javax.swing.JFrame
 * @see java.awt.BorderLayout
 */
public class TetrisFrame extends JFrame {

    /**
     * Constructs and configures the main Tetris window.
     *
     * A single controller is shared between the game panel and information
     * panel so that both views display the same game state.
     */
    public TetrisFrame(){
        super("Tetris");

        TetrisController controller = new TetrisController();
        TetrisPanel gamePanel = new TetrisPanel(controller);
        GameInfoPanel infoPanel = new GameInfoPanel(controller);

        setLayout(new BorderLayout());

        this.add(gamePanel, BorderLayout.CENTER);
        this.add(infoPanel, BorderLayout.EAST);

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.pack();
        this.setLocationRelativeTo(null);
    }
}
