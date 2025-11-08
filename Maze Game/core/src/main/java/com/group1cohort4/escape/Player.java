package com.group1cohort4.escape;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;


public class Player {

    private final Game game; // Used in boundaries
    public Sprite sprite;
    Rectangle rect;

    public boolean canMove = true;

    public float health = 3; // Used for the health bar/failing the game
    float damageDelay = 0;


    /** Constructor for player class, called for every screen/level
     *
     * @param game - used for boundaries
     * @param texture - use to draw the sprite
     * @param startX - Starting x-coordinate on screen
     * @param startY - Starting y-coordinate on screen
     */
    public Player(Game game, Texture texture, float startX, float startY) {
        this.game = game;
        sprite = new Sprite(texture);
        sprite.setSize(0.4f, 0.4f);
        sprite.setPosition(startX, startY);
        rect = new Rectangle(startX, startY, 0.4f, 0.4f);

    }

    /**
     * Calls the movement and boundaries so that the player can move and not leave map boundaries
      */
    public void update(float delta, float worldWidth, float worldHeight) {
        movement(delta);
        boundaries(worldWidth, worldHeight);

        rect.setPosition(sprite.getX(), sprite.getY()); // Sets the rectangle position everytime the player moves

        // So that the players health goes down every second, not instantly
        if (damageDelay > 0) {
            damageDelay -= delta;
        }

    }

    /**
     * Moves the player across the screen on input WASD and arrows
     * @param delta - used for speed
     */
    private void movement(float delta) {
        float speed = 4f; // Static speed

        if (canMove) {
            // Four if statements that cause the player to move when the corresponding keys are pressed
            if (Gdx.input.isKeyPressed(Input.Keys.RIGHT) || Gdx.input.isKeyPressed(Input.Keys.D))
                sprite.translateX(speed * delta);
            if (Gdx.input.isKeyPressed(Input.Keys.LEFT) || Gdx.input.isKeyPressed(Input.Keys.A))
                sprite.translateX(-speed * delta);
            if (Gdx.input.isKeyPressed(Input.Keys.UP) || Gdx.input.isKeyPressed(Input.Keys.W))
                sprite.translateY(speed * delta);
            if (Gdx.input.isKeyPressed(Input.Keys.DOWN) || Gdx.input.isKeyPressed(Input.Keys.S))
                sprite.translateY(-speed * delta);
        }



    }

    /** Stops the player from leaving the boundaries set
     * on screen
     * @param width - x boundary
     * @param height - y boundary
     */
    private void boundaries(float width, float height) {

        // Store the characters width and height
        float playerWidth = sprite.getWidth();
        float playerHeight = sprite.getHeight();

        // Checks which screen it is because the boundaries for Second Screen are much bigger
        // considering the camera follows the player instead of it being static and a basic screen

        if (game.getScreen() instanceof FirstScreen) {

            // Stops the player from being able to go off the screen
            sprite.setX(MathUtils.clamp(sprite.getX(), 0, width - playerWidth));
            sprite.setY(MathUtils.clamp(sprite.getY(), 0, height - playerHeight));

        }

        if (game.getScreen() instanceof SecondScreen) {
            sprite.setX(MathUtils.clamp(sprite.getX(), 0, 100));
            sprite.setY(MathUtils.clamp(sprite.getY(), 0, 100));
        }

    }

    /**
     * Deals with when longboi collides with the player - the players health goes down by 1.
     * This function makes sure the health decreases by a reasonable amount - so there is a delay by 1 second
     */
    public void hit() {
        if (damageDelay <= 0) {
            health -= 1;
            damageDelay = 1;
        }

        }
    }


