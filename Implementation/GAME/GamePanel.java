package metroidmaze;

import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import java.awt.*;
import java.awt.geom.Path2D;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.List;

public class GamePanel extends JPanel implements KeyListener {

    // =====================================================
    // ROOM SIZE
    // =====================================================
    
    private final int ROOM_X = 60;
    private final int ROOM_Y = 50;

    private final int ROOM_WIDTH = 850;
    private final int ROOM_HEIGHT = 550;

    private final int WALL = 45;

    // =====================================================
    // ROOM SYSTEM
    // =====================================================

    private int currentRoom = 1;

    private final String[] ROOM_THEMES = {
        "",
        "ANCIENT_RUINS",
        "ICE_CAVERN",
        "MUSHROOM_FOREST",
        "LAVA_CAVE",
        "CRYSTAL_CAVE",
        "WATER_RUINS",
        "SHADOW_DUNGEON",
        "TREASURE_CHAMBER"
    };

    // =====================================================
    // PLAYER
    // =====================================================

    private int playerX = ROOM_X + ROOM_WIDTH / 2;
    private int playerY = ROOM_Y + ROOM_HEIGHT / 2;

    private final int PLAYER_WIDTH = 30;
    private final int PLAYER_HEIGHT = 55;

    private final int PLAYER_SPEED = 5;

    // =====================================================
    // ENEMY
    // =====================================================

    private final int ENEMY_WIDTH = PLAYER_WIDTH;
    private final int ENEMY_HEIGHT = PLAYER_HEIGHT;

    private int enemyX;
    private int enemyY;

    // =====================================================
    // MAP MANAGER
    // =====================================================

    private MapManager mapManager;

    // =====================================================
    // CURRENT ROOM
    // =====================================================

    public int getCurrentRoom() {
        return currentRoom;
    }
    
    public int getPlayerX() {
    return playerX;
}

public int getPlayerY() {
    return playerY;
}

    // =====================================================
    // TREASURE / INVENTORY SYSTEM
    // =====================================================

    private final List<Treasure> treasures = new ArrayList<>();

    private int collectedKeys = 0;
    private int collectedBlue = 0;
    private int collectedGreen = 0;
    private int collectedRed = 0;
    private int collectedPurple = 0;
    private int collectedCoins = 0;
    private int collectedFire = 0;
    private int collectedBoxes = 0;
    private int collectedFinal = 0;


    // =====================================================
    // CONSTRUCTOR
    // =====================================================

    public GamePanel() {

    setBackground(Color.BLACK);

    setFocusable(true);

    addKeyListener(this);
    
    // Initialize MapManager
    mapManager = new MapManager();

    // Create collectibles for all 8 rooms
    createTreasures();

    setEnemyPosition();

    SwingUtilities.invokeLater(
            () -> requestFocusInWindow()
    );
}

    // =====================================================
    // PAINT
    // =====================================================

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 =
                (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        drawRoom(g2);

        // REDUCED MAP
        if (mapManager.isMapVisible()) {

            double mapScale = 0.60;
            int centerX = getWidth() / 2;
            int centerY = getHeight() / 2;

            g2.translate(centerX, centerY);
            g2.scale(mapScale, mapScale);
            g2.translate(-centerX, -centerY);

            mapManager.drawMap(
                    g2,
                    currentRoom
            );
        }

        g2.dispose();
    }

    // =====================================================
    // ENEMY CHECK
    // =====================================================

    private boolean hasEnemy() {

        return currentRoom == 2 ||
               currentRoom == 4 ||
               currentRoom == 6 ||
               currentRoom == 7;
    }

    // =====================================================
    // ENEMY POSITION
    // =====================================================

    private void setEnemyPosition() {

        switch (currentRoom) {

            case 2:

                enemyX = ROOM_X + 180;
                enemyY = ROOM_Y + 180;

                break;

            case 4:

                enemyX = ROOM_X + 180;
                enemyY = ROOM_Y + 180;

                break;

            case 6:

                enemyX = ROOM_X + 500;
                enemyY = ROOM_Y + 180;

                break;

            case 7:

                enemyX = ROOM_X + 500;
                enemyY = ROOM_Y + 300;

                break;

            default:

                enemyX = -100;
                enemyY = -100;

                break;
        }
    }

    // =====================================================
    // ROOM THEME SELECTOR
    // =====================================================

    private void drawRoomTheme(Graphics2D g) {

        switch (currentRoom) {

            case 1:
                drawAncientRuinsDetails(g);
                break;

            case 2:
                drawIceCavernTheme(g);
                break;

            case 3:
                drawMushroomForestTheme(g);
                break;

            case 4:
                drawLavaCaveTheme(g);
                break;

            case 5:
                drawCrystalCaveTheme(g);
                break;

            case 6:
                drawWaterRuinsTheme(g);
                break;

            case 7:
                drawShadowDungeonTheme(g);
                break;

            case 8:
                drawTreasureChamberTheme(g);
                break;

            default:
                break;
        }
    }

    // =====================================================
    // ROOM 2 - ICE CAVERN
    // =====================================================

    private void drawIceCavernTheme(Graphics2D g) {

        int x = ROOM_X + WALL;
        int y = ROOM_Y + WALL;

        int w = ROOM_WIDTH - WALL * 2;
        int h = ROOM_HEIGHT - WALL * 2;

        g.setColor(
                new Color(55, 85, 105)
        );

        g.fillPolygon(
                new int[]{
                        x + 60,
                        x + 105,
                        x + 90,
                        x + 130,
                        x + 75
                },
                new int[]{
                        y + 30,
                        y + 80,
                        y + 120,
                        y + 160,
                        y + 110
                },
                5
        );

        g.fillPolygon(
                new int[]{
                        x + w - 120,
                        x + w - 70,
                        x + w - 95,
                        x + w - 45
                },
                new int[]{
                        y + 50,
                        y + 100,
                        y + 145,
                        y + 190
                },
                4
        );

        int cx =
                ROOM_X + ROOM_WIDTH / 2;

        int cy =
                ROOM_Y + ROOM_HEIGHT / 2;

        g.setColor(
                new Color(80, 125, 150)
        );

        g.setStroke(
                new BasicStroke(3)
        );

        g.drawOval(
                cx - 75,
                cy - 75,
                150,
                150
        );

        g.drawOval(
                cx - 45,
                cy - 45,
                90,
                90
        );

        g.drawLine(
                cx - 75,
                cy,
                cx + 75,
                cy
        );

        g.drawLine(
                cx,
                cy - 75,
                cx,
                cy + 75
        );

        drawIceCrystal(
                g,
                x + 100,
                y + h - 80
        );

        drawIceCrystal(
                g,
                x + 260,
                y + 40
        );

        drawIceCrystal(
                g,
                x + w - 180,
                y + h - 100
        );

        drawIceCrystal(
                g,
                x + w - 90,
                y + 80
        );
    }

    private void drawIceCrystal(
            Graphics2D g,
            int x,
            int y) {

        g.setColor(
                new Color(100, 155, 180)
        );

        g.fillPolygon(
                new int[]{
                        x,
                        x + 15,
                        x + 8,
                        x - 8
                },
                new int[]{
                        y - 35,
                        y,
                        y + 35,
                        y
                },
                4
        );

        g.setColor(
                new Color(150, 195, 210)
        );

        g.drawLine(
                x,
                y - 30,
                x,
                y + 25
        );
    }

    // =====================================================
    // ROOM 3 - MUSHROOM FOREST
    // =====================================================

