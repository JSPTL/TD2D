package com.towerdefense.game.map;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public class GridMap {
    
    private int rows;
    private int cols;
    private int tileSize;

    private int selectedRow = -1;
    private int selectedCol = -1;

    public GridMap(int rows, int cols, int tileSize) {
    this.rows = rows;
    this.cols = cols;
    this.tileSize = tileSize;
}

    public void handleClick(float x, float y) {
    int col = (int)(x / tileSize);
    int row = (int)(y / tileSize);

    if (col < 0 || col >= cols || row < 0 || row >= rows) {
        return;
    }

    selectedRow = row;
    selectedCol = col;
    }

    public void render(ShapeRenderer sr) {


    sr.begin(ShapeRenderer.ShapeType.Line);

    for (int r = 0; r <= rows; r++) {
        sr.line(0, r * tileSize, cols * tileSize, r * tileSize);
    }

    for (int c = 0; c <= cols; c++) {
        sr.line(c * tileSize, 0, c * tileSize, rows * tileSize);
    }

    sr.end();


    if (selectedRow != -1 && selectedCol != -1) {
        sr.begin(ShapeRenderer.ShapeType.Filled);
        sr.setColor(0, 1, 0, 0.4f);

        sr.rect(
            selectedCol * tileSize,
            selectedRow * tileSize,
            tileSize,
            tileSize
        );

        sr.end();
        sr.setColor(1, 1, 1, 1);
        }
    }
}