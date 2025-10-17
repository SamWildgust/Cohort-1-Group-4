package com.group1cohort4.escape;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

public class SecondScreen implements Screen {

    Game game;

    // Variable for the size of the screen
    FitViewport viewport;
    SpriteBatch spriteBatch;
    // Texture and sprite for the character, using the player class

    Texture playerTexture;
    Player playerSprite;

    Texture doorTexture;
    Door doorSprite;




    public SecondScreen(Game game) {
        this.game = game;

    }

    @Override
    public void show() {
        spriteBatch = new SpriteBatch(); // Used to render 2D objects
        viewport = new FitViewport(8, 5); // Sets size of the screen

        playerTexture = new Texture("player.png"); // Sets the chosen asset
        // Turns the Texture of the player into a Sprite, giving it a size and position
        playerSprite = new Player(playerTexture, 0, 2.5f); // Instantiates the player using the player script

        doorTexture = new Texture("tempdoor.png"); // Sets the chosen asset
        // Turns the Texture of the door into a Sprite, giving it a size and a position
        doorSprite = new Door(doorTexture,-1.22f, 1.2f);

    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(Color.BLUE); // Clears the screen (set as blue to make obvious)
        spriteBatch.setProjectionMatrix(viewport.getCamera().combined);
        spriteBatch.begin();

        // Adds the player asset to the screen
        playerSprite.sprite.draw(spriteBatch);
        // Adds the door asset to the screen
        doorSprite.sprite.draw(spriteBatch);

        spriteBatch.end();

        // Calls the update method from the player screen for character movement and boundaries
        playerSprite.update(delta, viewport.getWorldWidth(), viewport.getWorldHeight());

    }

    @Override
    public void resize(int width, int height) {

        viewport.update(width, height, true); // true centers the camera

    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void hide() {

    }

    @Override
    public void dispose() {

    }
}
