package metroidmaze;

import javax.swing.*;
import java.awt.*;

public class MiniMapPanel extends JPanel {

    private int currentRoom = 1;

    public MiniMapPanel() {

        // Keep the right-side panel size
        setPreferredSize(new Dimension(240, 300));
        setBackground(Color.BLACK);
    }

    public void setCurrentRoom(int room) {

        if (room >= 1 && room <= 8) {
            currentRoom = room;
            repaint();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        // =====================================================
        // MINI MAP POSITION
        // =====================================================

        int roomW = 52;
        int roomH = 27;
        int gap = 18;

        int centerX = 120;

        // MOVED MAP TO TOP
        int centerY = 75;

        // =====================================================
        // ROOM POSITIONS
        // =====================================================

        Rectangle r1 = new Rectangle(
                centerX - roomW / 2,
                centerY,
                roomW,
                roomH
        );

        Rectangle r2 = new Rectangle(
                centerX - roomW / 2,
                centerY - roomH - gap,
                roomW,
                roomH
        );

        Rectangle r3 = new Rectangle(
                centerX + roomW / 2 + gap,
                centerY,
                roomW,
                roomH
        );

        Rectangle r4 = new Rectangle(
                centerX - roomW / 2 - gap - roomW,
                centerY,
                roomW,
                roomH
        );

        Rectangle r6 = new Rectangle(
                centerX - roomW / 2,
                centerY + roomH + gap,
                roomW,
                roomH
        );

        Rectangle r5 = new Rectangle(
                centerX + roomW / 2 + gap,
                centerY + roomH + gap,
                roomW,
                roomH
        );

        Rectangle r7 = new Rectangle(
                centerX - roomW / 2,
                centerY + 2 * (roomH + gap),
                roomW,
                roomH
        );

        Rectangle r8 = new Rectangle(
                centerX - roomW / 2,
                centerY + 3 * (roomH + gap),
                roomW,
                roomH
        );

        // =====================================================
        // MAP BOX
        // =====================================================

        g2.setColor(new Color(18, 20, 24));

        g2.fillRoundRect(
                8,
                20,
                224,
                245,
                12,
                12
        );

        g2.setColor(new Color(85, 88, 95));

        g2.drawRoundRect(
                8,
                20,
                224,
                245,
                12,
                12
        );

        // =====================================================
        // MAP TITLE
        // =====================================================

        g2.setColor(Color.WHITE);

        g2.setFont(
                new Font(
                        "Monospaced",
                        Font.BOLD,
                        15
                )
        );

        g2.drawString(
                "MAP",
                101,
                43
        );

        // =====================================================
        // CONNECTIONS
        // =====================================================

        g2.setColor(
                new Color(
                        120,
                        120,
                        125
                )
        );

        g2.setStroke(
                new BasicStroke(2)
        );

        connectVertical(
                g2,
                r1,
                r2
        );

        connectHorizontal(
                g2,
                r1,
                r3
        );

        connectHorizontal(
                g2,
                r4,
                r1
        );

        connectVertical(
                g2,
                r1,
                r6
        );

        connectHorizontal(
                g2,
                r6,
                r5
        );

        connectVertical(
                g2,
                r6,
                r7
        );

        connectVertical(
                g2,
                r7,
                r8
        );

        // =====================================================
        // DRAW ALL 8 ROOMS
        // =====================================================

        drawRoom(
                g2,
                r1,
                1
        );

        drawRoom(
                g2,
                r2,
                2
        );

        drawRoom(
                g2,
                r3,
                3
        );

        drawRoom(
                g2,
                r4,
                4
        );

        drawRoom(
                g2,
                r5,
                5
        );

        drawRoom(
                g2,
                r6,
                6
        );

        drawRoom(
                g2,
                r7,
                7
        );

        drawRoom(
                g2,
                r8,
                8
        );

        g2.dispose();
    }

    // =========================================================
    // DRAW ROOM
    // =========================================================

    private void drawRoom(
            Graphics2D g,
            Rectangle r,
            int number
    ) {

        // Current room = GREEN
        if (number == currentRoom) {

            g.setColor(
                    new Color(
                            100,
                            220,
                            120
                    )
            );

        } else {

            g.setColor(
                    new Color(
                            55,
                            58,
                            64
                    )
            );
        }

        g.fillRoundRect(
                r.x,
                r.y,
                r.width,
                r.height,
                6,
                6
        );

        // Room border
        g.setColor(
                new Color(
                        170,
                        170,
                        175
                )
        );

        g.setStroke(
                new BasicStroke(1)
        );

        g.drawRoundRect(
                r.x,
                r.y,
                r.width,
                r.height,
                6,
                6
        );

        // Room number
        String text = "" + number;

        g.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        10
                )
        );

        FontMetrics fm =
                g.getFontMetrics();

        int tx =
                r.x +
                (r.width -
                fm.stringWidth(text)) / 2;

        int ty =
                r.y +
                (r.height +
                fm.getAscent()) / 2 -
                2;

        g.setColor(Color.WHITE);

        g.drawString(
                text,
                tx,
                ty
        );
    }

    // =========================================================
    // VERTICAL CONNECTION
    // =========================================================

    private void connectVertical(
            Graphics2D g,
            Rectangle a,
            Rectangle b
    ) {

        int x =
                a.x +
                a.width / 2;

        int y1 =
                Math.min(
                        a.y,
                        b.y + b.height
                );

        int y2 =
                Math.max(
                        a.y + a.height,
                        b.y
                );

        g.drawLine(
                x,
                y1,
                x,
                y2
        );
    }

    // =========================================================
    // HORIZONTAL CONNECTION
    // =========================================================

    private void connectHorizontal(
            Graphics2D g,
            Rectangle a,
            Rectangle b
    ) {

        int y =
                a.y +
                a.height / 2;

        int x1 =
                Math.min(
                        a.x,
                        b.x + b.width
                );

        int x2 =
                Math.max(
                        a.x + a.width,
                        b.x
                );

        g.drawLine(
                x1,
                y,
                x2,
                y
        );
    }
}