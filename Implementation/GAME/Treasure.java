package metroidmaze;

import java.awt.*;

public class Treasure {

    public enum Type {

        KEY,
        CRYSTAL_BLUE,
        CRYSTAL_GREEN,
        CRYSTAL_RED,
        CRYSTAL_PURPLE,
        COIN,
        FIRE,
        TREASURE_BOX,
        FINAL_TREASURE
    }

    private Type type;

    private int x;
    private int y;

    private boolean collected;
    private boolean opened;

    private int value;

    public Treasure(
            Type type,
            int x,
            int y) {

        this.type = type;
        this.x = x;
        this.y = y;

        this.collected = false;
        this.opened = false;

        switch (type) {

            case COIN:
                value = 10;
                break;

            case CRYSTAL_BLUE:
                value = 20;
                break;

            case CRYSTAL_GREEN:
                value = 30;
                break;

            case CRYSTAL_RED:
                value = 40;
                break;

            case CRYSTAL_PURPLE:
                value = 50;
                break;

            default:
                value = 0;
                break;
        }
    }

    public Type getType() {
        return type;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getValue() {
        return value;
    }

    public boolean isCollected() {
        return collected;
    }

    public boolean isOpened() {
        return opened;
    }

    public void collect() {
        collected = true;
    }

    public void open() {
        opened = true;
    }

    // =====================================================
    // DRAW TREASURE
    // =====================================================

    public void draw(Graphics2D g) {

        if (collected) {
            return;
        }

        switch (type) {

            case KEY:
                drawKey(g);
                break;

            case CRYSTAL_BLUE:
                drawCrystal(
                        g,
                        new Color(70, 150, 255)
                );
                break;

            case CRYSTAL_GREEN:
                drawCrystal(
                        g,
                        new Color(80, 210, 100)
                );
                break;

            case CRYSTAL_RED:
                drawCrystal(
                        g,
                        new Color(230, 70, 70)
                );
                break;

            case CRYSTAL_PURPLE:
                drawCrystal(
                        g,
                        new Color(180, 80, 230)
                );
                break;

            case COIN:
                drawCoin(g);
                break;

            case FIRE:
                drawFire(g);
                break;

            case TREASURE_BOX:
                drawTreasureBox(g);
                break;

            case FINAL_TREASURE:
                drawFinalTreasure(g);
                break;
        }
    }

    // =====================================================
    // KEY
    // =====================================================

    private void drawKey(Graphics2D g) {

        g.setColor(
                new Color(220, 180, 60)
        );

        g.setStroke(
                new BasicStroke(5)
        );

        g.drawOval(
                x - 12,
                y - 15,
                20,
                20
        );

        g.drawLine(
                x + 5,
                y - 5,
                x + 25,
                y - 5
        );

        g.drawLine(
                x + 18,
                y - 5,
                x + 18,
                y + 5
        );

        g.drawLine(
                x + 24,
                y - 5,
                x + 24,
                y + 3
        );
    }

    // =====================================================
    // CRYSTAL
    // =====================================================

    private void drawCrystal(
            Graphics2D g,
            Color color) {

        g.setColor(color);

        g.fillPolygon(
                new int[]{
                        x,
                        x + 15,
                        x + 8,
                        x - 8,
                        x - 15
                },
                new int[]{
                        y - 25,
                        y - 5,
                        y + 25,
                        y + 25,
                        y - 5
                },
                5
        );

        g.setColor(Color.WHITE);

        g.drawLine(
                x,
                y - 20,
                x,
                y + 18
        );
    }

    // =====================================================
    // COIN
    // =====================================================

    private void drawCoin(Graphics2D g) {

        g.setColor(
                new Color(235, 190, 50)
        );

        g.fillOval(
                x - 13,
                y - 13,
                26,
                26
        );

        g.setColor(
                new Color(255, 225, 100)
        );

        g.drawOval(
                x - 8,
                y - 8,
                16,
                16
        );
    }

    // =====================================================
    // FIRE
    // =====================================================

    private void drawFire(Graphics2D g) {

        g.setColor(
                new Color(220, 70, 25)
        );

        g.fillOval(
                x - 13,
                y - 15,
                26,
                30
        );

        g.setColor(
                new Color(255, 170, 30)
        );

        g.fillOval(
                x - 8,
                y - 10,
                16,
                22
        );

        g.setColor(
                new Color(255, 230, 100)
        );

        g.fillOval(
                x - 4,
                y - 5,
                8,
                14
        );
    }

    // =====================================================
    // TREASURE BOX
    // =====================================================

    private void drawTreasureBox(Graphics2D g) {

        g.setColor(
                new Color(105, 60, 30)
        );

        g.fillRoundRect(
                x - 30,
                y - 20,
                60,
                40,
                8,
                8
        );

        g.setColor(
                new Color(190, 140, 45)
        );

        g.fillRect(
                x - 30,
                y - 3,
                60,
                7
        );

        g.setColor(
                new Color(230, 180, 60)
        );

        g.fillRect(
                x - 5,
                y - 5,
                10,
                14
        );
    }

    // =====================================================
    // FINAL TREASURE
    // =====================================================

    private void drawFinalTreasure(Graphics2D g) {

        g.setColor(
                new Color(210, 170, 50)
        );

        g.fillOval(
                x - 35,
                y - 25,
                70,
                50
        );

        g.setColor(
                new Color(255, 225, 100)
        );

        g.drawOval(
                x - 25,
                y - 15,
                50,
                30
        );

        g.setColor(Color.WHITE);

        g.fillOval(
                x - 7,
                y - 7,
                14,
                14
        );
    }
}
