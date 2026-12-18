package ru.samsung.gamestudio.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;

import ru.samsung.gamestudio.Config;
import ru.samsung.gamestudio.MyGdxGame;
import ru.samsung.gamestudio.objects.MovingBackground;
import ru.samsung.gamestudio.utils.PointCounter;
import ru.samsung.gamestudio.utils.TextButton;

public class RestartScreen implements Screen {
    MyGdxGame myGdxGame;
    MovingBackground background;
    TextButton buttonRestart;
    PointCounter pointCounter;
    int gamePoints;
    public RestartScreen(MyGdxGame myGdxGame){
        this.myGdxGame = myGdxGame;
        background = new MovingBackground("Background.jpg");
        buttonRestart = new TextButton(100, 300, "Restart");
        pointCounter = new PointCounter(Config.SCR_WIDTH - Config.POINT_COUNTER_MARGIN_RIGHT, Config.SCR_HEIGHT - Config.POINT_COUNTER_MARGIN_TOP);
    }
    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0, 0, 1);
        myGdxGame.camera.update();
        Vector3 touch = myGdxGame.camera.unproject(new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0));
        if(Gdx.input.justTouched() && buttonRestart.isHit((int)touch.x, (int)touch.y)){
            myGdxGame.setScreen(myGdxGame.gameScreen);
            return;
        }
        myGdxGame.batch.setProjectionMatrix(myGdxGame.camera.combined);
        myGdxGame.batch.begin();
        background.draw(myGdxGame.batch);
        buttonRestart.draw(myGdxGame.batch);
        pointCounter.draw(myGdxGame.batch, gamePoints);
        myGdxGame.batch.end();
    }

    @Override
    public void resize(int width, int height) {

    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void hide() {

    }

    @Override
    public void dispose() {
        buttonRestart.dispose();
        pointCounter.dispose();
        background.dispose();
    }
}