    private void drawMushroomForestTheme(
            Graphics2D g) {

        int x = ROOM_X + WALL;
        int y = ROOM_Y + WALL;

        int w = ROOM_WIDTH - WALL * 2;
        int h = ROOM_HEIGHT - WALL * 2;

        drawMushroom(
                g,
                x + 100,
                y + 100,
                35
        );

        drawMushroom(
                g,
                x + 220,
                y + 330,
                45
        );

        drawMushroom(
                g,
                x + 500,
                y + 100,
                30
        );

        drawMushroom(
                g,
                x + w - 100,
                y + 300,
                50
        );

        g.setColor(
                new Color(48, 70, 38)
        );

        g.setStroke(
                new BasicStroke(4)
        );

        g.drawLine(
                x + 50,
                y + h - 20,
                x + 130,
                y + h - 80
        );

        g.drawLine(
                x + 130,
                y + h - 80,
                x + 180,
                y + h - 40
        );

        g.drawLine(
                x + w - 50,
                y + h - 30,
                x + w - 130,
                y + h - 90
        );
    }

    private void drawMushroom(
            Graphics2D g,
            int x,
            int y,
            int size) {

        g.setColor(
                new Color(190, 65, 55)
        );

        g.fillArc(
                x - size / 2,
                y - size / 2,
                size,
                size / 2,
                0,
                180
        );

        g.setColor(
                new Color(205, 190, 150)
        );

        g.fillRect(
                x - 5,
                y,
                10,
                size / 2
        );

        g.setColor(
                new Color(240, 220, 170)
        );

        g.fillOval(
                x - size / 4,
                y - 8,
                7,
                7
        );

        g.fillOval(
                x + size / 8,
                y - 10,
                7,
                7
        );
    }

    // =====================================================
    // ROOM 4 - LAVA CAVE
    // =====================================================

    private void drawLavaCaveTheme(
            Graphics2D g) {

        int x = ROOM_X + WALL;
        int y = ROOM_Y + WALL;

        int w = ROOM_WIDTH - WALL * 2;
        int h = ROOM_HEIGHT - WALL * 2;

        drawLavaCrack(
                g,
                x + 100,
                y + 100
        );

        drawLavaCrack(
                g,
                x + 500,
                y + 80
        );

        drawLavaCrack(
                g,
                x + 250,
                y + 330
        );

        drawLavaCrack(
                g,
                x + w - 100,
                y + 280
        );

        int cx =
                ROOM_X + ROOM_WIDTH / 2;

        int cy =
                ROOM_Y + ROOM_HEIGHT / 2;

        g.setColor(
                new Color(120, 40, 15)
        );

        g.fillOval(
                cx - 90,
                cy - 45,
                180,
                90
        );

        g.setColor(
                new Color(220, 90, 20)
        );

        g.drawOval(
                cx - 75,
                cy - 30,
                150,
                60
        );
    }

    private void drawLavaCrack(
            Graphics2D g,
            int x,
            int y) {

        g.setColor(
                new Color(180, 55, 15)
        );

        g.setStroke(
                new BasicStroke(3)
        );

        g.drawLine(
                x,
                y,
                x + 35,
                y + 25
        );

        g.drawLine(
                x + 35,
                y + 25,
                x + 20,
                y + 60
        );

        g.drawLine(
                x + 35,
                y + 25,
                x + 70,
                y + 15
        );
    }

    // =====================================================
    // ROOM 5 - CRYSTAL CAVE
    // =====================================================

    private void drawCrystalCaveTheme(
            Graphics2D g) {

        int x = ROOM_X + WALL;
        int y = ROOM_Y + WALL;

        int w = ROOM_WIDTH - WALL * 2;
        int h = ROOM_HEIGHT - WALL * 2;

        drawCrystal(
                g,
                x + 100,
                y + 100,
                45
        );

        drawCrystal(
                g,
                x + 220,
                y + h - 50,
                55
        );

        drawCrystal(
                g,
                x + w - 130,
                y + 100,
                50
        );

        drawCrystal(
                g,
                x + w - 80,
                y + h - 100,
                40
        );

        int cx =
                ROOM_X + ROOM_WIDTH / 2;

        int cy =
                ROOM_Y + ROOM_HEIGHT / 2;

        g.setColor(
                new Color(85, 65, 105)
        );

        g.setStroke(
                new BasicStroke(3)
        );

        g.drawOval(
                cx - 65,
                cy - 65,
                130,
                130
        );

        g.drawOval(
                cx - 35,
                cy - 35,
                70,
                70
        );

        g.drawLine(
                cx - 65,
                cy,
                cx + 65,
                cy
        );

        g.drawLine(
                cx,
                cy - 65,
                cx,
                cy + 65
        );
    }

    private void drawCrystal(
            Graphics2D g,
            int x,
            int y,
            int size) {

        g.setColor(
                new Color(100, 75, 125)
        );

        g.fillPolygon(
                new int[]{
                        x,
                        x + size / 3,
                        x + size / 5,
                        x - size / 5,
                        x - size / 3
                },
                new int[]{
                        y - size,
                        y - size / 3,
                        y + size / 2,
                        y + size / 2,
                        y - size / 3
                },
                5
        );

        g.setColor(
                new Color(145, 120, 165)
        );

        g.drawLine(
                x,
                y - size,
                x,
                y + size / 3
        );
    }

    // =====================================================
    // ROOM 6 - WATER RUINS
    // =====================================================

    private void drawWaterRuinsTheme(
            Graphics2D g) {

        int x = ROOM_X + WALL;
        int y = ROOM_Y + WALL;

        int w = ROOM_WIDTH - WALL * 2;
        int h = ROOM_HEIGHT - WALL * 2;

        g.setColor(
                new Color(35, 70, 90)
        );

        g.fillOval(
                x + 50,
                y + 70,
                150,
                60
        );

        g.fillOval(
                x + w - 190,
                y + h - 120,
                160,
                65
        );

        drawWaterColumn(
                g,
                x + 150,
                y + 180
        );

        drawWaterColumn(
                g,
                x + w - 170,
                y + 210
        );

        int cx =
                ROOM_X + ROOM_WIDTH / 2;

        int cy =
                ROOM_Y + ROOM_HEIGHT / 2;

        g.setColor(
                new Color(55, 105, 120)
        );

        g.setStroke(
                new BasicStroke(3)
        );

        g.drawOval(
                cx - 70,
                cy - 45,
                140,
                90
        );

        g.drawOval(
                cx - 40,
                cy - 25,
                80,
                50
        );

        g.drawLine(
                cx - 70,
                cy,
                cx + 70,
                cy
        );
    }

    private void drawWaterColumn(
            Graphics2D g,
            int x,
            int y) {

        g.setColor(
                new Color(65, 75, 78)
        );

        g.fillRect(
                x,
                y,
                35,
                100
        );

        g.setColor(
                new Color(85, 100, 102)
        );

        g.fillRect(
                x - 7,
                y - 8,
                49,
                10
        );

        g.fillRect(
                x - 7,
                y + 96,
                49,
                10
        );

        g.setColor(
                new Color(40, 55, 58)
        );

        g.drawLine(
                x + 15,
                y + 20,
                x + 25,
                y + 50
        );

        g.drawLine(
                x + 25,
                y + 50,
                x + 12,
                y + 75
        );
    }

    // =====================================================
    // ROOM 7 - SHADOW DUNGEON
    // =====================================================

    private void drawShadowDungeonTheme(
            Graphics2D g) {

        int x = ROOM_X + WALL;
        int y = ROOM_Y + WALL;

        int w = ROOM_WIDTH - WALL * 2;

        g.setColor(
                new Color(18, 19, 24)
        );

        g.setStroke(
                new BasicStroke(4)
        );

        for (int i = 0; i < 8; i++) {

            int bx =
                    x + 40 + i * 85;

            g.drawLine(
                    bx,
                    y + 30,
                    bx,
                    y + 110
            );
        }

        drawChain(
                g,
                x + 120,
                y + 80
        );

        drawChain(
                g,
                x + w - 120,
                y + 100
        );

        int cx =
                ROOM_X + ROOM_WIDTH / 2;

        int cy =
                ROOM_Y + ROOM_HEIGHT / 2;

        g.setColor(
                new Color(50, 40, 60)
        );

        g.drawOval(
                cx - 75,
                cy - 75,
                150,
                150
        );

        g.drawOval(
                cx - 45,
                cy - 45,
                90,
                90
        );

        g.drawLine(
                cx - 60,
                cy - 60,
                cx + 60,
                cy + 60
        );

        g.drawLine(
                cx + 60,
                cy - 60,
                cx - 60,
                cy + 60
        );
    }

