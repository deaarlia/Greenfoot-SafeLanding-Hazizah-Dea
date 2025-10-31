import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Doggy2 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Doggy2 extends Actor
{
    private GreenfootImage[] idle = new GreenfootImage[6];
    private int frame = 0;
    private int speed = 3;
    
    public Doggy2()
    {
        for (int i = 0; i < idle.length; i++) {
            idle[i] = new GreenfootImage("Anjing" + (i + 1) + ".png");
        }

        setImage(idle[0]);
    }
    
    public void act()
    {
        setLocation(getX() - speed, getY());
        animateIdle();
        
        if(isAtEdge())
        {
            getWorld().removeObject(this);
        }
    }
    
    public void animateIdle()
    {
        if (getWorld() != null && Greenfoot.getRandomNumber(8) == 0) {
            frame = (frame + 1) % idle.length;
            setImage(idle[frame]);
        }
    }
}
