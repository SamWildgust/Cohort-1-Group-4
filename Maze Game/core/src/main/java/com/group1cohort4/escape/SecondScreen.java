package com.group1cohort4.escape;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

public class SecondScreen implements Screen {

    Game game;
    GameTimer gameTimer;
    public boolean GameWon = false;

    ShapeRenderer healthBar;

    FitViewport viewport;
    SpriteBatch spriteBatch;

    Array<Tree> trees; // Random generation of trees
    Texture treeTexture;

    // For the camera following player
    OrthographicCamera hudCamera; // Stays fixed, controls the timer and healthbar etc
    OrthographicCamera camera; // Game world camera, follows player

    // To put the player on screen
    Texture playerTexture;
    Player playerSprite;

    // To put longboi on screen
    Texture longboiTexture;
    longboi longboiSprite;

    // To put the duck food bag on screen
    Texture bagTexture;
    Powerup DuckFood;

    // To put the sign on screen which points to the winning path
    Texture signTexture;
    Sprite signSprite;

    // To put the path on screen
    Texture finishPathTexture;
    FinishPath finishPathSprite;

    Texture duckSeedTexture;
    Array<Bullet> bullets; // Array of bullets as we have 3
    public float numofFood; // How many pieces of duck food can be thrown at longboi


    BitmapFont f;
    // Timer functionality and displayed timer (5 minutes currently)

    BitmapFont w;

    // Textures and sprites for the background on this screen
    Texture skyTexture;
    Texture floorTexture;

    Sprite skySprite;
    Sprite floorSprite;

    /**
     * Sets this screen
     * @param game - for when the screen changes from FirstScreen to this
     * @param gameTimer - adds the timer to the screen
     */
    public SecondScreen(Game game, GameTimer gameTimer) {
        this.game = game;
        this.gameTimer = gameTimer;
    }

    /**
     * This puts everything on screen (so that it can be drawn on screen, without render() these would
     * be unused
     */
    @Override
    public void show() {

        healthBar = new ShapeRenderer();

        spriteBatch = new SpriteBatch(); // Used to render 2D objects

        camera = new OrthographicCamera();
        viewport = new FitViewport(8, 5, camera);

        // For the camera following player
        hudCamera = new OrthographicCamera();
        hudCamera.setToOrtho(false, 8, 5);
        hudCamera.update();

        playerTexture = new Texture("player.png"); // Sets the chosen asset
        // Turns the Texture of the player into a Sprite, giving it a size and position
        playerSprite = new Player(game, playerTexture, 4, 2.5f); // Instantiates the player using the player script

        // Sets the sky sprite
        skyTexture = new Texture("blue.png");
        skySprite = new Sprite(skyTexture);

        // Sets the floor sprite and size
        floorTexture = new Texture("background2.png");
        floorSprite = new Sprite(floorTexture);
        floorSprite.setSize(150f, 150f);

        // Sets the longboi sprite through the longboi class
        longboiTexture = new Texture("longboi.png");
        longboiSprite = new longboi(longboiTexture);

        // Sets the duck food sprite through the powerup class
        bagTexture = new Texture("satchel.png");
        DuckFood = new Powerup(bagTexture);

        // Sets the pieces of duck food able to throw at player
        duckSeedTexture = new Texture("bullet.png");
        bullets = new Array<>();
        numofFood = 0;

        // Sets the sign sprite up with a height and position
        signTexture = new Texture("sign.png");
        signSprite = new Sprite(signTexture);
        signSprite.setSize(3,3);
        signSprite.setPosition(100, 78);

        // Sets the path up through the class
        finishPathTexture = new Texture("path.png");
        finishPathSprite = new FinishPath(finishPathTexture);

        // Sets timer font colour and scales (set to 0.1f as is lowest without becoming illegible)
        f = new BitmapFont();
        f.getData().setScale(0.1f);
        f.setColor(Color.WHITE);

        // Sets the font colour and scale for teh winning screen
        w = new BitmapFont();
        w.getData().setScale(0.1f);
        w.setColor(Color.WHITE);

        // Sets the tree texture a value and puts the tree
        treeTexture = new Texture("tree.png");
        trees = new Array<>(); // Makes trees a new array


        // For 1000 trees, randomise coordinates, add the texture and the coordinates
        // to the tree array so they can be randomly generated later
        for (int i = 0; i < 1000; i++) {
            float x = MathUtils.random(0, 100);
            float y = MathUtils.random(0, 100);
            trees.add(new Tree(treeTexture, x, y));

        }

    }

