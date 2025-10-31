import greenfoot.*;

public class Doggy1 extends Actor {
    private GreenfootImage[] idle = new GreenfootImage[6];
    private int frame = 0;
    private int speed = 4;

    // timer terpisah
    private SimpleTimer animTimer = new SimpleTimer();
    private SimpleTimer respawnTimer = new SimpleTimer();

    // state respawn
    private boolean respawning = false;
    private static final int RESPAWN_DELAY_MS = 5000; // 5 detik
    private static final int ANIM_INTERVAL_MS = 120;  // ganti frame tiap 120 ms

    public Doggy1() {
        for (int i = 0; i < idle.length; i++) {
            idle[i] = new GreenfootImage("Doggy_idle" + (i + 1) + ".png");
        }
        setImage(idle[0]);
        animTimer.mark();
    }

    public void act() {
        // jika sedang respawn (invisible + delay), jangan animasi/jalan
        if (respawning) {
            if (respawnTimer.millisElapsed() >= RESPAWN_DELAY_MS) {
                // selesai delay → tampilkan lagi
                setAlpha(255);
                respawning = false;
            }
            return;
        }

        // gerak ke kiri
        setLocation(getX() - speed, getY());

        // animasi idle dengan interval tetap (tanpa RNG)
        if (animTimer.millisElapsed() >= ANIM_INTERVAL_MS) {
            frame = (frame + 1) % idle.length;
            setImage(idle[frame]);
            animTimer.mark();
        }

        // kalau keluar kiri, mulai proses respawn (sembunyikan + delay)
        if (isAtEdge()) {
            startRespawn();
        }
    }

    /** Mulai siklus respawn: sembunyikan & pindah ke kanan, tunggu 5 detik */
    private void startRespawn() {
        respawning = true;
        setAlpha(0);              // sembunyikan
        respawnTimer.mark();      // mulai hitung 5 detik
        // taruh di kanan, siap “masuk” lagi (frame berikutnya akan mulai bergerak)
        setLocation(576, 285);
    }

    /** Set transparansi ke semua frame saat ini */
    private void setAlpha(int a) {
        // karena setImage mengganti objek image, pastikan alpha diterapkan ke image aktif
        getImage().setTransparency(a);
    }
}
