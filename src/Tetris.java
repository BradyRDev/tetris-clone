import javax.swing.SwingUtilities;

import views.TetrisFrame;

/**
 * Provides the entry point for the Tetris application.
 *
 * @author Brady Reitmeyer
 * @see javax.swing.SwingUtilities
 */
public class Tetris {

    /**
     * Starts the Tetris application by creating and displaying
     * the main game window.
     *
     * @param vargs command-line arguments; not used by this application
     */
    public static void main(String[] vargs) {
        SwingUtilities.invokeLater(() -> {
            TetrisFrame frame = new TetrisFrame();
            frame.setVisible(true);
        });
    }
}