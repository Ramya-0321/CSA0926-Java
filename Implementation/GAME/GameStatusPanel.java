package metroidmaze;

import javax.swing.*;
import java.awt.*;

public class GameStatusPanel extends JPanel {

    private JLabel scoreLabel;
    private JLabel lifeLabel;
    private JLabel timerLabel;

    private int seconds = 0;
    private Timer timer;

    public GameStatusPanel() {

        setLayout(new BorderLayout());

        setBackground(Color.BLACK);

        // =================================================
        // GAME TITLE - ABOVE EVERYTHING
        // =================================================

        JLabel gameTitle = new JLabel(
                "METROID MAZE EXPLORER",
                SwingConstants.CENTER
        );

        gameTitle.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        26
                )
        );

        gameTitle.setForeground(Color.WHITE);

        gameTitle.setBorder(
                BorderFactory.createEmptyBorder(
                        8,
                        0,
                        8,
                        0
                )
        );

        add(
                gameTitle,
                BorderLayout.NORTH
        );

        // =================================================
        // SCORE, LIFE AND TIME
        // =================================================

        JPanel statusBoxes = new JPanel();

        statusBoxes.setLayout(
                new FlowLayout(
                        FlowLayout.CENTER,
                        20,
                        5
                )
        );

        statusBoxes.setBackground(Color.BLACK);

        // =================================================
        // SCORE BOX
        // =================================================

        JPanel scoreBox = createBox("SCORE");

        scoreLabel = new JLabel(
                "0",
                SwingConstants.CENTER
        );

        scoreLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        20
                )
        );

        scoreLabel.setForeground(Color.WHITE);

        scoreBox.add(scoreLabel);

        // =================================================
        // LIFE BOX
        // =================================================

        JPanel lifeBox = createBox("LIFE");

        lifeLabel = new JLabel(
                "❤️ 3",
                SwingConstants.CENTER
        );

        lifeLabel.setFont(
                new Font(
                        "Segoe UI Emoji",
                        Font.PLAIN,
                        22
                )
        );

        lifeLabel.setForeground(Color.WHITE);

        lifeBox.add(lifeLabel);

        // =================================================
        // TIME BOX
        // =================================================

        JPanel timerBox = createBox("TIME");

        timerLabel = new JLabel(
                "00:00",
                SwingConstants.CENTER
        );

        timerLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        20
                )
        );

        timerLabel.setForeground(Color.WHITE);

        timerBox.add(timerLabel);

        // =================================================
        // ADD BOXES
        // =================================================

        statusBoxes.add(scoreBox);
        statusBoxes.add(lifeBox);
        statusBoxes.add(timerBox);

        // =================================================
        // PUT BOXES BELOW TITLE
        // =================================================

        add(
                statusBoxes,
                BorderLayout.CENTER
        );

        // =================================================
        // TIMER
        // =================================================

        timer = new Timer(
                1000,
                e -> {

                    seconds++;

                    int minutes =
                            seconds / 60;

                    int remainingSeconds =
                            seconds % 60;

                    timerLabel.setText(
                            String.format(
                                    "%02d:%02d",
                                    minutes,
                                    remainingSeconds
                            )
                    );
                }
        );

        timer.start();
    }

    // =====================================================
    // CREATE BOX
    // =====================================================

    private JPanel createBox(String title) {

        JPanel panel = new JPanel();

        panel.setLayout(
                new BorderLayout()
        );

        panel.setBackground(Color.BLACK);

        panel.setPreferredSize(
                new Dimension(140, 55)
        );

        panel.setBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(
                                Color.WHITE
                        ),
                        title,
                        javax.swing.border.TitledBorder.CENTER,
                        javax.swing.border.TitledBorder.TOP,
                        new Font(
                                "Arial",
                                Font.BOLD,
                                13
                        ),
                        Color.WHITE
                )
        );

        return panel;
    }

    // =====================================================
    // UPDATE SCORE
    // =====================================================

    public void setScore(int score) {

        scoreLabel.setText(
                String.valueOf(score)
        );
    }

    // =====================================================
    // UPDATE LIFE
    // =====================================================

    public void setLives(int lives) {

        lifeLabel.setText(
                "❤️ " + lives
        );
    }

    // =====================================================
    // RESET TIMER
    // =====================================================

    public void resetTimer() {

        seconds = 0;

        timerLabel.setText(
                "00:00"
        );
    }

    // =====================================================
    // STOP TIMER
    // =====================================================

    public void stopTimer() {

        if (timer != null) {
            timer.stop();
        }
    }

    // =====================================================
    // START TIMER
    // =====================================================

    public void startTimer() {

        if (timer != null) {
            timer.start();
        }
    }
}