package com.group1cohort4.escape;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

/** First screen of the application. Displayed after the application is created. */
public class FirstScreen implements Screen {

    Game game; // Class that manages screens

    // Variable for the size of the screen
    FitViewport viewport;
    SpriteBatch spriteBatch;
    // Texture and sprite for the character, using the player class

    Texture playerTexture;
    Player playerSprite;
    // Texture and sprite for the door, using the door  class
    Texture doorTexture;
    Door doorSprite;


    public FirstScreen(Game game) {
        this.game = game; // Will allow us to switch screens
    }

    @Override
    public void show() {

        spriteBatch = new SpriteBatch(); // Used to render 2D objects
        viewport = new FitViewport(8, 5); // Sets size of the screen

        playerTexture = new Texture("player.png"); // Sets the chosen asset
        // Turns the Texture of the player into a Sprite, giving it a size and position
        playerSprite = new Player(playerTexture, 4, 2.5f); // Instantiates the player using the player script

        doorTexture = new Texture("tempdoor.png"); // Sets the chosen asset
        // Turns the Texture of the door into a Sprite, giving it a size and a position
        doorSprite = new Door(doorTexture,6.23f, 1.2f);


    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(Color.BLACK); // Clears the screen
        viewport.apply(); // Sets the size of the screen
        spriteBatch.setProjectionMatrix(viewport.getCamera().combined);
        spriteBatch.begin();

        // Adds the player asset to the screen
        playerSprite.sprite.draw(spriteBatch);
        // Adds the door asset to the screen
        doorSprite.sprite.draw(spriteBatch);

        spriteBatch.end();

        // Calls the update method from the player screen for character movement and boundaries
        playerSprite.update(delta, viewport.getWorldWidth(), viewport.getWorldHeight());

        // If the rectangle for player and door collide
        if (playerSprite.rect.overlaps(doorSprite.rect)) {
            game.setScreen(new SecondScreen(game)); // switch to  the next screen
        }
    }

    @Override
    public void resize(int width, int height) {

        viewport.update(width, height, true); // true centers the camera


        // If the window is minimized on a desktop (LWJGL3) platform, width and height are 0, which causes problems.
        // In that case, we don't resize anything, and wait for the window to be a normal size before updating.
        if(width <= 0 || height <= 0) return;

        // Resize your screen here. The parameters represent the new window size.
    }

    @Override
    public void pause() {
        // Invoked when your application is paused.
    }

    @Override
    public void resume() {
        // Invoked when your application is resumed after pause.
    }

    @Override
    public void hide() {
        // This method is called when another screen replaces this one.
    }

    @Override
    public void dispose() {
        // Dispose textures, stops them from showing when the screen is switched
        playerSprite.sprite.getTexture().dispose();
        doorSprite.sprite.getTexture().dispose();

        // Dispose the batch
        spriteBatch.dispose();
    }
}
