package com.personal;

import static org.junit.Assert.assertTrue;

import org.junit.Test;

import com.personal.Graphics.MainFrame;
import com.personal.Shapes.LShape;

public class MainFrameTest {
    @Test
    public void boardTest() {
        boolean[][] board = {
            {false, false, false, false, false, false, false, false, false, false},
            {false, false, false, false, false, false, false, false, false, false},
            {false, false, false, false, false, false, false, false, false, false},
            {false, false, false, false, false, false, false, false, false, false},
            {false, false, false, false, false, false, false, false, false, false},
            {false, false, false, false, false, false, false, false, false, false},
            {false, false, false, false, false, false, false, false, false, false},
            {false, false, false, false, false, false, false, false, false, false},
            {false, false, false, false, false, false, false, false, false, false},
            {false, false, false, false, false, false, false, false, false, false},
            {true,  false,  true,  true,  false,  true,  true,  false,  true,  true},
            {true,  true,  true,  true,  true,  true,  true,  true,  true,  true},
            {true,  true,  true,  true,  true,  true,  true,  true,  true,  true},
            {true,  true,  true,  true,  true,  true,  true,  true,  true,  true},
        };
        GameLogic gameLogic = new GameLogic(board);
        MainFrame frame = new MainFrame(gameLogic);
        frame.start();
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
    @Test
    public void testShapeRender() {
        GameLogic gameLogic = new GameLogic();
        gameLogic.shape = new LShape();
        new MainFrame(gameLogic).start();
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
}
