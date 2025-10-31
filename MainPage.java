import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class MainPage here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class MainPage extends World
{
    GreenfootSound bgMusic = new GreenfootSound("BGM_Main_menu.wav");
    boolean isMusicPlaying = false;
    /**
     * Constructor for objects of class MainPage.
     * 
     */
    public MainPage()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(576, 324, 1); 
        
        prepare();
        
    }
    
    public void prepare(){
        
        isMusicPlaying = true;
        
        Doggy1 doggyBaik = new Doggy1();
        addObject(doggyBaik, 163, 277);
        
        Doggy2 doggyFiguran = new Doggy2();
        addObject(doggyFiguran, 314, 296);
        
        Information informasi = new Information();
        addObject(informasi, 293, 150);  
        
        if(Greenfoot.isKeyDown("space"))
        {
            Greenfoot.setWorld(new MyWorld());
            bgMusic.stop();
            isMusicPlaying = false;
        }
    }
}
