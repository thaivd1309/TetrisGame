package com.personal;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JLabel;
import javax.swing.JPanel;

import com.personal.Shapes.Shape;
import com.personal.Util.Pos;

public class GameLogic {
    public boolean[][] board;
    public Shape shape;
    private boolean running = true;
    public JPanel panel;
    public int score = 0;
    public JLabel scorLabel;

    public GameLogic(){
        this.board = new boolean[Config.gameWidth / Config.gridWidth][Config.gameHeight / Config.gridWidth];
        this.shape = Shape.generateShape();
    }

    public GameLogic(boolean[][] board) {
        this.board = board;
        this.shape = Shape.generateShape();
    }

    public void start() throws InterruptedException {
        while (running) {
            if(!checkValid(shape.getPos())) {
                //game end
                running = false;
                break;
            }
            update();
            Thread.sleep(Config.speed);
        }
    }

    private void checkScore() {
        int collapseNum = 0;
        for(int y = board[0].length - 1; y >= 0; y--) {
            boolean collapse = true;
            for(int x = 0; x < board.length; x++) {
                if(!board[x][y]) {
                    collapse = false;
                    break;
                }
            }
            if(collapse) {
                for(int i = y - 1; i >= 0; i--) {
                    for(int j = 0; j < board.length; j++) {
                        board[j][i + 1] = board[j][i]; 
                    }
                }
                collapseNum++;
                y++;
            }
        }
        score += collapseNum * collapseNum;
    }

    public void update() {
        List<Pos> pos = shape.update();
        if(!checkValid(pos)) {
            //shape reached the end, add new shape
            for(Pos p : pos) {
                board[p.x][p.y - 1] = true;
            }
            checkScore();
            scorLabel.setText("Score: " + score);
            System.out.println("Score: " + score);
            this.shape = Shape.generateShape();
        }
        panel.repaint();
    }

    private boolean checkValid(List<Pos> pos) {
        for(Pos p : pos) {
            if(p.x < 0 || p.x >= board.length || p.y < 0 || p.y >= board[0].length)
                return false;
            if(board[p.x][p.y]) {
                return false;
            }
        }
        return true;
    }

    public void keyLeft() {
        List<Pos> pos = shape.getPos();
        List<Pos> newPos = new ArrayList<>();
        for(Pos p : pos) {
            Pos newP = new Pos(p.x-1, p.y);
            if(newP.x < 0 || board[newP.x][p.y]) {
                //illegal
                System.out.println("Illegal Key");
                return;
            }
            newPos.add(newP);
        }
        shape.setPos(newPos);
        shape.centerX--;
        panel.repaint();
    }

    public void keyRight() {
        List<Pos> pos = shape.getPos();
        List<Pos> newPos = new ArrayList<>();
        for(Pos p : pos) {
            Pos newP = new Pos(p.x+1, p.y);
            if(newP.x >= Config.gameWidth / Config.gridWidth || board[newP.x][p.y]) {
                //illegal
                System.out.println("Illegal Key");
                return;
            }
            newPos.add(newP);
        }
        shape.setPos(newPos);
        shape.centerX++;
        panel.repaint();
    }

    public void rotate() {
        List<Pos> newPos = shape.rotate();
        if(!checkValid(newPos)) {
            int min = Integer.MAX_VALUE;
            int max = Integer.MIN_VALUE;
            int offset = 0;
            for(Pos p : newPos) {
                if(p.x < min) {
                    min = p.x;
                }
                if(p.x > max) {
                    max = p.x;
                }
                if((p.x >= 0 && p.x < board.length && p.y >= 0 && p.y < board[0].length) && board[p.x][p.y])
                    //nothing happens because shape overlaps
                    return;
            }
            if(min < 0) {
                    offset = min;
            } else if(max >= Config.gameWidth / Config.gridWidth) {
                offset = Config.gameWidth / Config.gridWidth - max - 1;
            }
            for(Pos p : newPos) {
                p.x += offset;
            }
        }
        shape.setPos(newPos);
        panel.repaint();
    }

    public void close() {
        running = false;
    }
}
