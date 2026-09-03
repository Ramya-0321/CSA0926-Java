package metroidmaze;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;

public class MapManager {

    private boolean mapVisible = false;

    // Small MAP button position
    private final int mapButtonX = 850;
    private final int mapButtonY = 90;
    private final int mapButtonWidth = 90;
    private final int mapButtonHeight = 40;

    // Full map position
    private final int mapX = 170;
    private final int mapY = 100;
    private final int mapWidth = 650;
    private final int mapHeight = 500;

    public boolean isMapVisible() {
        return mapVisible;
    }

    public void openMap() {
        mapVisible = true;
    }

    public void closeMap() {
        mapVisible = false;
    }

    public boolean isPlayerNearMapButton(
            int playerX,
            int playerY,
            int playerWidth,
            int playerHeight) {

        Rectangle player =
                new Rectangle(
                        playerX - playerWidth / 2,
                        playerY - playerHeight / 2,
                        playerWidth,
                        playerHeight
                );

        Rectangle mapButton =
                new Rectangle(
                        mapButtonX,
                        mapButtonY,
                        mapButtonWidth,
                        mapButtonHeight
                );

        return player.intersects(mapButton);
    }

    // =====================================================
    // MAP KEY BINDINGS
    // =====================================================

    public void setupMapKeyBindings(
            JComponent component,
            Runnable openAction,
            Runnable closeAction,
            java.util.function.BooleanSupplier nearMapButton) {

        InputMap inputMap =
                component.getInputMap(
                        JComponent.WHEN_IN_FOCUSED_WINDOW
                );

        ActionMap actionMap =
                component.getActionMap();

        // ENTER
        inputMap.put(
                KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0),
                "mapEnter"
        );

        actionMap.put(
                "mapEnter",
                new AbstractAction() {

                    @Override
                    public void actionPerformed(
                            java.awt.event.ActionEvent e) {

                        if (mapVisible) {
                            return;
                        }

                        if (nearMapButton.getAsBoolean()) {

                            openMap();

                            if (openAction != null) {
                                openAction.run();
                            }
                        }
                    }
                }
        );