    private void drawChain(
            Graphics2D g,
            int x,
            int y) {

        g.setColor(
                new Color(75, 77, 82)
        );

        for (int i = 0; i < 5; i++) {

            g.drawOval(
                    x,
                    y + i * 22,
                    18,
                    28
            );
        }
    }

    // =====================================================
    // ROOM 8 - TREASURE CHAMBER
    // =====================================================

    private void drawTreasureChamberTheme(
            Graphics2D g) {

        int x = ROOM_X + WALL;
        int y = ROOM_Y + WALL;

        int w = ROOM_WIDTH - WALL * 2;
        int h = ROOM_HEIGHT - WALL * 2;

        drawTreasureChest(
                g,
                ROOM_X + ROOM_WIDTH / 2,
                ROOM_Y + ROOM_HEIGHT / 2 + 40
        );

        drawGoldPile(
                g,
                x + 100,
                y + h - 80
        );

        drawGoldPile(
                g,
                x + w - 130,
                y + h - 90
        );

        drawGoldPile(
                g,
                x + 80,
                y + 100
        );

        drawGoldPile(
                g,
                x + w - 100,
                y + 110
        );

        int cx =
                ROOM_X + ROOM_WIDTH / 2;

        int cy =
                ROOM_Y + 130;

        g.setColor(
                new Color(150, 115, 45)
        );

        g.setStroke(
                new BasicStroke(3)
        );

        g.drawOval(
                cx - 45,
                cy - 45,
                90,
                90
        );

        g.drawLine(
                cx - 45,
                cy,
                cx + 45,
                cy
        );

        g.drawLine(
                cx,
                cy - 45,
                cx,
                cy + 45
        );
    }

    private void drawTreasureChest(
            Graphics2D g,
            int x,
            int y) {

        g.setColor(
                new Color(95, 55, 25)
        );

        g.fillRoundRect(
                x - 55,
                y - 25,
                110,
                65,
                12,
                12
        );

        g.setColor(
                new Color(145, 100, 35)
        );

        g.fillRect(
                x - 55,
                y + 5,
                110,
                8
        );

        g.setColor(
                new Color(210, 165, 60)
        );

        g.fillRect(
                x - 7,
                y + 2,
                14,
                18
        );
    }

    private void drawGoldPile(
            Graphics2D g,
            int x,
            int y) {

        g.setColor(
                new Color(190, 145, 45)
        );

        g.fillOval(
                x,
                y,
                45,
                20
        );

        g.fillOval(
                x + 10,
                y - 12,
                35,
                18
        );

        g.fillOval(
                x + 25,
                y - 22,
                25,
                15
        );
    }

    // =====================================================
    // TREASURES / ITEMS
    // =====================================================

    private void createTreasures() {

        treasures.clear();

        // ROOM 1
        addTreasure(ROOM_X + 145, ROOM_Y + 185, "KEY", "🗝️", 1);
        addTreasure(ROOM_X + 640, ROOM_Y + 455, "COIN", "🪙", 1);
        addTreasure(ROOM_X + 330, ROOM_Y + 360, "BLUE", "💎", 1);

        // ROOM 2
        addTreasure(ROOM_X + 150, ROOM_Y + 430, "GREEN", "💎", 2);
        addTreasure(ROOM_X + 625, ROOM_Y + 180, "FIRE", "🔥", 2);
        addTreasure(ROOM_X + 370, ROOM_Y + 150, "COIN", "🪙", 2);

        // ROOM 3
        addTreasure(ROOM_X + 280, ROOM_Y + 190, "RED", "💎", 3);
        addTreasure(ROOM_X + 625, ROOM_Y + 430, "BOX", "📦", 3);
        addTreasure(ROOM_X + 470, ROOM_Y + 300, "KEY", "🗝️", 3);

        // ROOM 4
        addTreasure(ROOM_X + 170, ROOM_Y + 420, "PURPLE", "💎", 4);
        addTreasure(ROOM_X + 620, ROOM_Y + 185, "COIN", "🪙", 4);
        addTreasure(ROOM_X + 390, ROOM_Y + 330, "FIRE", "🔥", 4);

        // ROOM 5
        addTreasure(ROOM_X + 150, ROOM_Y + 190, "BLUE", "💎", 5);
        addTreasure(ROOM_X + 625, ROOM_Y + 430, "GREEN", "💎", 5);
        addTreasure(ROOM_X + 400, ROOM_Y + 155, "KEY", "🗝️", 5);

        // ROOM 6
        addTreasure(ROOM_X + 180, ROOM_Y + 430, "RED", "💎", 6);
        addTreasure(ROOM_X + 620, ROOM_Y + 190, "KEY", "🗝️", 6);
        addTreasure(ROOM_X + 390, ROOM_Y + 330, "COIN", "🪙", 6);

        // ROOM 7
        addTreasure(ROOM_X + 150, ROOM_Y + 190, "PURPLE", "💎", 7);
        addTreasure(ROOM_X + 625, ROOM_Y + 430, "BOX", "📦", 7);
        addTreasure(ROOM_X + 390, ROOM_Y + 160, "FIRE", "🔥", 7);

        // ROOM 8 - final room has several treasures
        addTreasure(ROOM_X + 180, ROOM_Y + 180, "BLUE", "💎", 8);
        addTreasure(ROOM_X + 330, ROOM_Y + 350, "GREEN", "💎", 8);
        addTreasure(ROOM_X + 500, ROOM_Y + 180, "RED", "💎", 8);
        addTreasure(ROOM_X + 600, ROOM_Y + 350, "PURPLE", "💎", 8);
        addTreasure(ROOM_X + ROOM_WIDTH / 2, ROOM_Y + 130, "FINAL", "👑", 8);
    }

    private void addTreasure(
            int x,
            int y,
            String type,
            String symbol,
            int room) {

        treasures.add(new Treasure(
                x, y, type, symbol, room
        ));
    }

    private void drawTreasures(Graphics2D g) {

        for (Treasure treasure : treasures) {

            if (treasure.room != currentRoom || treasure.collected) {
                continue;
            }

            drawTreasureSymbol(
                    g,
                    treasure.symbol,
                    treasure.x,
                    treasure.y
            );
        }
    }

    private void drawTreasureSymbol(
            Graphics2D g,
            String symbol,
            int x,
            int y) {

        Font oldFont = g.getFont();

        g.setFont(
                new Font(
                        "Segoe UI Emoji",
                        Font.PLAIN,
                        22
                )
        );

        g.setColor(Color.WHITE);

        FontMetrics fm = g.getFontMetrics();

        int drawX =
                x - fm.stringWidth(symbol) / 2;

        int drawY =
                y + (fm.getAscent() - fm.getDescent()) / 2;

        g.drawString(
                symbol,
                drawX,
                drawY
        );

        g.setFont(oldFont);
    }

    // =====================================================
    // COLLECT TREASURE WITH E
    // =====================================================

    private void collectNearbyTreasure() {

        for (Treasure treasure : treasures) {

            if (treasure.room != currentRoom || treasure.collected) {
                continue;
            }

            int dx = playerX - treasure.x;
            int dy = playerY - treasure.y;

            double distance =
                    Math.sqrt(
                            dx * dx +
                            dy * dy
                    );

            if (distance <= 65) {

                treasure.collected = true;

                addToInventory(treasure.type);

                repaint();

                return;
            }
        }
    }

