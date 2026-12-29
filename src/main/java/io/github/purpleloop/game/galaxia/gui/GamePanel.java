package io.github.purpleloop.game.galaxia.gui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;

import javax.swing.JPanel;

/** A panel that displays the game view. */
public class GamePanel extends JPanel {

    /** Serial tag. */
    private static final long serialVersionUID = 4055981078017659619L;

    /** Game view width. */
    private static final int PANEL_WIDTH = 1280;
    
    /** Game view height. */
    private static final int PANEL_HEIGHT = 800;

    /** The game view constructor. */
    public GamePanel() {
        setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));        
    }

    @Override
    public void paint(Graphics g) {
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, PANEL_WIDTH, PANEL_WIDTH);
    }
    
}
