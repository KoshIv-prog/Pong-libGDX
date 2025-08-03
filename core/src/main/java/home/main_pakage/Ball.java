package home.main_pakage;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

import java.util.List;

public class Ball {
    private Sprite ballSprite;

    private Rectangle ballBounds;

    private Vector2 ballVelocity;

    private float timer;

    public Ball(Texture texture, Float ballSpeedX, Float ballSpeedY, float x, float y, float width, float height) {
        ballBounds = new Rectangle(x, y, width, height);
        ballVelocity = new Vector2(ballSpeedX, ballSpeedY);

        ballSprite = new Sprite(texture);
        ballSprite.setSize(width, height);
        ballSprite.setPosition(x, y);
        timer = 0f;
    }

    public void ballLogic(float worldHigh, List<Pad> pads,float delta) {
        if (timer >= 0){
            timer -= delta;
            return;
        }

        ballBounds.x += ballVelocity.x*delta;
        ballBounds.y += ballVelocity.y*delta;

        if (ballBounds.getY() <= 0 || ballBounds.getY() >= worldHigh - ballBounds.getHeight()) {
            ballVelocity.y = -ballVelocity.y;
            ballBounds.setY(MathUtils.clamp(ballBounds.getY(), 0,worldHigh - ballBounds.getHeight()));
        }

        ballSprite.setPosition(ballBounds.getX(), ballBounds.getY());

        for (Pad pad : pads) {
            if (ballBounds.overlaps(pad.getPadBounds())){
                ballVelocity.x = -ballVelocity.x;
                float offset=(ballBounds.getY() + ballBounds.height / 2) - (pad.getY() + pad.getPadBounds().height / 2);
                ballVelocity.y += offset * 2;
            }
        }
    }
    public void draw(SpriteBatch batch) {
        ballSprite.draw(batch);
    }
    public Rectangle getBallBounds() {
        return ballBounds;
    }
    public Vector2 getBallVelocity() {
        return ballVelocity;
    }
    public void setTimer(float timer) {
        this.timer = timer;
        ballSprite.setPosition(ballBounds.getX(), ballBounds.getY());
    }
    public void dispose(){
        ballSprite.getTexture().dispose();
    }
}