    private void addToInventory(String type) {

        switch (type) {

            case "KEY":
                collectedKeys++;
                break;

            case "BLUE":
                collectedBlue++;
                break;

            case "GREEN":
                collectedGreen++;
                break;

            case "RED":
                collectedRed++;
                break;

            case "PURPLE":
                collectedPurple++;
                break;

            case "COIN":
                collectedCoins++;
                break;

            case "FIRE":
                collectedFire++;
                break;

            case "BOX":
                collectedBoxes++;
                break;

            case "FINAL":
                collectedFinal++;
                break;

            default:
                break;
        }
    }

    // =====================================================
    // TREASURE STORAGE GETTERS
    // Game.java can use these values to update the storage box.
    // =====================================================

    public int getCollectedKeys() {
        return collectedKeys;
    }
    

    public int getCollectedBlue() {
        return collectedBlue;
    }

    public int getCollectedGreen() {
        return collectedGreen;
    }

    public int getCollectedRed() {
        return collectedRed;
    }

    public int getCollectedPurple() {
        return collectedPurple;
    }

    public int getCollectedCoins() {
        return collectedCoins;
    }

    public int getCollectedFire() {
        return collectedFire;
    }

    public int getCollectedBoxes() {
        return collectedBoxes;
    }

    public int getCollectedFinal() {
        return collectedFinal;
    }

    // Compatibility getters for Game.java / storage UI
    public int getKeys() { return collectedKeys; }
    public int getBlueCrystals() { return collectedBlue; }
    public int getGreenCrystals() { return collectedGreen; }
    public int getRedCrystals() { return collectedRed; }
    public int getPurpleCrystals() { return collectedPurple; }
    public int getCoins() { return collectedCoins; }
    public int getFires() { return collectedFire; }
    public int getBoxes() { return collectedBoxes; }
    public int getFinalTreasures() { return collectedFinal; }

    // =====================================================
    // TREASURE DATA
    // =====================================================

    private static class Treasure {

        int x;
        int y;
        String type;
        String symbol;
        int room;
        boolean collected;

        Treasure(
                int x,
                int y,
                String type,
                String symbol,
                int room) {

            this.x = x;
            this.y = y;
            this.type = type;
            this.symbol = symbol;
            this.room = room;
            this.collected = false;
        }
    }

    // =====================================================
    // DRAW COMPLETE ROOM
    // =====================================================

