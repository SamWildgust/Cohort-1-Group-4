package com.group1cohort4.escape;


import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

/** First screen of the application. Displayed after the application is created. */
public class FirstScreen implements Screen {


    Game game; // Class that manages screens

    // Variable for the size of the screen and cameras
    FitViewport viewport;
    SpriteBatch spriteBatch;
    OrthographicCamera camera;

    // Texture and sprite for the character, using the player class
    Texture playerTexture;
    Player playerSprite;

    // Texture and sprite for the door, using the door  class
    Texture doorTexture;
    Door doorSprite;

    // Texture and sprite for the key, using the key class
    Texture keyTexture;
    Key keySprite;

    // Texture for the background (doesn't require a sprite)
    Texture backgroundTexture;

    // Timer functionality and displayed timer (5 minutes currently)
    GameTimer gameTimer;
    BitmapFont f;

    // Currently not implemented
    Score playerScore;


    /**
     * Constructor for the screen
     * @param game - This is used so we can switch screens through Main
     * @param gameTimer - This is used to display the timer on the screen
     */
    public FirstScreen(Game game, GameTimer gameTimer) {

        this.game = game; // Will allow us to switch screens
        this.gameTimer = gameTimer; // Allows for timer to remain continuous between screens (levels)
        Gdx.graphics.setTitle("Uni Escape: Press ESC to start");
        this.gameTimer.gamePaused = true; // When you start playing, the game is set to pause

    }

    /**
     * This puts everything on screen (so that it can be drawn on screen, without render() these would
     * be unused
     */
    @Override
    public void show() {

        spriteBatch = new SpriteBatch(); // Used to render 2D objects
        camera = new OrthographicCamera();
        float worldWidth = 8f;
        float worldHeight = 5f;
        viewport = new FitViewport(worldWidth, worldHeight, camera);

        // Gives the chosen asset a texture and uses the respective class to instantiate
        // a sprite using its starting positions
        playerTexture = new Texture("player.png");
        playerSprite = new Player(game, playerTexture, 4, 2.5f);

        // Gives the chosen asset a texture and uses the respective class to instantiate
        // a sprite using its starting positions
        doorTexture = new Texture("ClosedDoor.png");
        doorSprite = new Door(doorTexture,6.23f, 1.2f);

        // Gives the chosen asset a texture and uses the respective class to instantiate
        // a sprite using its starting positions
        keyTexture = new Texture("tempKey.png");
        keySprite = new Key(keyTexture, 2f, 2f);

        // Gives the background a texture
        backgroundTexture = new Texture("background.png");

        // Sets timer font colour and scales (set to 0.1f as is lowest without becoming illegible)
        f = new BitmapFont();
        f.getData().setScale(0.1f);
        f.setColor(Color.WHITE);


    }

    /**
     * Used to draw and display everything on screen
     * @param delta - used in time
     */
    @Override
    public void render(float delta) {

        //If the ESC key is pressed, the game is paused (the timer and ability to move stops).
        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            gameTimer.gamePaused = !gameTimer.gamePaused;
            if (gameTimer.gamePaused) {
                this.pause();
                Gdx.graphics.setTitle("Uni Escape Paused: press ESC to resume");
                //Updates app title to indicate game state
            } else {
                this.resume();
                Gdx.graphics.setTitle("Uni Escape");
                //Reverts the title to original when game is resumed
                return;
            }
        }


        ScreenUtils.clear(Color.CLEAR); // Clears the screen (sets the background to black)
        viewport.apply(); // Sets the size of the screen
        camera.update(); // Updates position of camera

        spriteBatch.setProjectionMatrix(camera.combined); // Says to draw everything using the camera variable

        // Begins drawing everything on screen
        spriteBatch.begin();

        spriteBatch.draw(backgroundTexture, 0, 0, viewport.getWorldWidth(), viewport.getWorldHeight()); // draw the background

        // Adds the player asset to the screen
        playerSprite.sprite.draw(spriteBatch);

        // Adds the door asset to the screen
        doorSprite.sprite.draw(spriteBatch);

        // the collected is set to false initially through the Key class, meaning it can be drawn
        // on screen
        if(!keySprite.collected) {
            keySprite.sprite.draw(spriteBatch);
        }

        // If the timer reaches 0, the game is over
        if (!gameTimer.gameEnded && !gameTimer.gamePaused) {
            gameTimer.remainingTime -= (float) (delta*0.01);
            if (gameTimer.remainingTime <= 0) {
                gameTimer.remainingTime = 0;
                gameTimer.gameEnded = true;
            }
        }

        // Draws the timer on screen
        f.draw(spriteBatch, String.format("%.2f", gameTimer.remainingTime), 0f, 4.9f);


        // Displays "GAME OVER" text when the timer end i.e. the game ends.
        if (gameTimer.gameEnded) {
            f.getData().setScale(0.1f);
            f.draw(spriteBatch, "GAME", 2f, 2f);
            f.draw(spriteBatch, "OVER", 2f, 1f);
        }


        spriteBatch.end(); // Stops drawing

        if (!gameTimer.gamePaused) { //When game starts (paused) movement is disabled
            // Calls the update method from the player screen for character movement and boundaries
            playerSprite.update(delta, viewport.getWorldWidth(), viewport.getWorldHeight());
        }




        // If the player walks into the door, it checks if we have collected the key, and
        // if we have, you can open the door using E, otherwise you cant. then, once E is
        // pressed, the screen sets to SecondScreen
        if (playerSprite.rect.overlaps(doorSprite.rect)) { // If the rectangle for player and door collide
            if (keySprite.collected) {
                doorTexture = new Texture("tempdoor.png");
                doorSprite = new Door(doorTexture, 6.23f, 1.4f);
                if (Gdx.input.isKeyJustPressed(Input.Keys.E)) {
                    game.setScreen(new SecondScreen(game, gameTimer)); // Game timer can be reused on the SecondScreen
                }
            }
        }

        if (playerSprite.rect.overlaps(keySprite.rect)) {
            keySprite.collected = true;

        }
    }


    /**
     * Resizes everything if the camera is resized
     * @param width of screen
     * @param height of screen
     */
    @Override
    public void resize(int width, int height) {

        viewport.update(width, height, true); // true centers the camera
        // If the window is minimized on a desktop (LWJGL3) platform, width and height are 0, which causes problems.
        // In that case, we don't resize anything, and wait for the window to be a normal size before updating.
        if(width <= 0 || height <= 0) return;

    }

    /**
     * When the camera is paused, the player should not
     * be able to move.
     */
    @Override
    public void pause() {

        // Invoked when your application is paused.
        gameTimer.gamePaused = true;
        Gdx.input.setInputProcessor(null);
        playerSprite.canMove = false;


    }

    /**
     * After exiting the pause screen
     */
    @Override
    public void resume() {
        // Invoked when your application is resumed after pause.
        gameTimer.gamePaused = false;
        playerSprite.canMove = true;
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
        keySprite.sprite.getTexture().dispose();
        backgroundTexture.dispose();

        // Dispose the batch
        spriteBatch.dispose();

        // Dispose font
        f.dispose();

    }


}
