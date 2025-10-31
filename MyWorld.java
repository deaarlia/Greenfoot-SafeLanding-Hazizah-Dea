import greenfoot.*;
import lang.stride.*;
import java.util.*;

public class MyWorld extends World {
    private long startTimeMs;
    private boolean antagonistSpawned = false;

    private final SimpleTimer birdTimer = new SimpleTimer();
    private int spawnInterval = 5000; // 5 detik
    private static final int MAX_BIRDS = 3;

    // ===== GLOBAL HEALTH =====
    private int maxHp = 10;
    private int hp     = maxHp;
    private boolean gameOver = false;
    
    public MyWorld() {
        super(576, 324, 1);
        startTimeMs = System.currentTimeMillis();
        birdTimer.mark(); 
        prepare();        
    }

    private void prepare() {
        addObject(new Awan(), 267, 107);

        Rumput3 rumputBase = new Rumput3();
        addObject(rumputBase, 288, 158);

        Rumput r1 = new Rumput();
        addObject(r1, 288, 162);
        addObject(new Rumput(), 288 + 576, 162);

        addObject(new Rumput2(), 288, 162);
        addObject(new Protagonist(), 75, 19);

        addObject(new Doggy1(), 576, 285);
        addObject(new Doggy2(), 574, 285);
        addObject(new Pohon_Kecil(), 393, 196);

        addObject(new Bird(), 574, 150);
    }

    public void act() {
        long elapsed = System.currentTimeMillis() - startTimeMs;
        
        if (!antagonistSpawned && elapsed >= 15_000L && getObjects(Antagonist.class).isEmpty()) {
            addObject(new Antagonist(), getWidth() - 1, getHeight() / 2);
            antagonistSpawned = true;
        }

        spawnBirdRandom();
    }

    private void spawnBirdRandom() {
        if (birdTimer.millisElapsed() >= spawnInterval) {
            birdTimer.mark();
            if (getObjects(Bird.class).size() >= MAX_BIRDS) return;

            int startX = getWidth() + 50;
            int randomY = Greenfoot.getRandomNumber(300) + 100;
            addObject(new Bird(), startX, randomY);
        }
    }

    
    public void gameOver() {
        if (gameOver) return;
        gameOver = true;

        // Hapus protagonis jika masih ada (opsional)
        Protagonist p = getObjects(Protagonist.class).isEmpty() ? null : getObjects(Protagonist.class).get(0);
        if (p != null && p.getWorld() != null) removeObject(p);

        showText("GAME OVER", getWidth()/2, getHeight()/2);
        Greenfoot.setWorld(new Aurora());
    }
    
}