        // ESCAPE
        inputMap.put(
                KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0),
                "closeMap"
        );

        actionMap.put(
                "closeMap",
                new AbstractAction() {

                    @Override
                    public void actionPerformed(
                            java.awt.event.ActionEvent e) {

                        if (mapVisible) {

                            closeMap();

                            if (closeAction != null) {
                                closeAction.run();
                            }
                        }
                    }
                }
        );
    }

    // =====================================================
    // SMALL MAP BUTTON
    // =====================================================

    public void drawMapButton(Graphics2D g) {

        g.setColor(new Color(45, 48, 55));

        g.fillRoundRect(
                mapButtonX,
                mapButtonY,
                mapButtonWidth,
                mapButtonHeight,
                12,
                12
        );

        g.setColor(new Color(120, 125, 135));

        g.drawRoundRect(
                mapButtonX,
                mapButtonY,
                mapButtonWidth,
                mapButtonHeight,
                12,
                12
        );

        g.setColor(Color.WHITE);

        g.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        16
                )
        );

        g.drawString(
                "MAP",
                mapButtonX + 25,
                mapButtonY + 26
        );

        g.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        10
                )
        );

        g.drawString(
                "Press ENTER",
                mapButtonX + 8,
                mapButtonY + 55
        );
    }

    // =====================================================
    // FULL MAP
    // =====================================================

    public void drawMap(Graphics2D g, int currentRoom) {

        // Dark transparent background
        g.setColor(
                new Color(
                        0,
                        0,
                        0,
                        220
                )
        );

        g.fillRect(
                0,
                0,
                1100,
                700
        );

        // Map background
        g.setColor(
                new Color(
                        25,
                        27,
                        32
                )
        );

        g.fillRoundRect(
                mapX,
                mapY,
                mapWidth,
                mapHeight,
                20,
                20
        );

        // Map border
        g.setColor(
                new Color(
                        100,
                        105,
                        115
                )
        );

        g.setStroke(
                new BasicStroke(3)
        );

        g.drawRoundRect(
                mapX,
                mapY,
                mapWidth,
                mapHeight,
                20,
                20
        );

        // Title
        g.setColor(Color.WHITE);

        g.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        24
                )
        );

        g.drawString(
                "MAP",
                mapX + 25,
                mapY + 40
        );

        // Close button
        drawCloseButton(g);

        // Connections
        drawConnections(g);

        // Rooms
        drawRoom(g, 1, 400, 250, currentRoom);
        drawRoom(g, 2, 400, 150, currentRoom);
        drawRoom(g, 3, 550, 250, currentRoom);
        drawRoom(g, 4, 250, 250, currentRoom);
        drawRoom(g, 5, 550, 350, currentRoom);
        drawRoom(g, 6, 400, 350, currentRoom);
        drawRoom(g, 7, 400, 450, currentRoom);
        drawRoom(g, 8, 400, 550, currentRoom);
    }

    // =====================================================
    // CONNECTION LINES
    // =====================================================

    private void drawConnections(Graphics2D g) {

        g.setColor(
                new Color(
                        150,
                        150,
                        150
                )
        );

        g.setStroke(
                new BasicStroke(5)
        );

        // Room 1 - Room 2
        g.drawLine(
                430,
                220,
                430,
                190
        );

        // Room 1 - Room 3
        g.drawLine(
                475,
                270,
                525,
                270
        );

        // Room 1 - Room 4
        g.drawLine(
                385,
                270,
                335,
                270
        );

        // Room 1 - Room 6
        g.drawLine(
                430,
                300,
                430,
                330
        );

        // Room 5 - Room 6
        g.drawLine(
                475,
                370,
                525,
                370
        );

        // Room 6 - Room 7
        g.drawLine(
                430,
                400,
                430,
                430
        );

        // Room 7 - Room 8
        g.drawLine(
                430,
                500,
                430,
                530
        );
    }

    // =====================================================
    // ROOM BOX
    // =====================================================

    private void drawRoom(
            Graphics2D g,
            int roomNumber,
            int x,
            int y,
            int currentRoom) {

        int width = 80;
        int height = 50;

        if (roomNumber == currentRoom) {

            // Current room = light green
            g.setColor(
                    new Color(
                            120,
                            220,
                            130
                    )
            );

            g.fillRoundRect(
                    x - width / 2,
                    y - height / 2,
                    width,
                    height,
                    10,
                    10
            );

        } else {

            g.setColor(
                    new Color(
                            60,
                            63,
                            70
                    )
            );

            g.fillRoundRect(
                    x - width / 2,
                    y - height / 2,
                    width,
                    height,
                    10,
                    10
            );
        }

        g.setColor(
                new Color(
                        190,
                        195,
                        200
                )
        );

        g.drawRoundRect(
                x - width / 2,
                y - height / 2,
                width,
                height,
                10,
                10
        );

        // Room number only
        g.setColor(Color.WHITE);

        g.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        18
                )
        );

        String text = "ROOM " + roomNumber;

        int textWidth =
                g.getFontMetrics().stringWidth(text);

        g.drawString(
                text,
                x - textWidth / 2,
                y + 6
        );
    }

    // =====================================================
    // CLOSE BUTTON
    // =====================================================

    private void drawCloseButton(Graphics2D g) {

        int closeX =
                mapX + mapWidth - 45;

        int closeY =
                mapY + 15;

        g.setColor(
                new Color(
                        120,
                        45,
                        45
                )
        );

        g.fillRoundRect(
                closeX,
                closeY,
                30,
                30,
                8,
                8
        );

        g.setColor(Color.WHITE);

        g.setStroke(
                new BasicStroke(3)
        );

        g.drawLine(
                closeX + 8,
                closeY + 8,
                closeX + 22,
                closeY + 22
        );

        g.drawLine(
                closeX + 22,
                closeY + 8,
                closeX + 8,
                closeY + 22
        );
    }
}