    /**
     * Draws and displays everything on screen
     * @param delta - used for time
     */
    @Override
    public void render(float delta) {
        float horizonY = camera.position.y + viewport.getWorldHeight() / 2f;


        //If the ESC key is pressed, the game is paused (the timer and ability to move stops).
        if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            gameTimer.gamePaused = !gameTimer.gamePaused;
            if (gameTimer.gamePaused) {
                this.pause();
                Gdx.graphics.setTitle("Uni Escape Paused: press ESC to resume");
            } else {
                this.resume();
                Gdx.graphics.setTitle("Uni Escape");
                return;
            }
        }

        ScreenUtils.clear(Color.BLACK); // Clears the screen

            // Camera position is set to the players centre and this is update every frame
            camera.position.set(playerSprite.sprite.getX(), playerSprite.sprite.getY(), 0);
        camera.update();

        // So the floor is only on the lower half of the camera (does not override the sky)
        floorSprite.setPosition(
                camera.position.x - floorSprite.getWidth()/2f,
                camera.position.y - floorSprite.getHeight()/2f
        );


        // Draws the floor using normal camera (as it moves when the player moves)
        spriteBatch.setProjectionMatrix(camera.combined);
        spriteBatch.begin();

        floorSprite.draw(spriteBatch);
        spriteBatch.end();

        // Draws the sky using the Hud camera (as it is static)
        spriteBatch.setProjectionMatrix(hudCamera.combined);
        spriteBatch.begin();
        skySprite.setSize(8f, 5f);
        // Update sky position to follow camera, covering top half of screen
        skySprite.setPosition(0,2f); // align top edge
        skySprite.draw(spriteBatch);
        spriteBatch.end();

        // Back to normal camera, drawing most assets
        spriteBatch.setProjectionMatrix(camera.combined);
        spriteBatch.begin();

        finishPathSprite.sprite.draw(spriteBatch);


        // Adds the player asset to the screen, only can move if the game hasn't been won
        if (!GameWon) {
            playerSprite.sprite.draw(spriteBatch);}

        // Adds the longboi asset to the screen
        longboiSprite.sprite.draw(spriteBatch);

        // For all the trees in the tree array, add these to the screen
        for (Tree tree : trees) {
            float treeY = tree.sprite.getY();
            // This ensures they are invisible until they are on the ground
            if (treeY <= (camera.position.y - 0.5f)) {
                tree.sprite.draw(spriteBatch);
            }
        }

            signSprite.draw(spriteBatch);


        // Draws the bullets if the last one has been removed off-screen after reaching longboi
        for (Bullet bullet : bullets) {
            if (bullet.rect.overlaps(longboiSprite.rect)) {
                bullet.targetHit = true;
                longboiSprite.stun();
                bullets.removeValue(bullet, true); // Remove from the array
            }
            else {
                bullet.update(delta);
                bullet.sprite.draw(spriteBatch);
            }


        }


