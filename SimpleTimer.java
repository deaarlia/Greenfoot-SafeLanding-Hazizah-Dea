import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class SimpleTimer here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class SimpleTimer extends Actor
{
    private long lastMark = System.currentTimeMillis();
    /**
     * Returns the time elapsed (in milliseconds) since this timer was created,
     * or since reset() was called.
     */
    public long millisElapsed()
    {
        return System.currentTimeMillis() - lastMark;
    }

    /**
     * Reset the timer to 0.
     */
    public void mark()
    {
        lastMark = System.currentTimeMillis();
    }
}