    private void drawRoom(Graphics2D g) {

        Shape oldClip =
                g.getClip();

        g.clipRect(
                ROOM_X,
                ROOM_Y,
                ROOM_WIDTH,
                ROOM_HEIGHT
        );

        // BLACK BACKGROUND

        g.setColor(Color.BLACK);

        g.fillRect(
                0,
                0,
                getWidth(),
                getHeight()
        );

        // OUTER STONE AREA

        g.setColor(
                new Color(55, 57, 62)
        );

        g.fillRect(
                ROOM_X,
                ROOM_Y,
                ROOM_WIDTH,
                ROOM_HEIGHT
        );

        // INNER FLOOR

        int floorX =
                ROOM_X + WALL;

        int floorY =
                ROOM_Y + WALL;

        int floorWidth =
                ROOM_WIDTH - WALL * 2;

        int floorHeight =
                ROOM_HEIGHT - WALL * 2;

        g.setColor(
                new Color(27, 29, 34)
        );

        g.fillRect(
                floorX,
                floorY,
                floorWidth,
                floorHeight
        );

        // STONE FLOOR

        drawFloor(g);

        // ROOM THEME

        drawRoomTheme(g);

        // WALLS

        drawTopWall(g);

        drawBottomWall(g);

        drawLeftWall(g);

        drawRightWall(g);

        // VINES

        drawVines(
                g,
                ROOM_X + 275,
                ROOM_Y
        );

        drawVines(
                g,
                ROOM_X + 565,
                ROOM_Y
        );

        drawVines(
                g,
                ROOM_X + 720,
                ROOM_Y
        );

        // SKULL

        drawSkull(
                g,
                ROOM_X + ROOM_WIDTH / 2,
                ROOM_Y + 28
        );

        // COBWEBS

        drawCobweb(
                g,
                floorX + 5,
                floorY + 5,
                false
        );

        drawCobweb(
                g,
                floorX + 5,
                floorY + floorHeight - 5,
                true
        );

        // ROCKS

        drawRock(
                g,
                floorX + 30,
                floorY + 95
        );

        drawRock(
                g,
                floorX + 100,
                floorY + 265
        );

        drawRock(
                g,
                floorX + 365,
                floorY + 50
        );

        drawRock(
                g,
                floorX + 690,
                floorY + 175
        );

        drawRock(
                g,
                floorX + 430,
                floorY + 360
        );

        // SIDE VINES

        drawSideVines(
                g,
                ROOM_X + ROOM_WIDTH - WALL + 5,
                ROOM_Y + 150
        );

        // TREASURES / ITEMS

        drawTreasures(g);

        // DOORS

        drawDoors(g);

        // ENEMY

        if (hasEnemy()) {

            drawEnemy(
                    g,
                    enemyX,
                    enemyY
            );
        }

        // PLAYER

        drawPlayer(
                g,
                playerX,
                playerY
        );

        // ROOM NUMBER

        g.setColor(
                new Color(190, 190, 190)
        );

        g.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        16
                )
        );

        g.drawString(
                "ROOM " + currentRoom,
                ROOM_X + 15,
                ROOM_Y - 10
        );

        g.setClip(oldClip);
    }

    // =====================================================
    // ROOM 1 - ANCIENT RUINS
    // =====================================================

    private void drawAncientRuinsDetails(
            Graphics2D g) {

        int baseX =
                ROOM_X + WALL;

        int baseY =
                ROOM_Y + WALL;

        int cx =
                ROOM_X + ROOM_WIDTH / 2;

        int cy =
                ROOM_Y + ROOM_HEIGHT / 2 + 20;

        g.setColor(
                new Color(74, 75, 68)
        );

        g.setStroke(
                new BasicStroke(3)
        );

        g.drawOval(
                cx - 75,
                cy - 55,
                150,
                110
        );

        g.drawOval(
                cx - 45,
                cy - 32,
                90,
                64
        );

        g.drawLine(
                cx,
                cy - 55,
                cx,
                cy + 55
        );

        g.drawLine(
                cx - 75,
                cy,
                cx + 75,
                cy
        );

        g.drawLine(
                cx - 45,
                cy - 32,
                cx + 45,
                cy + 32
        );

        g.drawLine(
                cx + 45,
                cy - 32,
                cx - 45,
                cy + 32
        );

        int lx =
                baseX + 115;

        int ly =
                baseY + 125;

        g.setColor(
                new Color(80, 80, 73)
        );

        g.drawOval(
                lx,
                ly,
                55,
                55
        );

        g.drawLine(
                lx + 27,
                ly,
                lx + 27,
                ly + 55
        );

        g.drawLine(
                lx,
                ly + 27,
                lx + 55,
                ly + 27
        );

        int rx =
                baseX + 680;

        int ry =
                baseY + 100;

        g.drawOval(
                rx,
                ry,
                65,
                65
        );

        g.drawLine(
                rx + 10,
                ry + 50,
                rx + 55,
                ry + 15
        );

        g.drawLine(
                rx + 30,
                ry,
                rx + 30,
                ry + 65
        );

        drawAncientPillar(
                g,
                baseX + 70,
                baseY + 210
        );

        drawAncientPillar(
                g,
                baseX + 735,
                baseY + 250
        );

        g.setColor(
                new Color(15, 17, 20)
        );

        g.setStroke(
                new BasicStroke(2)
        );

        g.drawLine(
                baseX + 180,
                baseY + 365,
                baseX + 220,
                baseY + 390
        );

        g.drawLine(
                baseX + 220,
                baseY + 390,
                baseX + 205,
                baseY + 425
        );

        g.drawLine(
                baseX + 220,
                baseY + 390,
                baseX + 250,
                baseY + 405
        );

        g.drawLine(
                baseX + 600,
                baseY + 335,
                baseX + 635,
                baseY + 360
        );

        g.drawLine(
                baseX + 635,
                baseY + 360,
                baseX + 620,
                baseY + 395
        );

        g.drawLine(
                baseX + 350,
                baseY + 80,
                baseX + 380,
                baseY + 105
        );

        g.setColor(
                new Color(82, 82, 72)
        );

        drawSmallRune(
                g,
                baseX + 270,
                baseY + 390
        );

        drawSmallRune(
                g,
                baseX + 620,
                baseY + 420
        );
    }

    // =====================================================
    // ANCIENT PILLAR
    // =====================================================

    private void drawAncientPillar(
            Graphics2D g,
            int x,
            int y) {

        g.setColor(
                new Color(18, 19, 22)
        );

        g.fillRect(
                x + 8,
                y + 8,
                45,
                110
        );

        g.setColor(
                new Color(65, 66, 62)
        );

        g.fillRect(
                x,
                y,
                45,
                105
        );

        g.setColor(
                new Color(92, 93, 86)
        );

        g.fillRect(
                x + 5,
                y + 5,
                8,
                95
        );

        g.setColor(
                new Color(78, 79, 73)
        );

        g.fillRect(
                x - 7,
                y - 8,
                59,
                12
        );

        g.fillRect(
                x - 7,
                y + 98,
                59,
                12
        );

        g.setColor(
                new Color(35, 36, 34)
        );

        g.drawLine(
                x + 20,
                y + 20,
                x + 30,
                y + 42
        );

        g.drawLine(
                x + 30,
                y + 42,
                x + 18,
                y + 65
        );
    }

    // =====================================================
    // SMALL RUNE
    // =====================================================

    private void drawSmallRune(
            Graphics2D g,
            int x,
            int y) {

        g.drawOval(
                x,
                y,
                35,
                35
        );

        g.drawLine(
                x + 17,
                y,
                x + 17,
                y + 35
        );

        g.drawLine(
                x,
                y + 17,
                x + 35,
                y + 17
        );
    }

    // =====================================================
    // DOORS
    // =====================================================

    private void drawDoors(
            Graphics2D g) {

        if (hasRightDoor()) {

            drawDoor(
                    g,
                    "RIGHT"
            );
        }

        if (hasLeftDoor()) {

            drawDoor(
                    g,
                    "LEFT"
            );
        }

        if (hasTopDoor()) {

            drawDoor(
                    g,
                    "TOP"
            );
        }

        if (hasBottomDoor()) {

            drawDoor(
                    g,
                    "BOTTOM"
            );
        }
    }

    // =====================================================
    // DOOR CONNECTIONS
    // =====================================================

    private boolean hasRightDoor() {

        return currentRoom == 1 ||
               currentRoom == 3 ||
               currentRoom == 4 ||
               currentRoom == 5 ||
               currentRoom == 6 ||
               currentRoom == 7;
    }

    private boolean hasLeftDoor() {

        return currentRoom == 1 ||
               currentRoom == 3 ||
               currentRoom == 4 ||
               currentRoom == 5 ||
               currentRoom == 6 ||
               currentRoom == 7;
    }

    private boolean hasTopDoor() {

        return currentRoom == 1 ||
               currentRoom == 6;
    }

    private boolean hasBottomDoor() {

        return currentRoom == 1 ||
               currentRoom == 2 ||
               currentRoom == 6 ||
               currentRoom == 7;
    }

    // =====================================================
    // DRAW DOOR
    // =====================================================

    private void drawDoor(
            Graphics2D g,
            String direction) {

        int doorX;
        int doorY;

        if (direction.equals("RIGHT")) {

            doorX =
                    ROOM_X +
                    ROOM_WIDTH -
                    WALL - 8;

            doorY =
                    ROOM_Y + 285;

            drawDoorBody(
                    g,
                    doorX,
                    doorY,
                    78,
                    155
            );
        }

        else if (direction.equals("LEFT")) {

            doorX =
                    ROOM_X - 25;

            doorY =
                    ROOM_Y + 285;

            drawDoorBody(
                    g,
                    doorX,
                    doorY,
                    78,
                    155
            );
        }

        else if (direction.equals("TOP")) {

            doorX =
                    ROOM_X +
                    ROOM_WIDTH / 2 -
                    39;

            doorY =
                    ROOM_Y - 20;

            drawDoorBody(
                    g,
                    doorX,
                    doorY,
                    78,
                    70
            );
        }

        else if (direction.equals("BOTTOM")) {

            doorX =
                    ROOM_X +
                    ROOM_WIDTH / 2 -
                    39;

            doorY =
                    ROOM_Y +
                    ROOM_HEIGHT -
                    30;

            drawDoorBody(
                    g,
                    doorX,
                    doorY,
                    78,
                    70
            );
        }
    }

    // =====================================================
    // DOOR BODY
    // =====================================================

    private void drawDoorBody(
            Graphics2D g,
            int doorX,
            int doorY,
            int doorWidth,
            int doorHeight) {

        g.setColor(
                new Color(45, 47, 51)
        );

        g.fillRoundRect(
                doorX - 14,
                doorY - 28,
                doorWidth + 28,
                doorHeight + 40,
                38,
                38
        );

        g.setColor(
                new Color(82, 85, 90)
        );

        g.drawRoundRect(
                doorX - 13,
                doorY - 27,
                doorWidth + 26,
                doorHeight + 38,
                37,
                37
        );

        g.setColor(
                new Color(82, 48, 27)
        );

        g.fillRoundRect(
                doorX,
                doorY,
                doorWidth,
                doorHeight,
                22,
                22
        );

        g.setColor(
                new Color(52, 30, 20)
        );

        for (int i = 1; i < 5; i++) {

            int px =
                    doorX + i * 15;

            g.drawLine(
                    px,
                    doorY + 8,
                    px,
                    doorY + doorHeight - 8
            );
        }

        g.setColor(
                new Color(52, 55, 59)
        );

        if (doorHeight > 100) {

            g.fillRect(
                    doorX,
                    doorY + 43,
                    doorWidth,
                    9
            );

            g.fillRect(
                    doorX,
                    doorY + 105,
                    doorWidth,
                    9
            );
        }

        g.setColor(
                new Color(20, 20, 20)
        );

        g.fillOval(
                doorX + doorWidth - 25,
                doorY + doorHeight / 2 - 5,
                12,
                15
        );
    }

    // =====================================================
    // PLAYER MOVEMENT
    // =====================================================

    private void movePlayer(
            int dx,
            int dy) {

        int newX =
                playerX + dx;

        int newY =
                playerY + dy;

        int leftLimit =
                ROOM_X +
                WALL +
                PLAYER_WIDTH / 2;

        int rightLimit =
                ROOM_X +
                ROOM_WIDTH -
                WALL -
                PLAYER_WIDTH / 2;

        int topLimit =
                ROOM_Y +
                WALL +
                PLAYER_HEIGHT / 2;

        int bottomLimit =
                ROOM_Y +
                ROOM_HEIGHT -
                WALL -
                PLAYER_HEIGHT / 2;

        // =================================================
        // RIGHT
        // =================================================

        if (newX > rightLimit) {

            if (currentRoom == 1) {

                changeRoom(
                        3,
                        true
                );

                return;
            }

            if (currentRoom == 3) {

                changeRoom(
                        5,
                        true
                );

                return;
            }

            if (currentRoom == 4) {

                changeRoom(
                        1,
                        true
                );

                return;
            }

            if (currentRoom == 5) {

                changeRoom(
                        6,
                        true
                );

                return;
            }

            if (currentRoom == 6) {

                changeRoom(
                        7,
                        true
                );

                return;
            }

            if (currentRoom == 7) {

                changeRoom(
                        8,
                        true
                );

                return;
            }
        }

        // =================================================
        // LEFT
        // =================================================

        if (newX < leftLimit) {

            if (currentRoom == 3) {

                changeRoom(
                        1,
                        false
                );

                return;
            }

            if (currentRoom == 5) {

                changeRoom(
                        3,
                        false
                );

                return;
            }

            if (currentRoom == 1) {

                changeRoom(
                        4,
                        false
                );

                return;
            }

            if (currentRoom == 6) {

                changeRoom(
                        5,
                        false
                );

                return;
            }

            if (currentRoom == 7) {

                changeRoom(
                        6,
                        false
                );

                return;
            }

            if (currentRoom == 8) {

                changeRoom(
                        7,
                        false
                );

                return;
            }
        }

        // =================================================
        // TOP
        // =================================================

        if (newY < topLimit) {

            if (currentRoom == 1) {

                currentRoom = 2;

                playerX =
                        ROOM_X +
                        ROOM_WIDTH / 2;

                playerY =
                        ROOM_Y +
                        ROOM_HEIGHT -
                        WALL -
                        80;

                setEnemyPosition();

                repaint();

                return;
            }

            if (currentRoom == 6) {

                currentRoom = 1;

                playerX =
                        ROOM_X +
                        ROOM_WIDTH / 2;

                playerY =
                        ROOM_Y +
                        ROOM_HEIGHT -
                        WALL -
                        80;

                setEnemyPosition();

                repaint();

                return;
            }
        }

        // =================================================
        // BOTTOM
        // =================================================

        if (newY > bottomLimit) {

            if (currentRoom == 1) {

                currentRoom = 6;

                playerX =
                        ROOM_X +
                        ROOM_WIDTH / 2;

                playerY =
                        ROOM_Y +
                        WALL +
                        80;

                setEnemyPosition();

                repaint();

                return;
            }

            if (currentRoom == 2) {

                currentRoom = 1;

                playerX =
                        ROOM_X +
                        ROOM_WIDTH / 2;

                playerY =
                        ROOM_Y +
                        WALL +
                        80;

                setEnemyPosition();

                repaint();

                return;
            }

            if (currentRoom == 6) {

                currentRoom = 7;

                playerX =
                        ROOM_X +
                        ROOM_WIDTH / 2;

                playerY =
                        ROOM_Y +
                        WALL +
                        80;

                setEnemyPosition();

                repaint();

                return;
            }

            if (currentRoom == 7) {

                currentRoom = 8;

                playerX =
                        ROOM_X +
                        ROOM_WIDTH / 2;

                playerY =
                        ROOM_Y +
                        WALL +
                        80;

                setEnemyPosition();

                repaint();

                return;
            }
        }

        // =================================================
        // NORMAL MOVEMENT
        // =================================================

        playerX =
                Math.max(
                        leftLimit,
                        Math.min(
                                rightLimit,
                                newX
                        )
                );

        playerY =
                Math.max(
                        topLimit,
                        Math.min(
                                bottomLimit,
                                newY
                        )
                );

        repaint();
    }

    // =====================================================
    // CHANGE ROOM
    // =====================================================

    private void changeRoom(
            int room,
            boolean fromLeft) {

        currentRoom = room;

        if (fromLeft) {

            playerX =
                    ROOM_X +
                    WALL +
                    80;

        } else {

            playerX =
                    ROOM_X +
                    ROOM_WIDTH -
                    WALL -
                    80;
        }

        playerY =
                ROOM_Y +
                ROOM_HEIGHT / 2;

        setEnemyPosition();

        repaint();
    }

    // =====================================================
    // KEYBOARD
    // =====================================================

    @Override
    public void keyPressed(KeyEvent e) {

        switch (e.getKeyCode()) {

            case KeyEvent.VK_W:
            case KeyEvent.VK_UP:

                movePlayer(
                        0,
                        -PLAYER_SPEED
                );

                break;

            case KeyEvent.VK_S:
            case KeyEvent.VK_DOWN:

                movePlayer(
                        0,
                        PLAYER_SPEED
                );

                break;

            case KeyEvent.VK_A:
            case KeyEvent.VK_LEFT:

                movePlayer(
                        -PLAYER_SPEED,
                        0
                );

                break;

            case KeyEvent.VK_D:
            case KeyEvent.VK_RIGHT:

                movePlayer(
                        PLAYER_SPEED,
                        0
                );

                break;

            case KeyEvent.VK_E:

                collectNearbyTreasure();

                break;

            default:
                break;
        }
    }
    
    @Override
    public void keyReleased(KeyEvent e) {
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    // =====================================================
    // FLOOR
    // =====================================================

    private void drawFloor(
            Graphics2D g) {

        int x =
                ROOM_X + WALL;

        int y =
                ROOM_Y + WALL;

        int width =
                ROOM_WIDTH - WALL * 2;

        int height =
                ROOM_HEIGHT - WALL * 2;

        g.setColor(
                new Color(30, 32, 38)
        );

        g.fillRect(
                x,
                y,
                width,
                height
        );

        int blockWidth = 135;
        int blockHeight = 90;

        for (
                int row = y;
                row < y + height;
                row += blockHeight
        ) {

            for (
                    int col = x;
                    col < x + width;
                    col += blockWidth
            ) {

                int actualWidth =
                        Math.min(
                                blockWidth,
                                x + width - col
                        );

                int actualHeight =
                        Math.min(
                                blockHeight,
                                y + height - row
                        );

                drawStoneFloorBlock(
                        g,
                        col,
                        row,
                        actualWidth,
                        actualHeight
                );
            }
        }

        g.setColor(
                new Color(20, 22, 26)
        );

        for (int i = 0; i < 30; i++) {

            int xx =
                    x + 20 +
                    (i * 97) %
                    Math.max(
                            1,
                            width - 40
                    );

            int yy =
                    y + 20 +
                    (i * 53) %
                    Math.max(
                            1,
                            height - 40
                    );

            g.drawLine(
                    xx,
                    yy,
                    xx + 12,
                    yy + 6
            );

            g.drawLine(
                    xx + 12,
                    yy + 6,
                    xx + 8,
                    yy + 18
            );
        }

        g.setColor(
                new Color(52, 54, 59)
        );

        for (int i = 0; i < 20; i++) {

            int xx =
                    x + 15 +
                    (i * 137) %
                    Math.max(
                            1,
                            width - 30
                    );

            int yy =
                    y + 15 +
                    (i * 71) %
                    Math.max(
                            1,
                            height - 30
                    );

            g.drawLine(
                    xx,
                    yy,
                    xx + 20,
                    yy
            );
        }
    }

    // =====================================================
    // FLOOR STONE
    // =====================================================

    private void drawStoneFloorBlock(
            Graphics2D g,
            int x,
            int y,
            int w,
            int h) {

        if (w <= 5 || h <= 5) {
            return;
        }

        g.setColor(
                new Color(37, 39, 44)
        );

        g.fillRoundRect(
                x + 2,
                y + 2,
                w - 4,
                h - 4,
                10,
                10
        );

        g.setColor(
                new Color(49, 51, 56)
        );

        g.drawRoundRect(
                x + 3,
                y + 3,
                w - 7,
                h - 7,
                10,
                10
        );

        g.setColor(
                new Color(25, 27, 31)
        );

        if (w > 70) {

            g.drawLine(
                    x + 25,
                    y + 15,
                    x + Math.min(
                            65,
                            w - 10
                    ),
                    y + 15
            );
        }

        if (w > 100 && h > 55) {

            g.drawLine(
                    x + 75,
                    y + 35,
                    x + 90,
                    y + 48
            );
        }
    }

    // =====================================================
    // WALLS
    // =====================================================

    private void drawTopWall(
            Graphics2D g) {

        drawWallBlocks(
                g,
                ROOM_X,
                ROOM_Y,
                ROOM_WIDTH,
                WALL,
                false
        );
    }

    private void drawBottomWall(
            Graphics2D g) {

        drawWallBlocks(
                g,
                ROOM_X,
                ROOM_Y +
                ROOM_HEIGHT -
                WALL,
                ROOM_WIDTH,
                WALL,
                false
        );
    }

    private void drawLeftWall(
            Graphics2D g) {

        drawWallBlocks(
                g,
                ROOM_X,
                ROOM_Y + WALL,
                WALL,
                ROOM_HEIGHT -
                WALL * 2,
                true
        );
    }

    private void drawRightWall(
            Graphics2D g) {

        drawWallBlocks(
                g,
                ROOM_X +
                ROOM_WIDTH -
                WALL,
                ROOM_Y + WALL,
                WALL,
                ROOM_HEIGHT -
                WALL * 2,
                true
        );
    }

    // =====================================================
    // WALL BLOCKS
    // =====================================================

    private void drawWallBlocks(
            Graphics2D g,
            int x,
            int y,
            int w,
            int h,
            boolean vertical) {

        g.setColor(
                new Color(63, 66, 71)
        );

        g.fillRect(
                x,
                y,
                w,
                h
        );

        if (!vertical) {

            int blockWidth = 58;

            for (
                    int bx = x;
                    bx < x + w;
                    bx += blockWidth
            ) {

                int actualWidth =
                        Math.min(
                                blockWidth,
                                x + w - bx
                        );

                g.setColor(
                        new Color(75, 78, 83)
                );

                g.fillRoundRect(
                        bx + 2,
                        y + 2,
                        actualWidth - 4,
                        h - 4,
                        7,
                        7
                );

                g.setColor(
                        new Color(42, 44, 48)
                );

                g.drawRoundRect(
                        bx + 2,
                        y + 2,
                        actualWidth - 4,
                        h - 5,
                        7,
                        7
                );

                g.setColor(
                        new Color(91, 94, 99)
                );

                g.drawLine(
                        bx + 6,
                        y + 5,
                        bx + actualWidth - 8,
                        y + 5
                );
            }

        } else {

            int blockHeight = 45;

            for (
                    int by = y;
                    by < y + h;
                    by += blockHeight
            ) {

                int actualHeight =
                        Math.min(
                                blockHeight,
                                y + h - by
                        );

                g.setColor(
                        new Color(72, 75, 80)
                );

                g.fillRoundRect(
                        x + 2,
                        by + 2,
                        w - 4,
                        actualHeight - 4,
                        7,
                        7
                );

                g.setColor(
                        new Color(40, 42, 46)
                );

                g.drawRoundRect(
                        x + 2,
                        by + 2,
                        w - 4,
                        actualHeight - 5,
                        7,
                        7
                );

                g.setColor(
                        new Color(91, 94, 99)
                );

                g.drawLine(
                        x + 5,
                        by + 5,
                        x + 5,
                        by + actualHeight - 8
                );
            }
        }
    }

    // =====================================================
    // COBWEB
    // =====================================================

    private void drawCobweb(
            Graphics2D g,
            int x,
            int y,
            boolean bottom) {

        g.setColor(
                new Color(115, 120, 125)
        );

        int direction =
                bottom ? -1 : 1;

        for (int i = 0; i < 7; i++) {

            g.drawLine(
                    x,
                    y,
                    x + 75 - i * 8,
                    y + direction *
                            (65 - i * 4)
            );
        }

        for (int i = 1; i < 5; i++) {

            int yy =
                    y + direction *
                            (i * 14);

            g.drawArc(
                    x + i * 4,
                    Math.min(y, yy),
                    60 - i * 8,
                    Math.abs(yy - y) + 15,
                    bottom ? 180 : 0,
                    90
            );
        }
    }

    // =====================================================
    // VINES
    // =====================================================

    private void drawVines(
            Graphics2D g,
            int x,
            int y) {

        g.setColor(
                new Color(43, 73, 31)
        );

        for (int i = 0; i < 5; i++) {

            Path2D vine =
                    new Path2D.Double();

            vine.moveTo(
                    x + i * 8,
                    y
            );

            vine.curveTo(
                    x - 10 + i * 8,
                    y + 20,
                    x + 20 + i * 8,
                    y + 35,
                    x + 5 + i * 8,
                    y + 65
            );

            g.draw(vine);
        }

        g.setColor(
                new Color(63, 105, 38)
        );

        g.fillOval(
                x - 12,
                y + 25,
                16,
                7
        );

        g.fillOval(
                x + 25,
                y + 40,
                17,
                7
        );

        g.fillOval(
                x + 5,
                y + 55,
                15,
                7
        );
    }

    // =====================================================
    // SIDE VINES
    // =====================================================

    private void drawSideVines(
            Graphics2D g,
            int x,
            int y) {

        g.setColor(
                new Color(50, 88, 35)
        );

        for (int i = 0; i < 4; i++) {

            g.drawLine(
                    x,
                    y + i * 15,
                    x - 18,
                    y + 35 + i * 15
            );
        }

        g.fillOval(
                x - 20,
                y + 25,
                15,
                8
        );

        g.fillOval(
                x - 25,
                y + 65,
                15,
                8
        );
    }

    // =====================================================
    // SKULL
    // =====================================================

    private void drawSkull(
            Graphics2D g,
            int x,
            int y) {

        g.setColor(
                new Color(100, 101, 96)
        );

        g.fillOval(
                x - 15,
                y - 14,
                30,
                28
        );

        g.fillRect(
                x - 10,
                y + 8,
                20,
                10
        );

        g.setColor(
                new Color(25, 25, 25)
        );

        g.fillOval(
                x - 9,
                y - 5,
                7,
                8
        );

        g.fillOval(
                x + 2,
                y - 5,
                7,
                8
        );

        g.fillPolygon(
                new int[]{
                        x - 3,
                        x + 3,
                        x
                },
                new int[]{
                        y + 3,
                        y + 3,
                        y + 9
                },
                3
        );

        g.setColor(
                new Color(220, 220, 200)
        );

        for (
                int i = -6;
                i <= 5;
                i += 4
        ) {

            g.fillRect(
                    x + i,
                    y + 11,
                    3,
                    5
            );
        }
    }

    // =====================================================
    // ROCK
    // =====================================================

    private void drawRock(
            Graphics2D g,
            int x,
            int y) {

        g.setColor(
                new Color(63, 65, 69)
        );

        g.fillOval(
                x,
                y,
                22,
                16
        );

        g.setColor(
                new Color(90, 92, 95)
        );

        g.drawLine(
                x + 5,
                y + 4,
                x + 12,
                y + 2
        );

        g.setColor(
                new Color(35, 37, 40)
        );

        g.drawOval(
                x,
                y,
                22,
                16
        );
    }

    // =====================================================
    // PLAYER
    // =====================================================

    private void drawPlayer(
            Graphics2D g,
            int x,
            int y) {

        // Shadow

        g.setColor(
                new Color(12, 13, 15)
        );

        g.fillOval(
                x - 15,
                y + 25,
                30,
                7
        );

        // Hair

        g.setColor(
                new Color(67, 34, 20)
        );

        g.fillOval(
                x - 11,
                y - 27,
                22,
                19
        );

        // Hair spikes

        g.fillPolygon(
                new int[]{
                        x - 11,
                        x - 15,
                        x - 8,
                        x - 12,
                        x - 4,
                        x - 5,
                        x + 2,
                        x + 8,
                        x + 6,
                        x + 13,
                        x + 11,
                        x + 3
                },
                new int[]{
                        y - 19,
                        y - 27,
                        y - 24,
                        y - 15,
                        y - 21,
                        y - 10,
                        y - 22,
                        y - 15,
                        y - 9,
                        y - 19,
                        y - 26,
                        y - 25
                },
                12
        );

        // Face

        g.setColor(
                new Color(245, 166, 105)
        );

        g.fillRoundRect(
                x - 9,
                y - 18,
                18,
                19,
                6,
                6
        );

        // Ears

        g.fillOval(
                x - 11,
                y - 13,
                5,
                8
        );

        g.fillOval(
                x + 6,
                y - 13,
                5,
                8
        );

        // Eyes

        g.setColor(Color.BLACK);

        g.fillRect(
                x - 6,
                y - 11,
                3,
                3
        );

        g.fillRect(
                x + 3,
                y - 11,
                3,
                3
        );

        // Neck

        g.setColor(
                new Color(225, 140, 85)
        );

        g.fillRect(
                x - 4,
                y,
                8,
                6
        );

        // Scarf

        g.setColor(
                new Color(24, 48, 75)
        );

        g.fillRoundRect(
                x - 13,
                y + 2,
                26,
                11,
                5,
                5
        );

        // Body

        g.setColor(
                new Color(30, 42, 57)
        );

        g.fillRoundRect(
                x - 12,
                y + 10,
                24,
                24,
                5,
                5
        );

        // Center

        g.setColor(
                new Color(20, 30, 42)
        );

        g.fillRect(
                x - 2,
                y + 12,
                4,
                20
        );

        // Belt

        g.setColor(
                new Color(91, 55, 30)
        );

        g.fillRect(
                x - 13,
                y + 27,
                26,
                4
        );

        // Buckle

        g.setColor(
                new Color(210, 145, 70)
        );

        g.fillRect(
                x - 3,
                y + 26,
                6,
                6
        );

        // Left arm

        g.setColor(
                new Color(31, 43, 56)
        );

        g.fillRoundRect(
                x - 18,
                y + 12,
                8,
                19,
                4,
                4
        );

        // Left hand

        g.setColor(
                new Color(224, 139, 82)
        );

        g.fillRoundRect(
                x - 18,
                y + 27,
                8,
                8,
                3,
                3
        );

        // Right arm

        g.setColor(
                new Color(31, 43, 56)
        );

        g.fillRoundRect(
                x + 10,
                y + 12,
                8,
                19,
                4,
                4
        );

        // Right hand

        g.setColor(
                new Color(224, 139, 82)
        );

        g.fillRoundRect(
                x + 10,
                y + 27,
                8,
                8,
                3,
                3
        );

        // Legs

        g.setColor(
                new Color(25, 29, 35)
        );

        g.fillRoundRect(
                x - 9,
                y + 31,
                8,
                18,
                3,
                3
        );

        g.fillRoundRect(
                x + 1,
                y + 31,
                8,
                18,
                3,
                3
        );

        // Boots

        g.setColor(
                new Color(92, 54, 30)
        );

        g.fillRoundRect(
                x - 12,
                y + 46,
                11,
                7,
                3,
                3
        );

        g.fillRoundRect(
                x + 1,
                y + 46,
                11,
                7,
                3,
                3
        );
    }

    // =====================================================
    // ENEMY
    // =====================================================

    private void drawEnemy(
            Graphics2D g,
            int x,
            int y) {

        // Shadow

        g.setColor(
                new Color(10, 10, 10)
        );

        g.fillOval(
                x - 18,
                y + 25,
                36,
                8
        );

        // Body

        g.setColor(
                new Color(95, 30, 100)
        );

        g.fillOval(
                x - 15,
                y - 15,
                30,
                45
        );

        // Head

        g.setColor(
                new Color(130, 45, 130)
        );

        g.fillOval(
                x - 18,
                y - 30,
                36,
                30
        );

        // Eyes

        g.setColor(
                new Color(255, 70, 70)
        );

        g.fillOval(
                x - 10,
                y - 20,
                7,
                7
        );

        g.fillOval(
                x + 3,
                y - 20,
                7,
                7
        );

        // Teeth

        g.setColor(Color.WHITE);

        g.fillRect(
                x - 7,
                y - 4,
                4,
                7
        );

        g.fillRect(
                x + 3,
                y - 4,
                4,
                7
        );

        // Arms

        g.setColor(
                new Color(80, 25, 90)
        );

        g.fillRoundRect(
                x - 25,
                y - 5,
                10,
                25,
                5,
                5
        );

        g.fillRoundRect(
                x + 15,
                y - 5,
                10,
                25,
                5,
                5
        );
    }

    // Simple built-in map manager so GamePanel can compile as a standalone class.
    private static class MapManager {
        private boolean mapVisible = false;

        boolean isMapVisible() {
            return mapVisible;
        }

        void drawMap(Graphics2D g, int currentRoom) {
            int x = 170;
            int y = 155;
            int w = 530;
            int h = 360;

            g.setColor(new Color(12, 12, 16, 235));
            g.fillRoundRect(x, y, w, h, 24, 24);
            g.setColor(new Color(190, 190, 190));
            g.setStroke(new BasicStroke(3));
            g.drawRoundRect(x, y, w, h, 24, 24);

            int[][] rooms = {
                {380, 210}, {380, 350}, {220, 350}, {540, 350},
                {380, 490}, {220, 210}, {540, 210}, {380, 70}
            };
            for (int i = 0; i < rooms.length; i++) {
                int rx = rooms[i][0];
                int ry = rooms[i][1];
                g.setColor(i + 1 == currentRoom ? Color.WHITE : new Color(75, 78, 83));
                g.fillRoundRect(rx - 28, ry - 20, 56, 40, 10, 10);
                g.setColor(Color.BLACK);
                g.drawString(String.valueOf(i + 1), rx - 4, ry + 6);
            }

            g.setColor(new Color(140, 140, 140));
            g.setStroke(new BasicStroke(2));
            g.drawLine(380, 230, 380, 330);
            g.drawLine(248, 350, 352, 350);
            g.drawLine(408, 350, 512, 350);
            g.drawLine(380, 370, 380, 470);
            g.drawLine(248, 210, 352, 210);
            g.drawLine(408, 210, 512, 210);
            g.drawLine(380, 90, 380, 190);
        }
    }
private void drawEnemy(Graphics2D g) {

    // Room 1 = starting room, no enemy
    if (currentRoom == 1) {
        return;
    }

    // Rooms without enemies
    if (currentRoom == 4 ||
        currentRoom == 6 ||
        currentRoom == 8) {
        return;
    }

    int x = enemyX;
    int y = enemyY;

    // Enemy body
    g.setColor(new Color(120, 40, 150));

    g.fillOval(
            x - 18,
            y - 18,
            36,
            36
    );

    // Eyes
    g.setColor(Color.RED);

    g.fillOval(
            x - 10,
            y - 7,
            7,
            7
    );

    g.fillOval(
            x + 3,
            y - 7,
            7,
            7
    );

    // Enemy symbol
    g.setColor(Color.WHITE);

    g.setFont(
            new Font(
                    "Segoe UI Emoji",
                    Font.BOLD,
                    20
            )
    );

    g.drawString(
            "👾",
            x - 11,
            y - 25
    );

    // Enemy label
    g.setFont(
            new Font(
                    "Arial",
                    Font.BOLD,
                    12
            )
    );

    g.drawString(
            "ENEMY",
            x - 22,
            y + 38
    );
}
}