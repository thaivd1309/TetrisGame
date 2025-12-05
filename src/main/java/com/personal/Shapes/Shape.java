package com.personal.Shapes;

import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import com.personal.Config;
import com.personal.Util.Pos;


public abstract class Shape {

    protected List<Pos> pos;
    protected Color color;
    public double centerX;
    public double centerY;

    public List<Pos> rotate() {
        List<Pos> newPos = new ArrayList<>();
        for(Pos p : pos) {
            System.out.println(p.x + ", " + p.y + ". " + centerY);
            double x = (double) p.x;
            double y = (double) p.y;
            int newX = (int) Math.floor(y - centerY + centerX);
            int newY = (int) Math.floor((x - centerX)*(-1) + centerY);
            System.out.println(newX + ", " + newY);
            Pos newP = new Pos(newX, newY);
            newPos.add(newP);
        }
        return newPos;
    }

    public List<Pos> update() {
        for(Pos p : pos) {
            p.y++;
        }
        centerY++;
        return pos;
    };
    public void render(Graphics g) {
        g.setColor(color);

        for (Pos p : pos) {
            g.fillRect(Config.xmargin + p.x * Config.gridWidth, Config.ymargin + p.y * Config.gridWidth, Config.gridWidth, Config.gridWidth);
        }

    };

    public static Shape generateShape() {
        Shape shape;
        int i = new Random().nextInt(5);
        switch (i) {
            case 0:
                shape = new IShape();
                break;
            case 1:
                shape = new LShape();
                break;
            case 2:
                shape = new ZShape();
                break;
            case 3:
                shape = new TShape();
                break;
            case 4:
                shape = new SqShape();
                break;
            default:
                throw new UnknownError("Shape not Implemented");
        }
        return shape;
    }

    public List<Pos> getPos() {
        return this.pos;
    }  

    public void setPos(List<Pos> pos) {
        this.pos = pos;
    }
}
