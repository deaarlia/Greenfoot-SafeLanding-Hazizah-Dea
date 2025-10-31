import greenfoot.*;

public class Rumput2 extends Actor {
    private int speed = 2;
    private int offset = 0;
    private GreenfootImage tile;    // 1 ubin rumput (tileable)
    private GreenfootImage canvas;  // kanvas selebar world

    public Rumput2() {
        // pakai image default aktor sebagai tile
        tile = getImage();
    }

    protected void addedToWorld(World w) {
        // kanvas selebar layar, set jadi image aktor
        canvas = new GreenfootImage(w.getWidth(), tile.getHeight());
        setImage(canvas);

        // posisikan di bawah (contoh)
        setLocation(w.getWidth()/2, w.getHeight() - canvas.getHeight()/2);

        redraw();
    }

    public void act() {
        // geser ke kiri: offset bertambah dan dibungkus modulo lebar tile
        offset = (offset + speed) % tile.getWidth();
        redraw();
    }

    private void redraw() {
        canvas.clear();

        int tw = tile.getWidth();
        int cw = canvas.getWidth();

        // mulai gambar dari -offset, lalu tiling sampai menutup kanvas
        int startX = -offset;
        for (int x = startX; x < cw; x += tw) {
            canvas.drawImage(tile, x, 0);
        }
    }
}
