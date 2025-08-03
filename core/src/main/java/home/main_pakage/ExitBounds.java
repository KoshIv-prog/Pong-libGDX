package home.main_pakage;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

public class ExitBounds {
    private Ball ball;

    private float xExit;

    private float ballSpeed;

    private BitmapFont font;

    private Integer score;

    public ExitBounds(Ball ball, float x, float ballSpeed, BitmapFont font) {
        this.ball = ball;
        this.xExit = x;
        this.ballSpeed = ballSpeed;
        this.font = font;
        this.score = 0;
    }

    public void exitBoundLogic(float halfWorldWidth, float halfWorldHeight) {
        Rectangle bounds = ball.getBallBounds();
        Vector2 velocity = ball.getBallVelocity();
        if(bounds.getX()<= xExit && xExit <= bounds.x+bounds.width ){
            bounds.setX(halfWorldWidth);
            bounds.setY(halfWorldHeight);
            velocity.y = (MathUtils.randomBoolean()) ?  -ballSpeed : ballSpeed  ;
            velocity.x = (MathUtils.randomBoolean()) ?  -ballSpeed : ballSpeed  ;

            score++;
            ball.setTimer(2f);
        }
    }
    public void draw(SpriteBatch batch, float x, float y) {
        font.draw(batch, "Score "+score, x, y);
    }
}
