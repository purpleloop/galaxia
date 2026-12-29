package io.github.purpleloop.game.galaxia.gui;

import java.awt.event.WindowEvent;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import io.github.purpleloop.game.galaxia.model.GalaxiaSession;
import io.github.purpleloop.game.galaxia.model.RunnableObserver;
import io.github.purpleloop.game.galaxia.model.SessionObserver;
import io.github.purpleloop.game.galaxia.model.SessionRunnable;

/** The graphical user interface main frame. */
public class GalaxiaGui extends JFrame implements RunnableObserver, SessionObserver {

    /** Class logger. */
    private static final Logger LOG = LogManager.getLogger(GalaxiaGui.class);

    /** Serial tag. */
    private static final long serialVersionUID = 1047648086252341915L;

    /** The current game session. */
    private GalaxiaSession gameSession;

    /** Constructor of the GUI. */
    public GalaxiaGui() {
        super("Galaxia");

        LOG.debug("Setting up the Galaxia GUI");

        createGameSession();

        GamePanel gamePanel = new GamePanel();
        setContentPane(gamePanel);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        pack();

        gamePanel.setSession(gameSession);

        LOG.debug("Setup GUI done");
    }

    /** Creates a new game session. */
    private void createGameSession() {

        gameSession = new GalaxiaSession(this);
        SessionRunnable sessionRunnable = new SessionRunnable(gameSession, this);

        Thread.startVirtualThread(sessionRunnable);
        LOG.info("Session runnable initiated");
    }

    @Override
    public void sessionUpdated() {
        repaint();
    }

    @Override
    public void runTerminated() {
        LOG.info("Session runnable terminated");
        closeFrameAndExit();
    }

    /** Close the frame and exit. */
    private void closeFrameAndExit() {
        LOG.debug("Close the window and exit");
        dispatchEvent(new WindowEvent(this, WindowEvent.WINDOW_CLOSING));
    }

    /**
     * Program entry point.
     */
    public static void main() {

        GalaxiaGui gui = new GalaxiaGui();
        SwingUtilities.invokeLater(() -> gui.setVisible(true));
    }

}
