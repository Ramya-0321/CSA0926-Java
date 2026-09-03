package metroidmaze;

import javax.swing.*;
import java.awt.*;

public class TreasureStatusPanel extends JPanel {

    private int keys = 0;
    private int blue = 0;
    private int green = 0;
    private int red = 0;
    private int purple = 0;
    private int coins = 0;
    private int fire = 0;
    private int boxes = 0;
    private int finalTreasure = 0;

    public TreasureStatusPanel() {

        setPreferredSize(
                new Dimension(280, 300)
        );

        setBackground(Color.BLACK);
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 =
                (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_TEXT_ANTIALIASING,
                RenderingHints.VALUE_TEXT_ANTIALIAS_ON
        );

        int x = 100;
        int y = 20;
        int gap = 30;

        drawTreasureWithCount(
                g2, "🗝️", keys, x, y
        );

        drawTreasureWithCount(
                g2, "💎", blue, x, y + gap
        );

        drawTreasureWithCount(
                g2, "💎", green, x, y + gap * 2
        );

        drawTreasureWithCount(
                g2, "💎", red, x, y + gap * 3
        );

        drawTreasureWithCount(
                g2, "💎", purple, x, y + gap * 4
        );

        drawTreasureWithCount(
                g2, "🪙", coins, x, y + gap * 5
        );

        drawTreasureWithCount(
                g2, "🔥", fire, x, y + gap * 6
        );

        drawTreasureWithCount(
                g2, "📦", boxes, x, y + gap * 7
        );

        drawTreasureWithCount(
                g2, "👑", finalTreasure, x, y + gap * 8
        );

        g2.dispose();
    }

    // =====================================================
    // SAME SYMBOL RENDERING AS GAMEPANEL
    // =====================================================

    private void drawTreasureSymbol(
            Graphics2D g,
            String symbol,
            int x,
            int y
    ) {

        Font oldFont = g.getFont();

        g.setFont(
                new Font(
                        "Segoe UI Emoji",
                        Font.PLAIN,
                        22
                )
        );

        g.setColor(Color.WHITE);

        FontMetrics fm =
                g.getFontMetrics();

        int drawX =
                x - fm.stringWidth(symbol) / 2;

        int drawY =
                y +
                (fm.getAscent() -
                 fm.getDescent()) / 2;

        g.drawString(
                symbol,
                drawX,
                drawY
        );

        g.setFont(oldFont);
    }

    // =====================================================
    // SYMBOL + COUNT
    // =====================================================

    private void drawTreasureWithCount(
            Graphics2D g,
            String symbol,
            int count,
            int x,
            int y
    ) {

        // Treasure symbol
        drawTreasureSymbol(
                g,
                symbol,
                x,
                y
        );

        // Count beside symbol
        g.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        16
                )
        );

        g.setColor(Color.WHITE);

        g.drawString(
                String.valueOf(count),
                x + 20,
                y + 6
        );
    }

    // =====================================================
    // UPDATE COUNTS
    // =====================================================

    public void setTreasureCounts(
            int keys,
            int blue,
            int green,
            int red,
            int purple,
            int coins,
            int fire,
            int boxes,
            int finalTreasure
    ) {

        this.keys = keys;
        this.blue = blue;
        this.green = green;
        this.red = red;
        this.purple = purple;
        this.coins = coins;
        this.fire = fire;
        this.boxes = boxes;
        this.finalTreasure = finalTreasure;

        repaint();
    }
}