package io.github.purpleloop.game.galaxia.gui;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.WindowConstants;

/** The graphical user interface main frame. */
public class Gui extends JFrame {

    /** Serial tag. */
    private static final long serialVersionUID = 1047648086252341915L;

    /** Constructor of the GUI. */
    public Gui() {
        super("Galaxia");
        JPanel mainPanel = new JPanel();
        setContentPane(mainPanel);
        pack();
    }

    /**
     * Program entry point.
     */
    public static void main() {

        Gui gui = new Gui();
        gui.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        gui.setVisible(true);
    }

}
