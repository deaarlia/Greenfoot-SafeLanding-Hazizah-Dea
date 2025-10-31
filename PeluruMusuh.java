import greenfoot.*;

public class PeluruMusuh extends Actor {
    private double speed;
    private double x, y;

    public PeluruMusuh(int speed) {
        this.speed = speed;
    }

    protected void addedToWorld(World w) {
        x = getX();
        y = getY();
    }

    public void act() {
        double rad = Math.toRadians(getRotation());
        x += Math.cos(rad) * speed;
        y += Math.sin(rad) * speed;
        setLocation((int)Math.round(x), (int)Math.round(y));

        checkCollisionOrOut();
    }

    private void checkCollisionOrOut() {
        World w = getWorld();
        if (w == null) return;

        // hilang jika menyentuh sisi kiri atau keluar dari area layar
        if (getX() <= 0 || getX() >= w.getWidth() || getY() < 0 || getY() >= w.getHeight()) {
            w.removeObject(this);
            return;
        }

        // hilang jika menabrak protagonis
        Actor pemain = getOneIntersectingObject(Protagonist.class);
        if (pemain != null) {
            w.removeObject(this);
        }
    }
}
