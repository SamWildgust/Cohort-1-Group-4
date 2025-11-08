package com.group1cohort4.escape;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

public class longboi {

    public Sprite sprite;
    Rectangle rect;

    public float speed = 4; // Same speed as the player, modify as necessary

    // Deals with the powerup the player uses
    public boolean canMove = true;
    public float stunTimer = 0;

    /**
     * Constructor for longboi/boss in SecondScreen.
     * This is used to place the sprite at random coordinates on the screen
     * @param texture - Used to turn into a sprite
     */
    public longboi(Texture texture) {

        // Sets the x and y as random coordinates within the boundaries of the screen
        float x = MathUtils.random(0, 100);
        float y = MathUtils.random(0, 100);

        // Instantiates the longboi sprite
        sprite = new Sprite(texture);
        sprite.setSize( 2f, 2f);
        sprite.setPosition(x, y);
        rect = new Rectangle(x,y,0.4f,0.4f);

    }

    /**
     * Called within SecondScreen, this is used to make longboi follow
     * the player and update the sprite position every frame
     * @param playerX - Players x-coordinate
     * @param playerY - Players y-coordinate
     */
    public void update(float playerX, float playerY) {

        rect.setPosition(sprite.getX(), sprite.getY()); // Sets the rectangle position everytime the sprite moves

        // When longboi is stunned, he cannot move.
        // The timer is decreased from 3
        if (!canMove) {
            stunTimer -= Gdx.graphics.getDeltaTime();
            if (stunTimer <= 0f) {
                canMove = true;
                stunTimer = 0f;
            }
            return;

        }

        Vector2 longboiPos = new Vector2(sprite.getX(), sprite.getY()); // Stores longbois position as a single value
        Vector2 playerPos = new Vector2(playerX, playerY); // Stores the players position as a single value


        // Direction for where longboi should move towards the player
        Vector2 direction = new Vector2(playerPos).sub(longboiPos).nor(); // Normalise at the end

        direction.scl(speed * Gdx.graphics.getDeltaTime()); // scale by speed & delta

        // What longbois new coords are and set these
        longboiPos.x += direction.x;
        longboiPos.y += direction.y;

        sprite.setPosition(longboiPos.x, longboiPos.y);



    }

    /**
     * When the player shoots at longboi and hits, he is stunned for 3 seconds
     */
    public void stun() {
        canMove = false;
        stunTimer = 3f;


    }




}