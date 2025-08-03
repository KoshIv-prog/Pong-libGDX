package home.main_pakage;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;

public class Pad {
    private Sprite padSprite;

    private Rectangle padBounds;

    public Pad(Texture padTexture, Integer width, Integer height,  Float x, Float y) {
        padSprite = new Sprite(padTexture);
        padSprite.setSize(width, height);
        padSprite.setPosition(x, y);
        padBounds = new Rectangle(x, y,width, height);
    }

    public void movePadByY(Float speed) {
        padBounds.setY(padBounds.getY() + speed);
    }

    public void padLogic(Float mawHeight) {
        padBounds.setY(MathUtils.clamp(padBounds.getY(), 0, mawHeight));
        padSprite.setPosition(padBounds.getX(), padBounds.getY());
    }

    public void draw(SpriteBatch batch) {
        padSprite.draw(batch);
    }

    public void dispose() {
        padSprite.getTexture().dispose();
    }

    public Sprite getPadSprite() {
        return padSprite;
    }
    public Rectangle getPadBounds() {
        return padBounds;
    }
    public Float getX() {
        return padBounds.getX();
    }
    public Float getY() {
        return padBounds.getY();
    }
}
