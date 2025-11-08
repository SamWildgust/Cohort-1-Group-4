package com.group1cohort4.escape;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

public class Bullet {

    public Sprite sprite;
    Rectangle rect;
    public Vector2 direction;

    public float speed = 40f;
    public boolean targetHit = false; // Checks if the bullet (duck food) has hit longboi

    /**
     *
     * @param texture - Turns the texture into a sprite
     * @param startx - Starting x coordinate (the player)
     * @param starty - Starting y coordinate (the player)
     * @param targetx - Target x coordinate (where longboi was when the shot was made)
     * @param targety - Target y coordinate (where longboi was when the shot was made)
     */
    public Bullet(Texture texture, float startx, float starty, float targetx, float targety) {

        // Instantiate the sprite data
        sprite = new Sprite(texture);
        sprite.setSize(0.6f, 0.6f);
        sprite.setPosition(startx, starty);

        rect = new Rectangle(startx, starty, 0.6f, 0.6f); // Handles collisions

        // Stores vectors for the start/target coordinate
        Vector2 start = new Vector2(startx, starty);
        Vector2 target = new Vector2(targetx, targety);

        direction = new Vector2(target).sub(start).nor();

    }

    /**
     * Moves the duck food towards longboi
     * @param delta - Used in the speed of the duck food
     */
    public void update(float delta) {

        sprite.translate(direction.x * speed * delta, direction.y * speed * delta);
        rect.setPosition(sprite.getX(), sprite.getY());



    }

}
