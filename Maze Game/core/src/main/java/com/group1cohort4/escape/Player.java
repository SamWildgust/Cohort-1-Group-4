package com.group1cohort4.escape;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;


public class Player {

    public Sprite sprite;
    Rectangle rect;

    // Constructor for player class, called for every screen/level
    public Player(Texture texture, float startX, float startY) {
        sprite = new Sprite(texture);
        sprite.setSize(0.4f, 0.4f);
        sprite.setPosition(startX, startY);
        rect = new Rectangle(startX, startY, 0.4f, 0.4f);

    }

    // Calls the movement and boundaries so that the player can move and not leave map boundaries
    public void update(float delta, float worldWidth, float worldHeight) {
        movement(delta);
        boundaries(worldWidth, worldHeight);

        rect.setPosition(sprite.getX(), sprite.getY()); // Sets the rectangle position everytime the player moves

    }

    private void movement(float delta) {
        float speed = 4f; // Static speed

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

    // Takes map height and width as variables
    private void boundaries(float width, float height) {

        // Store the characters width and height
        float playerWidth = sprite.getWidth();
        float playerHeight = sprite.getHeight();

        // Stops the player from being able to go off the screen
        sprite.setX(MathUtils.clamp(sprite.getX(), 0, width - playerWidth));
        sprite.setY(MathUtils.clamp(sprite.getY(), 0, height - playerHeight));

    }

}

