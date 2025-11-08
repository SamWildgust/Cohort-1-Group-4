package com.group1cohort4.escape;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.math.Rectangle;

public class Door {

    // Variables
    public Sprite sprite;
    Rectangle rect;

    /**
     * Constructor for the door
     * @param texture - Texture from the Screen
     * @param xPos - Static X position
     * @param yPos - Static Y position
     */
    // Instantiates the door so it can be used in different scripts
    public Door(Texture texture, float xPos, float yPos) {

        // Instantiate the door sprite information
        sprite = new Sprite(texture);
        sprite.setSize(3,3);
        sprite.setPosition(xPos,yPos);

        // Setting the hitbox so when the player walks into it has some functionality (opens) this is not equal
        // to its actual coordinates, had issues with that
        rect = new Rectangle(xPos+1.3f, yPos+1, 3, 1.2f);

    }

}
