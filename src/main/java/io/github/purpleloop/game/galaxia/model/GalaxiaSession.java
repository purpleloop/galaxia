package io.github.purpleloop.game.galaxia.model;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/** A Galaxia game session. */
public class GalaxiaSession {

    /** Class logger. */
    private static final Logger LOG = LogManager.getLogger(GalaxiaSession.class);

    /** Is the session running ? */
    private boolean running;

    // Dummy counter
    private int i = 0;

    /** The session constructor. */
    public GalaxiaSession() {
        running = true;
    }

    /** @return is the session running ? */
    public boolean isRunning() {
        return running;
    }

    /** Updates the game session. */
    public void updateSession() {

        LOG.debug("Session update {}", i);

        i++;
        if (i > 200) {
            running = false;
        }

    }

}
