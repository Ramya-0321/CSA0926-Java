package metroidmaze;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MapOverlay extends JPanel {

    private boolean mapVisible = false;

    private int currentRoom = 1;

    // Close button
    private final int CLOSE_SIZE = 18;

    public MapOverlay() {

        setOpaque(false);
        setFocusable(true);

        setupKeys();

        // Mouse click for CLOSE button
        addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                if (mapVisible && isInsideCloseButton(
                        e.getX(),
                        e.getY())) {

                    closeMap();
                }
            }
        });
    }

    // =====================================================
    // KEYBOARD
    // =====================================================

    private void setupKeys() {

        InputMap inputMap =
                getInputMap(
                        JComponent.WHEN_IN_FOCUSED_WINDOW
                );

        ActionMap actionMap =
                getActionMap();

        // ENTER = OPEN MAP
        inputMap.put(
                KeyStroke.getKeyStroke(
                        KeyEvent.VK_ENTER,
                        0
                ),
                "openMap"
        );

        actionMap.put(
                "openMap",
                new AbstractAction() {

                    @Override
                    public void actionPerformed(
                            ActionEvent e) {

                        if (!mapVisible) {

                            mapVisible = true;

                            requestFocusInWindow();

                            repaint();
                        }
                    }
                }
        );

        // ESC = CLOSE MAP
        inputMap.put(
                KeyStroke.getKeyStroke(
                        KeyEvent.VK_ESCAPE,
                        0
                ),
                "closeMap"
        );

        actionMap.put(
                "closeMap",
                new AbstractAction() {

                    @Override
                    public void actionPerformed(
                            ActionEvent e) {

                        if (mapVisible) {

                            closeMap();
                        }
                    }
                }
        );
    }

    // =====================================================
    // OPEN MAP
    // =====================================================

    public void openMap() {

        mapVisible = true;

        requestFocusInWindow();

        repaint();
    }

    // =====================================================
    // CLOSE MAP
    // =====================================================

    public void closeMap() {

        mapVisible = false;

        repaint();

        SwingUtilities.invokeLater(
                () -> requestFocusInWindow()
        );
    }

    // =====================================================
    // CURRENT ROOM
    // =====================================================

    public void setCurrentRoom(int room) {

        if (room >= 1 && room <= 8) {

            currentRoom = room;

            repaint();
        }
    }

    // =====================================================
    // MAP STATUS
    // =====================================================

    public boolean isMapVisible() {

        return mapVisible;
    }

    // =====================================================
    // PAINT
    // =====================================================

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        if (!mapVisible) {

            return;
        }

        Graphics2D g2 =
                (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        // =================================================
        // DARK BACKGROUND
        // =================================================

        g2.setColor(
                new Color(0, 0, 0, 210)
        );

        g2.fillRect(
                0,
                0,
                getWidth(),
                getHeight()
        );

        // =================================================
        // MAP BOX
        // =================================================

        int mapWidth = 130;
        int mapHeight = 400;

        int mapX =
                (getWidth() - mapWidth) / 2;

        int mapY =
                (getHeight() - mapHeight) / 2;

        g2.setColor(
                new Color(25, 27, 32)
        );

        g2.fillRoundRect(
                mapX,
                mapY,
                mapWidth,
                mapHeight,
                20,
                20
        );

        g2.setColor(
                new Color(130, 135, 140)
        );

        g2.setStroke(
                new BasicStroke(4)
        );

        g2.drawRoundRect(
                mapX,
                mapY,
                mapWidth,
                mapHeight,
                20,
                20
        );

        // =================================================
        // TITLE
        // =================================================

        g2.setColor(Color.WHITE);

        g2.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        g2.drawString(
                "MAP",
                mapX + 10,
                mapY + 23
        );

        // =================================================
        // CLOSE BUTTON
        // =================================================

        int closeX =
                mapX + mapWidth - CLOSE_SIZE - 10;

        int closeY =
                mapY + 10;

        g2.setColor(
                new Color(150, 45, 45)
        );

        g2.fillRoundRect(
                closeX,
                closeY,
                CLOSE_SIZE,
                CLOSE_SIZE,
                8,
                8
        );

        g2.setColor(Color.WHITE);

        g2.setStroke(
                new BasicStroke(2)
        );

        g2.drawLine(
                closeX + 5,
                closeY + 5,
                closeX + 13,
                closeY + 13
        );

        g2.drawLine(
                closeX + 13,
                closeY + 5,
                closeX + 5,
                closeY + 13
        );

        // =================================================
        // DRAW MAP
        // =================================================

        drawMap(
                g2,
                mapX,
                mapY
        );

        // =================================================
        // INSTRUCTION
        // =================================================

        g2.setColor(
                new Color(190, 190, 190)
        );

        g2.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        7
                )
        );

        g2.drawString(
                "ESC / X to close",
                mapX + 10,
                mapY + mapHeight - 8
        );

        g2.dispose();
    }

    // =====================================================
    // DRAW 8 ROOM MAP
    // =====================================================

    private void drawMap(
            Graphics2D g,
            int mapX,
            int mapY) {

        int roomW = 35;
        int roomH = 25;

        int centerX =
                mapX + 47;

        int centerY =
                mapY + 105;

        // ================================================
        // ROOM POSITIONS
        // ================================================

        Rectangle room1 =
                new Rectangle(
                        centerX,
                        centerY,
                        roomW,
                        roomH
                );

        Rectangle room2 =
                new Rectangle(
                        centerX,
                        centerY - 50,
                        roomW,
                        roomH
                );

        Rectangle room3 =
                new Rectangle(
                        centerX + 40,
                        centerY,
                        roomW,
                        roomH
                );

        Rectangle room4 =
                new Rectangle(
                        centerX - 40,
                        centerY,
                        roomW,
                        roomH
                );

        Rectangle room5 =
                new Rectangle(
                        centerX + 40,
                        centerY + 50,
                        roomW,
                        roomH
                );

        Rectangle room6 =
                new Rectangle(
                        centerX,
                        centerY + 50,
                        roomW,
                        roomH
                );

        Rectangle room7 =
                new Rectangle(
                        centerX,
                        centerY + 100,
                        roomW,
                        roomH
                );

        Rectangle room8 =
                new Rectangle(
                        centerX,
                        centerY + 150,
                        roomW,
                        roomH
                );

        // ================================================
        // CONNECTION LINES
        // ================================================

        g.setColor(
                new Color(130, 130, 130)
        );

        g.setStroke(
                new BasicStroke(2)
        );

        // Room 1 ↔ Room 2
        drawConnection(
                g,
                room1,
                room2,
                "VERTICAL"
        );

        // Room 1 ↔ Room 3
        drawConnection(
                g,
                room1,
                room3,
                "HORIZONTAL"
        );

        // Room 1 ↔ Room 4
        drawConnection(
                g,
                room1,
                room4,
                "HORIZONTAL"
        );

        // Room 1 ↔ Room 6
        drawConnection(
                g,
                room1,
                room6,
                "VERTICAL"
        );

        // Room 6 ↔ Room 5
        drawConnection(
                g,
                room6,
                room5,
                "HORIZONTAL"
        );

        // Room 6 ↔ Room 7
        drawConnection(
                g,
                room6,
                room7,
                "VERTICAL"
        );

        // Room 7 ↔ Room 8
        drawConnection(
                g,
                room7,
                room8,
                "VERTICAL"
        );

        // ================================================
        // ROOMS
        // ================================================

        drawRoomBox(g, room1, 1);
        drawRoomBox(g, room2, 2);
        drawRoomBox(g, room3, 3);
        drawRoomBox(g, room4, 4);
        drawRoomBox(g, room5, 5);
        drawRoomBox(g, room6, 6);
        drawRoomBox(g, room7, 7);
        drawRoomBox(g, room8, 8);
    }

    // =====================================================
    // ROOM BOX
    // =====================================================

    private void drawRoomBox(
            Graphics2D g,
            Rectangle room,
            int roomNumber) {

        // Current room = LIGHT GREEN
        if (roomNumber == currentRoom) {

            g.setColor(
                    new Color(100, 220, 120)
            );

        } else {

            g.setColor(
                    new Color(50, 53, 60)
            );
        }

        g.fillRoundRect(
                room.x,
                room.y,
                room.width,
                room.height,
                5,
                5
        );

        g.setColor(
                new Color(180, 180, 180)
        );

        g.setStroke(
                new BasicStroke(1)
        );

        g.drawRoundRect(
                room.x,
                room.y,
                room.width,
                room.height,
                5,
                5
        );

        // Room number
        g.setColor(Color.WHITE);

        g.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        6
                )
        );

        String text =
                "ROOM " + roomNumber;

        FontMetrics fm =
                g.getFontMetrics();

        int textX =
                room.x +
                (room.width - fm.stringWidth(text)) / 2;

        int textY =
                room.y +
                (room.height + fm.getAscent()) / 2 - 5;

        g.drawString(
                text,
                textX,
                textY
        );
    }

    // =====================================================
    // CONNECTION
    // =====================================================

    private void drawConnection(
            Graphics2D g,
            Rectangle a,
            Rectangle b,
            String direction) {

        if (direction.equals("VERTICAL")) {

            int x =
                    a.x + a.width / 2;

            int y1 =
                    Math.min(
                            a.y + a.height,
                            b.y + b.height
                    );

            int y2 =
                    Math.max(
                            a.y,
                            b.y
                    );

            g.drawLine(
                    x,
                    Math.min(a.y, b.y) +
                            (Math.abs(a.y - b.y) > 70
                                    ? roomHalf(a, b)
                                    : 0),
                    x,
                    Math.max(a.y, b.y)
            );

        } else {

            int y =
                    a.y + a.height / 2;

            g.drawLine(
                    Math.min(a.x, b.x),
                    y,
                    Math.max(
                            a.x + a.width,
                            b.x + b.width
                    ),
                    y
            );
        }
    }

    private int roomHalf(
            Rectangle a,
            Rectangle b) {

        return Math.min(
                a.height,
                b.height
        ) / 2;
    }

    // =====================================================
    // CLOSE BUTTON CHECK
    // =====================================================

    private boolean isInsideCloseButton(
            int mouseX,
            int mouseY) {

        int mapWidth = 130;
        int mapHeight = 400;

        int mapX =
                (getWidth() - mapWidth) / 2;

        int mapY =
                (getHeight() - mapHeight) / 2;

        int closeX =
                mapX + mapWidth - CLOSE_SIZE - 10;

        int closeY =
                mapY + 10;

        Rectangle closeButton =
                new Rectangle(
                        closeX,
                        closeY,
                        CLOSE_SIZE,
                        CLOSE_SIZE
                );

        return closeButton.contains(
                mouseX,
                mouseY
        );
    }
}
