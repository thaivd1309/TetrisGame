package com.personal.Graphics;

import java.awt.Color;
import java.awt.Label;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import com.personal.GameLogic;

public class MainFrame {

    private GameLogic gameLogic;

    public MainFrame() {
        this.gameLogic = new GameLogic();
    }

    public MainFrame(GameLogic gameLogic) {
        this.gameLogic = gameLogic;
    }

    public void start() {
        // Declaring a Frame and Label
        JFrame frame = new JFrame("Tetris");
        frame.setBackground(Color.black);
        
        //score label
        JLabel scoreLabel = new JLabel("Score: 0");
        scoreLabel.setBounds(500, 100, 100, 100);
        scoreLabel.setForeground(Color.CYAN);
        frame.add(scoreLabel);
        gameLogic.scorLabel = scoreLabel;

        //game panel
        JPanel gamePanel = new StaticPanel(gameLogic);
        gamePanel.setLocation(100, 200);
        gamePanel.setFocusable(true);
        frame.add(gamePanel);

        //Setting the Size of the Frame
        frame.setSize(700, 1000);

        // Making the Frame visible
        frame.setVisible(true);

        try {
            gameLogic.start();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        //game end notification TODO
        JLabel gameEnd = new JLabel("Game End!");
        gameEnd.setBounds(200, 100, 200, 100);
        gameEnd.setForeground(Color.RED);
        frame.add(gameEnd);
        frame.repaint();
        // Using WindowListener for closing the window
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e)
            {
                gameLogic.close();
                System.exit(0);
            }
        });
    }
    
}