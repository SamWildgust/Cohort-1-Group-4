package com.group1cohort4.escape;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;

public class Powerup {

    public Sprite sprite;
    Rectangle rect;

    public boolean collected = false; // The powerup is not collected at generation of the level

    /**
     * Constructor for the powerup which instantiates the sprite
     * @param texture - Becomes the sprite
     */
    public Powerup(Texture texture) {

        sprite = new Sprite(texture);
        sprite.setSize(1.2f, 1.5f);

        sprite.setPosition(2, 2);

        rect = new Rectangle(2, 2, 1.2f, 1.5f);


    }


}
