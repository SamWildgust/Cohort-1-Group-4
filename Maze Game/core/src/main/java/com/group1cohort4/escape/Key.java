package com.group1cohort4.escape;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.math.Rectangle;

import static com.badlogic.gdx.math.MathUtils.random;

public class Key {

    // Variables
    public Sprite sprite;
    Rectangle rect;

    // The key starts out uncollected, i.e. door locked
    public boolean collected = false;

    /**
     * Constructor for the instance of a key
     *
     * @param texture - Used to turn the key into a sprite
     * @param xPos - The x position on screen
     * @param yPos - The y position on screen
     */
    public Key(Texture texture, float xPos, float yPos) {

        sprite = new Sprite(texture);
        sprite.setSize(0.35f,0.35f);
        sprite.setPosition(xPos, yPos);

        // Rectangle was not aligned properly - this is accurate to an extent
        rect = new Rectangle(xPos-0.5f, yPos-0.3f, 1, 0.5f);

    }
}
