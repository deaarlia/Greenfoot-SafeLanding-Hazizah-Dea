import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Pohon_Kecil here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Pohon_Kecil extends Actor
{
    int speed = 3;
    int groundY = 350;
    
    public void act()
    {
    setLocation(getX() - speed, getY());
    
    if (isAtEdge()) 
        { 
            respawn();
        }
    
    }
    
    public void respawn()
    {
          // ambil ukuran dunia
        World world = getWorld();
        if (world != null) 
        {
            // posisi acak vertikal (tinggi)
            int randomX = Greenfoot.getRandomNumber(world.getWidth() + 50) + 25;

            // pindahkan pohon ke kanan layar
            setLocation(randomX + 300, world.getHeight() - 50);
        }
    }
}
