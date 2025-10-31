import greenfoot.*;
import java.util.List;

public class Protagonist extends Actor {
    double velocity = 0, gravity = 0.4, lift = -5;

    private int fireDelay = 6;
    private int fireCooldown = 0;

    private int health = 10;                 // nyawa pemain
    private long lastHitMs = 0;
    private static final long HIT_COOLDOWN_MS = 200; // i-frames singkat

    public void act() {
        flyControl();
        movePlane();
        shootControl();

        // --- kena peluru musuh? kalau mati, hentikan frame ini ---
        if (handleEnemyBulletHits()) return;

        // --- mati karena jatuh ke bawah? ---
        if (handleBottomDeath()) return;

        updateHud();
    }

    private void updateHud() {
        World w = getWorld();
        if (w != null) w.showText("HP: " + health, 40, 20);
    }

    private void flyControl() {
        if (Greenfoot.isKeyDown("space")) velocity = lift;
    }

    private void movePlane() {
        velocity += gravity;
        // Aman: hanya gerak kalau masih ada di world
        if (getWorld() != null) setLocation(getX(), (int)(getY() + velocity));
    }

    private void shootControl() {
        if (fireCooldown > 0) fireCooldown--;
        if (Greenfoot.isKeyDown("space") && fireCooldown == 0 && getWorld() != null) {
            Peluru p = new Peluru(10);
            getWorld().addObject(p, getX() + getImage().getWidth()/2, getY());
            fireCooldown = fireDelay;
        }
    }

    /** Kembalikan true jika pemain MATI akibat peluru musuh (agar act() segera return) */
    private boolean handleEnemyBulletHits() {
        World w = getWorld();
        if (w == null) return true;

        long now = System.currentTimeMillis();
        if (now - lastHitMs < HIT_COOLDOWN_MS) return false;

        List<PeluruMusuh> hits = getIntersectingObjects(PeluruMusuh.class);
        if (hits.isEmpty()) return false;

        // hapus semua peluru yang menyentuh & kurangi HP
        for (PeluruMusuh b : hits) {
            if (b.getWorld() != null) w.removeObject(b);
            health--;
            if (health <= 0) break;
        }
        lastHitMs = now;

        if (health <= 0) {
            dieSafely(w);
            return true; // SANGAT PENTING: hentikan eksekusi frame ini
        }
        return false;
    }

    /** Kembalikan true jika mati karena menyentuh dasar world */
    private boolean handleBottomDeath() {
        World w = getWorld();
        if (w == null) return true;
        if (getY() > w.getHeight() - 10) {
            // tampilkan pesan dulu saat world masih valid
            w.showText("GAME OVER", w.getWidth()/2, w.getHeight()/2);
            if (getWorld() != null) w.removeObject(this);
            Greenfoot.stop();
            return true;
        }
        return false;
    }

    /** Urutan aman: pakai world untuk hud, lalu hapus aktor, lalu stop */
    private void dieSafely(World w) {
        // w di-pass dari pemanggil saat masih valid
        w.showText("GAME OVER", w.getWidth()/2, w.getHeight()/2);
        if (getWorld() != null) w.removeObject(this);
        Greenfoot.stop();
    }
}
