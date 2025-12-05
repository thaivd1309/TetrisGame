package com.personal.Graphics;

import javax.swing.*;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;

import com.personal.Config;
import com.personal.GameLogic;

public class StaticPanel extends JPanel{

    private GameLogic gameLogic;

    public StaticPanel(GameLogic gameLogic) {
        super();
        this.gameLogic = gameLogic;
        gameLogic.panel = this;
        addKeyListener(new GameKeyListener(gameLogic));
    }

    @Override
    public void paint(Graphics g) {
        //draw game panel
        int gameHeight = Config.gameHeight;
        int gameWidth = Config.gameWidth;
        int xpos = Config.xmargin;
        int ypos = Config.ymargin;
        int step = Config.gridWidth;

        boolean[][] board = gameLogic.board;
        for (int i = 0; i < gameWidth / step; i++) {
            for(int j = 0; j < gameHeight / step; j++) {
                if(board[i][j]) {
                    g.setColor(Color.GRAY);
                } else {
                    g.setColor(Color.BLACK);
                }
                g.fillRect(xpos + i*step, ypos + j*step, step, step);
            }
        }

        //add current shape
        gameLogic.shape.render(g);

        //draw border
        g.setColor(Color.white);
        g.drawLine(xpos, ypos, xpos, ypos + gameHeight);
        g.drawLine(xpos + gameWidth, ypos, xpos + gameWidth, ypos + gameHeight);
        g.drawLine(xpos, ypos + gameHeight, xpos + gameWidth, ypos + gameHeight);

        //draw grid
        g.setColor(Color.DARK_GRAY);
        for(int x = xpos + Config.gridWidth; x < Config.xmargin + gameWidth; x += Config.gridWidth) {
            g.drawLine(x, ypos, x, ypos + gameHeight);
        }
        for(int y = ypos + Config.gridWidth; y < Config.ymargin + gameHeight; y += Config.gridWidth) {
            g.drawLine(xpos, y, xpos + gameWidth, y);
        }

    }
    
    @Override
    public Dimension getPreferredSize() {
        // because no components are added to the JPanel, we will have a default sizxe of 0,0 so we instead force the JPanel to a size we want
        return new Dimension(Config.gameWidth, Config.gameHeight);
    }
}