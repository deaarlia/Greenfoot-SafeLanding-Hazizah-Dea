import greenfoot.*;

public class Antagonist extends Actor {
    // ====== gerak vertikal ======
    private double y;
    private double speedY = 2.0;
    private int minY, maxY;

    // ====== gerak horizontal (masuk dari kanan) ======
    private double xReal;           // posisi horizontal "nyata" (boleh di luar layar)
    private double speedX = 3.0;    // kecepatan masuk dari kanan
    private int halfW;

    // ====== tembak (tertunda 2 detik setelah masuk) ======
    private int bulletsPerSec = 2;    // laju tembak
    private int bulletSpeed   = 6;    // kecepatan peluru
    private long shotIntervalMs;
    private long nextShotAtMs;        // jadwal tembak berikutnya

    // ====== state machine ======
    private static final int ENTERING = 0;
    private static final int HOLDING  = 1;  // jeda sebelum menembak
    private static final int ACTIVE   = 2;  // menembak normal
    private int state = ENTERING;
    private long holdStartMs;
    private static final long HOLD_DURATION_MS = 2000; // 2 detik
    
    // ==== kesehatan (HP) ====
    private int health = 15; 
    
    @Override
    protected void addedToWorld(World w) {
        GreenfootImage img = getImage();
        int imgH = (img != null) ? img.getHeight() : 0;
        int imgW = (img != null) ? img.getWidth()  : 0;
        halfW = imgW / 2;

        // batas vertikal aman
        int baseMargin = 16;
        int margin = Math.max(baseMargin, imgH/2 + 4);
        minY = margin;
        maxY = w.getHeight() - margin;

        // pos awal (Y) dan clamp
        y = getY();
        if (y < minY) y = minY;
        if (y > maxY) y = maxY;

        // mulai di LUAR layar kanan (real), tapi tampil dipaksa di tepi kanan
        xReal = w.getWidth() + halfW + 24;         // di luar layar
        setLocation(w.getWidth() - 1, (int)Math.round(y));

        // setup tembakan
        shotIntervalMs = 1000L / Math.max(1, bulletsPerSec);
        nextShotAtMs   = System.currentTimeMillis() + shotIntervalMs; // tidak burst
    }

    public void act() {
        moveHorizontallyEnterThenHold();
        moveVerticallyBounce();

        if (state == ACTIVE) {
            autoShootOncePerTick();
        }
        
        checkHitByBullet();
    }

    private void moveHorizontallyEnterThenHold() {
        World w = getWorld();
        if (w == null) return;

        if (state == ENTERING) {
            xReal -= speedX;

            // tampilkan (clamp ke dalam world)
            int xDraw = (int)Math.round(xReal);
            if (xDraw < 0) xDraw = 0;
            if (xDraw > w.getWidth() - 1) xDraw = w.getWidth() - 1;
            setLocation(xDraw, (int)Math.round(y));

            // dianggap "sudah masuk" ketika seluruh sprite sudah sepenuhnya di dalam layar
            int fullyInsideX = w.getWidth() - halfW - 1; // setidaknya setengah lebar sudah masuk
            if (xReal <= fullyInsideX) {
                state = HOLDING;
                holdStartMs = System.currentTimeMillis();
            }

        } else if (state == HOLDING) {
            // tetap bergerak vertikal; posisi X dipertahankan (opsional bisa geser perlahan)
            setLocation(getX(), (int)Math.round(y));

            if (System.currentTimeMillis() - holdStartMs >= HOLD_DURATION_MS) {
                state = ACTIVE;
                // jadwalkan tembakan pertama setelah hold
                nextShotAtMs = System.currentTimeMillis() + shotIntervalMs;
            }

        } else {
            // ACTIVE: biarkan X tetap (atau tambahkan patrol horizontal jika mau)
            setLocation(getX(), (int)Math.round(y));
        }
    }

    /** Gerak naik–turun dengan pantulan */
    private void moveVerticallyBounce() {
        y += speedY;
        if (y >= maxY) { y = maxY; speedY = -Math.abs(speedY); }
        else if (y <= minY) { y = minY; speedY = Math.abs(speedY); }
    }

    /** Menembak maksimal 1x sesuai jadwal (tanpa burst) */
    private void autoShootOncePerTick() {
        World w = getWorld();
        if (w == null) return;

        long now = System.currentTimeMillis();
        if (now >= nextShotAtMs) {
            shootOne();
            nextShotAtMs += shotIntervalMs;

            // guard jika clock loncat jauh → jangan burst
            if (now - nextShotAtMs > 1500) {
                nextShotAtMs = now + shotIntervalMs;
            }
        }Classification Report:
              precision    recall  f1-score   support

           0       0.91      0.84      0.87      1678
           1       0.41      0.56      0.47       322

    accuracy                           0.80      2000
   macro avg       0.66      0.70      0.67      2000
weighted avg       0.83      0.80      0.81      2000


Confusion Matrix:
[[1413  265]
 [ 141  181]]
    }

    private void shootOne() {
        World w = getWorld();
        if (w == null) return;

        PeluruMusuh p = new PeluruMusuh(bulletSpeed);
        int spawnX = getX() - halfW - 10;  // dari "moncong" kiri
        int spawnY = getY();
        w.addObject(p, spawnX, spawnY);
        p.setRotation(180); // arah kiri
    }
    
    /* Deteksi tabrakan dengan peluru pemain */
    private void checkHitByBullet() {
        Actor Peluru = getOneIntersectingObject(Peluru.class);
        if (Peluru != null) {
            getWorld().removeObject(Peluru); // peluru pemain hilang
            health--;                        // kurangi nyawa

            if (health <= 0) {
                // musuh mati
                getWorld().removeObject(this);
                return;
            }
        }
    }
}
