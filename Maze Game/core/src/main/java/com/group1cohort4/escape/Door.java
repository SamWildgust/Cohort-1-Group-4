package com.group1cohort4.escape;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.math.Rectangle;

public class Door {

    // Variables
    public Sprite sprite;
    Rectangle rect;

    // Instantiates the door so it can be used in different scripts
    public Door(Texture texture, float startX, float startY) {
        sprite = new Sprite(texture);
        sprite.setSize(3,3);
        sprite.setPosition(startX,startY);
        // (I WAS HAVING ISSUES WITH THE DOOR AND PLAYER HITBOXES AND THIS WAS THE ONLY WAY FOR IT TO WORK, PLS FIND WAY TO FIX?)
        rect = new Rectangle(startX+1.3f, startY+1, 3, 1.2f);
    }

}
