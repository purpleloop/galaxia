package io.github.purpleloop.game.galaxia.gui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.util.HashMap;
import java.util.Map;

import javax.swing.JPanel;

import io.github.purpleloop.game.galaxia.model.GalaxiaSession;
import io.github.purpleloop.game.galaxia.model.Galaxy;
import io.github.purpleloop.game.galaxia.model.Star;
import io.github.purpleloop.game.galaxia.model.StarType;

/** A panel that displays the game view. */
public class GamePanel extends JPanel {

    /** Serial tag. */
    private static final long serialVersionUID = 4055981078017659619L;

    /** Game view width. */
    private static final int PANEL_WIDTH = 1280;

    /** Game view height. */
    private static final int PANEL_HEIGHT = 800;

    /** Enhance display for specific stars ? */
    private static final boolean DISPLAY_SPECIFIC = false;

    /** Colors for each star type. */
    private static Map<StarType, Color> starColors;

    /** Sizes for each star type. */
    private static Map<StarType, Integer> starSizes;

    static {

        starColors = new HashMap<StarType, Color>();

        starColors.put(StarType.MASSIVE_BLUE, new Color(0xe7, 0xf8, 0xcf, 0xff));
        starColors.put(StarType.WHITE_YELLOW, new Color(0xff, 0xfd, 0x9b, 0x8f));
        starColors.put(StarType.YELLOW, new Color(0xff, 0xee, 0x7f, 0x8f));
        starColors.put(StarType.ORANGE_DWARF, new Color(0xff, 0xa0, 0x35, 0x8f));
        starColors.put(StarType.RED_DWARF, new Color(0xff, 0x36, 0x03, 0x4f));
        starColors.put(StarType.GIANT_RED, new Color(0xcd, 0x29, 0x00, 0xff));

        starSizes = new HashMap<StarType, Integer>();

        starSizes.put(StarType.MASSIVE_BLUE, 10);
        starSizes.put(StarType.WHITE_YELLOW, 8);
        starSizes.put(StarType.YELLOW, 6);
        starSizes.put(StarType.ORANGE_DWARF, 4);
        starSizes.put(StarType.RED_DWARF, 2);
        starSizes.put(StarType.GIANT_RED, 10);
    }

    /** Game session. */
    private transient GalaxiaSession gameSession;

    /** The game view constructor. */
    public GamePanel() {
        setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));
    }

    /**
     * Sets the session.
     * 
     * @param gameSession the game session
     */
    public void setSession(GalaxiaSession gameSession) {
        this.gameSession = gameSession;
    }

    @Override
    public void paint(Graphics g) {
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, PANEL_WIDTH, PANEL_WIDTH);

        if (gameSession != null) {

            for (Star star : gameSession.getGalaxy().getStars()) {

                StarType starType = star.getType();
                g.setColor(starColors.get(starType));

                double radius = star.getRadius() / Galaxy.MAX_RADIUS * PANEL_WIDTH / 2.0;
                double angle = star.getAngle();
                double z = star.getAltitude();

                int size = starSizes.get(starType) / 2;

                int x = (int) (PANEL_WIDTH / 2.0 + radius * Math.cos(angle) * 2.0 / 3.0
                        - radius * Math.sin(angle) * 2.0 / 3.0);
                int y = (int) (PANEL_HEIGHT / 2.0 + radius * Math.cos(angle) / 4.0
                        + radius * Math.sin(angle) / 4.0 + z / 2.0);

                g.fillOval(x, y, size, size);
            }

        }
    }

}
