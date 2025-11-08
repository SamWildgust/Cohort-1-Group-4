package com.group1cohort4.escape;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.math.Rectangle;

public class Tree {

    public Sprite sprite;
    Rectangle rect;


    /**
     * Constructor for the tree
     * @param texture - to make the sprite
     * @param x - randomised x coordinate produced in SecondScreen
     * @param y - randomised y coordinate produced in SecondScreen
     */
    public Tree(Texture texture, float x, float y) {
        sprite = new Sprite(texture);
        sprite.setSize(8f, 8f);

        sprite.setPosition(x, y);

        // rectangle for collisions
        rect = new Rectangle(x, y, sprite.getWidth(), sprite.getHeight());

    }

}
