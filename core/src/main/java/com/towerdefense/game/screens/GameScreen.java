package com.towerdefense.game.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.towerdefense.game.map.GridMap;

public class GameScreen implements Screen {

    private OrthographicCamera camera;

    private ShapeRenderer shapeRenderer;
    private GridMap gridMap;

    private Viewport viewport;

    @Override
    public void show() {
    camera = new OrthographicCamera();
    viewport = new ScreenViewport(camera);
    viewport.apply();

    shapeRenderer = new ShapeRenderer();
    
    int tileSize = 64;

    int cols = Gdx.graphics.getWidth() / tileSize;
    int rows = Gdx.graphics.getHeight() / tileSize;

    gridMap = new GridMap(rows, cols, tileSize);

    System.out.println("GameScreen show() ejecutado");

    }

    @Override
    public void render(float delta) {
    if (gridMap == null) return;

    Gdx.gl.glClearColor(0.1f, 0.1f, 0.1f, 1);
    Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

    camera.update();
    shapeRenderer.setProjectionMatrix(camera.combined);

    gridMap.render(shapeRenderer);

    if (Gdx.input.isButtonJustPressed(Input.Buttons.LEFT)) {
        Vector3 worldPos = camera.unproject(
            new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0)
        );
        gridMap.handleClick(worldPos.x, worldPos.y);
        }
    }


    @Override public void resize(int width, int height) {
        viewport.update(width, height, true);
    }
    
    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}
    @Override public void dispose() {
        shapeRenderer.dispose();
    }
}
