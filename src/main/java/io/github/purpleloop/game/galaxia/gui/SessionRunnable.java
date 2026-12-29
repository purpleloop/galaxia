package io.github.purpleloop.game.galaxia.gui;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import io.github.purpleloop.game.galaxia.model.GalaxiaSession;

/** The runnable for the game session. */
public class SessionRunnable implements Runnable {

    /** Class logger. */
    private static final Logger LOG = LogManager.getLogger(SessionRunnable.class);

    /** The simulation delay (in ms). */
    private static final int SIMULATION_DELAY = 100;

    /** The current game session.. */
    private GalaxiaSession gameSession;

    /** A runnable observer. */
    private RunnableObserver runnableObserver;

    /**
     * Creates a runnable for the game session.
     * 
     * @param gameSession the game session
     * @param runnableObserver a runnable observer
     */
    public SessionRunnable(GalaxiaSession gameSession, RunnableObserver runnableObserver) {

        this.gameSession = gameSession;
        this.runnableObserver = runnableObserver;
    }

    @Override
    public void run() {

        LOG.info("Starting the game session");

        while (gameSession.isRunning()) {

            LOG.debug("Update the game session");
            gameSession.updateSession();

            try {
                Thread.sleep(SIMULATION_DELAY);
            } catch (InterruptedException e) {
                LOG.error("Session thread has been interrupted", e);

                // Restore interrupted state
                Thread.currentThread().interrupt();
            }

        } // while -- running

        LOG.info("The session runnable is terminated");
        runnableObserver.runTerminated();
    }

}
