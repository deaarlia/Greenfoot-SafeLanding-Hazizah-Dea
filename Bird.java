import greenfoot.*;

public class Bird extends Actor {
    private GreenfootImage[] idle = new GreenfootImage[6];
    private int frame = 0;
    private SimpleTimer timer = new SimpleTimer();
    private int frameInterval = 100;
    private int speed = 3;

    public Bird() {
        for (int i = 0; i < idle.length; i++) {
            idle[i] = new GreenfootImage("sprite_" + (i + 1) + ".png");
        }
        setImage(idle[0]);
        timer.mark();
    }

    public void act() {
        moveLeft();
        animateIdle();

        // 1) stop game jika tabrak pesawat (burung TIDAK dihapus)
        if (stopGameIfHitPlayer()) return;

        // 2) hapus burung jika kena peluru pemain
        if (removeIfHitPlayerBullet()) return;

        // 3) hapus burung jika sampai tepi kiri
        if (removeIfOutOfWorld()) return;
    }

    private void moveLeft() {
        if (getWorld() == null) return;
        setLocation(getX() - speed, getY());
    }

    private void animateIdle() {
        if (getWorld() == null) return;
        if (timer.millisElapsed() >= frameInterval) {
            frame = (frame + 1) % idle.length;
            setImage(idle[frame]);
            timer.mark();
        }
    }

    /** Game berhenti saat burung menabrak Protagonist (burung tidak dihapus). */
    private boolean stopGameIfHitPlayer() {
        World w = getWorld();
        if (w == null) return true;
        Protagonist p = (Protagonist) getOneIntersectingObject(Protagonist.class);
        if (p != null) {
            w.showText("GAME OVER", w.getWidth()/2, w.getHeight()/2);
            Greenfoot.stop();     // hentikan simulasi
            return true;          // hentikan act() frame ini
        }
        return false;
    }

    /** Burung hilang saat kena peluru pemain. Ganti 'Peluru' jika nama class-mu berbeda. */
    private boolean removeIfHitPlayerBullet() {
        World w = getWorld();
        if (w == null) return true;
        Peluru bullet = (Peluru) getOneIntersectingObject(Peluru.class);
        if (bullet != null) {
            if (bullet.getWorld() != null) w.removeObject(bullet);
            w.removeObject(this);   // burung hilang
            return true;
        }
        return false;
    }

    /** Burung hilang saat mencapai tepi kiri world. */
    private boolean removeIfOutOfWorld() {
        World w = getWorld();
        if (w == null) return true;
        if (getX() <= 0) {
            w.removeObject(this);
            return true;
        }
        return false;
    }
}
