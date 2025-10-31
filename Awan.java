import greenfoot.*;

public class Awan extends Actor {
    // kecepatan geser (lebih kecil dari rumput untuk efek parallax)
    private int speed = 2;

    // buffer spawn di luar layar kanan
    private static final int ENTER_BUFFER = 32;

    // posisi horizontal "nyata" (boleh di luar bounds)
    private double xReal;
    private int halfW;
    private int yFixed;

    @Override
    protected void addedToWorld(World w) {
        // pastikan image sudah ada
        GreenfootImage img = getImage();
        if (img == null) {
            // kalau belum ada, cegah NPE (optional)
            setImage(new GreenfootImage(64, 32));
            img = getImage();
        }

        halfW = img.getWidth() / 2;

        // kunci Y supaya tidak berubah-ubah
        yFixed = getY();
        if (yFixed == 0) yFixed = w.getHeight() / 4; // fallback aman

        // mulai dari luar layar kanan (real position)
        xReal = w.getWidth() + halfW + ENTER_BUFFER;

        // tampilkan (Greenfoot akan clamp, itu oke)
        setLocation(Math.min(w.getWidth() - 1, (int)Math.round(xReal)), yFixed);
    }

    @Override
    public void act() {
        World w = getWorld();
        if (w == null) return;

        // geser real position ke kiri
        xReal -= speed;

        // jika sudah lewat kiri sepenuhnya, respawn ke luar kanan
        if (xReal < -halfW) {
            // lompat ke kanan lagi (di luar layar), lalu lanjut geser masuk
            xReal = w.getWidth() + halfW + ENTER_BUFFER;
        }

        // tampilkan di layar (boleh kena clamp oleh Greenfoot, aman)
        int xDraw = (int)Math.round(xReal);
        // clamp supaya tidak error saat sangat jauh di luar (jarang terjadi)
        xDraw = Math.max(-10000, Math.min(10000, xDraw));

        setLocation(xDraw, yFixed);
    }
}
