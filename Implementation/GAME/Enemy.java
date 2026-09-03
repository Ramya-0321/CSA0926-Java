package metroidmaze;

public class Enemy {

    private int room;
    private int x;
    private int y;
    private int speed;

    public Enemy(
            int room,
            int x,
            int y,
            int speed) {

        this.room = room;
        this.x = x;
        this.y = y;
        this.speed = speed;
    }

    public int getRoom() {
        return room;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getSpeed() {
        return speed;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void move(
            int dx,
            int dy) {

        x += dx;
        y += dy;
    }
}