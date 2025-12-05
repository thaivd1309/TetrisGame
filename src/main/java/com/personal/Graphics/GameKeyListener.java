package com.personal.Graphics;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.JFrame;

import com.personal.GameLogic;

public class GameKeyListener extends JFrame implements KeyListener {

    public GameLogic gameLogic;

    public GameKeyListener(GameLogic gameLogic) {
        this.gameLogic = gameLogic;
    }
    
    @Override
    public void keyTyped(java.awt.event.KeyEvent e) {
        
    }

    @Override
    public void keyPressed(java.awt.event.KeyEvent e) {
        // TODO Auto-generated method stub
        switch(e.getKeyCode()) {
            case KeyEvent.VK_LEFT:
                gameLogic.keyLeft();
                System.out.println("Key Left");
                break;
            case KeyEvent.VK_RIGHT:
                gameLogic.keyRight();
                System.out.println("Key Right");
                break;
            case KeyEvent.VK_DOWN:
                gameLogic.update();
                break;
            case KeyEvent.VK_SPACE:
                gameLogic.rotate();
                System.out.println("Key Space");
                break;
            default:
                System.out.println("Key: " + e.getKeyChar());
                break;
        }
    }

    @Override
    public void keyReleased(java.awt.event.KeyEvent e) {
        // TODO Auto-generated method stub
       
    }
    
}