        if (!DuckFood.collected) {
            // Draws the duck food on screen
            DuckFood.sprite.draw(spriteBatch);
        }
        else {
            if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) { // If space is pressed, the bullet is added to the array to be printed
                if(numofFood > 0) {
                    bullets.add(new Bullet(
                            duckSeedTexture,
                            playerSprite.sprite.getX(),
                            playerSprite.sprite.getY(),
                            longboiSprite.sprite.getX(),
                            longboiSprite.sprite.getY()
                    ));
                    numofFood--; // We have 1 less duck food to throw at longboi
                }
            }

        }

        // Stop drawing
        spriteBatch.end();

        // Using the HDD camera again
        spriteBatch.setProjectionMatrix(hudCamera.combined);
        spriteBatch.begin();

        // If the timer runs out
        if (!gameTimer.gameEnded && !gameTimer.gamePaused) {
            gameTimer.remainingTime -= (float) (delta*0.01);
            if (gameTimer.remainingTime <= 0) {
                gameTimer.remainingTime = 0;
                gameTimer.gameEnded = true;
                playerSprite.canMove = false;
                longboiSprite.canMove = false;
            }
        }

        // Draws the timer
        f.draw(spriteBatch, String.format("%.2f", gameTimer.remainingTime), 0.1f, 4.8f); // fixed coords
        if (gameTimer.gameEnded) {
            f.draw(spriteBatch, "GAME", 2f, 2f);
            f.draw(spriteBatch, "OVER", 2f, 1f);
        }

        // Draws "you escaped" if you got through the path
         if (playerSprite.rect.overlaps(finishPathSprite.rect)) {
             w.draw(spriteBatch,"YOU", 0f, 3.5f);
             w.draw(spriteBatch, "ESCAPED", 1f, 2.5f);
             GameWon = true;
             gameTimer.gamePaused = true;
         }

        spriteBatch.end();

         // Draws on the healthbar
        // The current bar width is whatever the players current health is - so decreases if the players health goes down
        float maxBarWidth = 1.6f;
        float currentBarWidth = playerSprite.health * (maxBarWidth / 8f);

        healthBar.setProjectionMatrix(hudCamera.combined);
        healthBar.begin(ShapeRenderer.ShapeType.Filled);
        healthBar.setColor(Color.RED);
        healthBar.rect(6f-maxBarWidth, 4.5f, currentBarWidth, 0.4f);  // width 1, height 0.4
        healthBar.end();

         if (!GameWon && !gameTimer.gameEnded) {
             // Calls the update method from the player screen for character movement and boundaries
             playerSprite.update(delta, viewport.getWorldWidth(), viewport.getWorldHeight());
             longboiSprite.update(playerSprite.sprite.getX(), playerSprite.sprite.getY());
         }


        // If the player and longboi collide, call hit() in the player class
        if (playerSprite.rect.overlaps(longboiSprite.rect)) {
            playerSprite.hit();
            // causes the game to be over if the players health is 0
            if (playerSprite.health <= 0) {
                gameTimer.remainingTime = 0f;
                playerSprite.canMove = false;
                longboiSprite.canMove = false;
            }
        }

        // Set the duck food to collected if the player walks into it
        if(playerSprite.rect.overlaps(DuckFood.rect)) {
            System.out.println("complete");
            DuckFood.collected = true;
            numofFood = 3;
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

    }

    /**
     * When the camera is paused, the player should not
     * be able to move.
     */
    @Override
    public void pause() {

        gameTimer.gamePaused = true;
        Gdx.input.setInputProcessor(null);
        playerSprite.canMove = false;
    }

    /**
     * After exiting the pause screen
     */
    @Override
    public void resume() {
        gameTimer.gamePaused = false;
        playerSprite.canMove = true;
    }

    @Override
    public void hide() {

    }

    @Override
    public void dispose() {
        // Disposes background textures
        treeTexture.dispose();
        skyTexture.dispose();
        floorTexture.dispose();

        // Disposes npc and player textures
        playerTexture.dispose();
        longboiTexture.dispose();
        signTexture.dispose();
        finishPathTexture.dispose();
        duckSeedTexture.dispose();
        treeTexture.dispose();

        // Disposes the batch
        spriteBatch.dispose();

        // Dispose font
        f.dispose();
    }
}
