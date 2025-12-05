package com.personal.Shapes;

import java.util.ArrayList;
import java.util.Random;

import com.personal.Config;
import com.personal.Util.Pos;

public class SqShape extends Shape {
    public SqShape() {
        super();
        this.color = Config.shapeColor[(new Random().nextInt(3))];
        this.pos = new ArrayList<>();
        int width = Config.gameWidth / Config.gridWidth;
        int mid = width / 2 - 1;
        pos.add(new Pos(mid, 0));
        pos.add(new Pos(mid, 1));
        pos.add(new Pos(mid+1, 0));
        pos.add(new Pos(mid+1, 1));
        centerX = mid + 0.5;
        centerY = 0.5;
    }
}
