package com.group1cohort4.escape;

public class GameTimer {

    //Attributes of the timer
    public float remainingTime = 3f;
    ///Number of seconds left on the timer (technically 3f=300ms, but essentially equivalent to seconds due to decrement calculation,
    /// see FirstScreen render method for this)

    public boolean gameEnded = false;
    //The state of the game (ended/not ended)


    public boolean gamePaused = false;
    //The pause state of the game

}