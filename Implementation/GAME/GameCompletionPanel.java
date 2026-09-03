package metroidmaze;

import javax.swing.*;
import java.awt.*;

public class GameCompletionPanel extends JPanel {

    private int score;
    private int lives;
    private int treasures;
    private int totalTreasures;
    private long timeSeconds;

    public GameCompletionPanel(
            int score,
            int lives,
            int treasures,
            int totalTreasures,
            long timeSeconds) {

        this.score = score;
        this.lives = lives;
        this.treasures = treasures;
        this.totalTreasures = totalTreasures;
        this.timeSeconds = timeSeconds;

        setBackground(Color.BLACK);
        setLayout(new BorderLayout());

        // =================================================
        // CHEERING MESSAGE
        // =================================================

        JLabel title = new JLabel(
                getPerformanceMessage(),
                SwingConstants.CENTER
        );

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        34
                )
        );

        title.setForeground(Color.WHITE);

        title.setBorder(
                BorderFactory.createEmptyBorder(
                        25, 10, 15, 10
                )
        );

        add(
                title,
                BorderLayout.NORTH
        );

        // =================================================
        // PROGRESS
        // =================================================

        JPanel progressPanel = new JPanel();

        progressPanel.setBackground(Color.BLACK);

        progressPanel.setLayout(
                new GridLayout(
                        5,
                        1,
                        5,
                        5
                )
        );

        progressPanel.add(
                createLabel(
                        "FINAL SCORE : " + score
                )
        );

        progressPanel.add(
                createLabel(
                        "TREASURES : "
                                + treasures
                                + " / "
                                + totalTreasures
                )
        );

        progressPanel.add(
                createLabel(
                        "LIFE REMAINING : "
                                + lives
                )
        );

        progressPanel.add(
                createLabel(
                        "TIME : "
                                + formatTime()
                )
        );

        progressPanel.add(
                createLabel(
                        "PROGRESS : "
                                + calculateProgress()
                                + "%"
                )
        );

        add(
                progressPanel,
                BorderLayout.CENTER
        );

        // =================================================
        // FINAL MESSAGE
        // =================================================

        JLabel message = new JLabel(
                getFinalMessage(),
                SwingConstants.CENTER
        );

        message.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        22
                )
        );

        message.setForeground(Color.WHITE);

        message.setBorder(
                BorderFactory.createEmptyBorder(
                        15, 10, 25, 10
                )
        );

        add(
                message,
                BorderLayout.SOUTH
        );
    }

    // =====================================================
    // PERFORMANCE
    // =====================================================

    private String getPerformanceMessage() {

        int progress =
                calculateProgress();

        if (progress >= 90) {
            return "🏆 EXCELLENT! YOU ARE A MAZE MASTER! 🏆";
        }

        if (progress >= 70) {
            return "🎉 GREAT JOB! EXCELLENT PROGRESS! 🎉";
        }

        if (progress >= 50) {
            return "👏 GOOD WORK! YOU COMPLETED THE MAZE! 👏";
        }

        return "🎊 WELL DONE! YOU REACHED THE GOAL! 🎊";
    }

    // =====================================================
    // FINAL MESSAGE
    // =====================================================

    private String getFinalMessage() {

        int progress =
                calculateProgress();

        if (progress >= 90) {
            return "Amazing performance! You collected almost everything!";
        }

        if (progress >= 70) {
            return "Fantastic! You explored the maze very well!";
        }

        if (progress >= 50) {
            return "Good job! You successfully completed your mission!";
        }

        return "Congratulations! You successfully reached the final room!";
    }

    // =====================================================
    // PROGRESS
    // =====================================================

    private int calculateProgress() {

        if (totalTreasures <= 0) {
            return 100;
        }

        return Math.min(
                100,
                (treasures * 100) / totalTreasures
        );
    }

    // =====================================================
    // TIME
    // =====================================================

    private String formatTime() {

        long minutes =
                timeSeconds / 60;

        long seconds =
                timeSeconds % 60;

        return String.format(
                "%02d:%02d",
                minutes,
                seconds
        );
    }

    // =====================================================
    // LABEL
    // =====================================================

    private JLabel createLabel(
            String text) {

        JLabel label =
                new JLabel(
                        text,
                        SwingConstants.CENTER
                );

        label.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        18
                )
        );

        label.setForeground(
                Color.WHITE
        );

        return label;
    }
}