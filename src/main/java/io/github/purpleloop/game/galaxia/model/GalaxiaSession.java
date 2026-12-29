package io.github.purpleloop.game.galaxia.model;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/** A Galaxia game session. */
public class GalaxiaSession {

    /** Class logger. */
    private static final Logger LOG = LogManager.getLogger(GalaxiaSession.class);

    /** Is the session running ? */
    private boolean running;

    /** The galaxy. */
    private Galaxy galaxy;

    /** The sessionObserver */
    private SessionObserver sessionObserver;

    /**
     * The session constructor.
     * 
     * @param sessionObserver the session observer
     */
    public GalaxiaSession(SessionObserver sessionObserver) {
        this.running = true;
        this.sessionObserver = sessionObserver;
        this.galaxy = new Galaxy();
    }

    /** @return is the session running ? */
    public boolean isRunning() {
        return running;
    }

    /** Updates the game session. */
    public void updateSession() {

        galaxy.update();

        sessionObserver.sessionUpdated();
    }

    /** @return the explored galaxy */
    public Galaxy getGalaxy() {
        return galaxy;
    }

}
