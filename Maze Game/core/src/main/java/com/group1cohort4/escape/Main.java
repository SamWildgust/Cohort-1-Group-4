package com.group1cohort4.escape;

import com.badlogic.gdx.Game;


/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */

public class Main extends Game {
    /**
     * Creates the timer and displays the first screen first
     */
    @Override
    public void create() {
        GameTimer gameTimer = new GameTimer();

        setScreen(new FirstScreen(this, gameTimer));
    }
}
