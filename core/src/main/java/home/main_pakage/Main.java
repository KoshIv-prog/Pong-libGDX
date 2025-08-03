package home.main_pakage;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends ApplicationAdapter {
    private Integer pWidth = 1, pHeight = 10;


    private SpriteBatch batch;
    private Viewport viewport;
    private BitmapFont font;

    private Pad p1Pad;
    private Pad p2Pad;
    private List<Pad> pads;

    private float ballSpeed = 20f;
    private Ball ball;

    private ExitBounds exitBoundsLeft;
    private ExitBounds exitBoundsRight;

    @Override
    public void create() {
        Pixmap pixmap = new Pixmap(64, 64, Pixmap.Format.RGBA8888);
        pixmap.setBlending(Pixmap.Blending.None);
        pixmap.setColor(0, 0, 0, 0);
        pixmap.fill();
        pixmap.setColor(Color.WHITE);
        pixmap.fillCircle(32, 32, 32);
        Texture circleTexture = new Texture(pixmap);
        pixmap.fill();
        Texture rectTexture = new Texture(pixmap);
        pixmap.dispose();

        viewport = new FitViewport(70, 50);
        batch = new SpriteBatch();

        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal("fonts/OpenSans-Regular.ttf"));
        FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();
        parameter.size = 50;
        font = generator.generateFont(parameter);
        font.getData().setScale(0.04f);
        generator.dispose();


        p1Pad = new Pad(rectTexture, pWidth, pHeight,0f, viewport.getWorldHeight()/2-5);
        p2Pad = new Pad(rectTexture, pWidth, pHeight,viewport.getWorldWidth()-1, viewport.getWorldHeight()/2-5);
        pads = new ArrayList<>();
        pads.add(p1Pad);
        pads.add(p2Pad);

        ball = new Ball(circleTexture, ballSpeed, ballSpeed, viewport.getWorldWidth()/2-1, viewport.getWorldHeight()/2-1, 2, 2);

        exitBoundsLeft = new ExitBounds(ball,0, ballSpeed,font);
        exitBoundsRight = new ExitBounds(ball,viewport.getWorldWidth(),ballSpeed,font);
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);
    }

    @Override
    public void render() {
        input();
        logic();
        draw();
    }

    private void input() {
        float speed = 15f;
        float delta = Gdx.graphics.getDeltaTime();

        if(Gdx.input.isKeyPressed(Input.Keys.W)){
            p1Pad.movePadByY(speed*delta);
        }else if(Gdx.input.isKeyPressed(Input.Keys.S)){
            p1Pad.movePadByY(-speed*delta);
        }

        if(Gdx.input.isKeyPressed(Input.Keys.UP)){
            p2Pad.movePadByY(speed*delta);
        }else if(Gdx.input.isKeyPressed(Input.Keys.DOWN)){
            p2Pad.movePadByY(-speed*delta);
        }
    }

    private void logic() {
        float worldWidth = viewport.getWorldWidth();
        float worldHeight = viewport.getWorldHeight();
        float delta = Gdx.graphics.getDeltaTime();

        p1Pad.padLogic(worldHeight-pHeight);
        p2Pad.padLogic(worldHeight-pHeight);

        ball.ballLogic(worldHeight,pads,delta);

        exitBoundsLeft.exitBoundLogic((worldWidth-pWidth)/2,(worldHeight-pHeight)/2);
        exitBoundsRight.exitBoundLogic((worldWidth-pWidth)/2,(worldHeight-pHeight)/2);
    }


    private void draw() {
        ScreenUtils.clear(Color.BLACK);
        viewport.apply();
        batch.setProjectionMatrix(viewport.getCamera().combined);
        batch.begin();


        p1Pad.draw(batch);
        p2Pad.draw(batch);
        ball.draw(batch);

        exitBoundsLeft.draw(batch,viewport.getWorldWidth()-pWidth-12,viewport.getWorldHeight()-1);
        exitBoundsRight.draw(batch,pWidth,viewport.getWorldHeight()-1);

        batch.end();
    }



    @Override
    public void dispose() {
        batch.dispose();

        p1Pad.dispose();
        p2Pad.dispose();

        ball.dispose();
    }
}
