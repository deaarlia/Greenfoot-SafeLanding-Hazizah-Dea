import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class Peluru extends Actor
{
        private int speed = 10;

    public Peluru(int speed) {
        this.speed = speed;
    }

    public void act() {
        move(speed);              
        removeIfOutOfWorld();
        }

    private void removeIfOutOfWorld() {
        World w = getWorld();
        if (w == null) return;
        if (getX() >= w.getWidth()-1 || getX() <= 0 || getY() <= 0 || getY() >= w.getHeight()-1) {
            w.removeObject(this);
        }
    }
}
