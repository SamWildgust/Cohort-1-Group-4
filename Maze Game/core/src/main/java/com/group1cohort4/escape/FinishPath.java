package com.group1cohort4.escape;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.math.Rectangle;

public class FinishPath {

    public Sprite sprite;
    public Rectangle rect;

    /**
     * Insantiates the path that the player walks to when they
     * finish the game
     * @param texture - Becomes the sprite for the path
     */
    public FinishPath(Texture texture) {

        sprite = new Sprite(texture);
        sprite.setSize(5f, 5f);
        sprite.setPosition(100, 75);
        rect = new Rectangle(100, 75, 5f, 5f);
    }


}
