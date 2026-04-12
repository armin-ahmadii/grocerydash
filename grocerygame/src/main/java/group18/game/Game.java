package group18.game;


import group18.GamePanel;

import javax.swing.JFrame;

/**
 * Main game class for Grocery Game.
 */
public class Game extends JFrame {

    /**
     * Constructor for the Game class.
     */
    public Game() {
        setTitle("CMPT276 Grocery Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setResizable(false);

        GamePanel panel = new GamePanel();
        add(panel);

        setVisible(true);
        pack();
        setLocationRelativeTo(null);


    }
}
