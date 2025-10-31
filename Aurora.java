import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Aurora here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Aurora extends World
{

    /**
     * Constructor for objects of class Aurora.
     * 
     */
    public Aurora()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(576, 324, 1); 
        showText("GAME OVER", getWidth()/2, getHeight()/2);
        
        if(Greenfoot.isKeyDown("space"))
        {
            Greenfoot.setWorld(new MyWorld());
        }
    }
}
