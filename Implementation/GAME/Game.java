package metroidmaze;

import javax.swing.*;
import java.awt.*;

public class Game extends JFrame {

    private GameStatusPanel statusPanel;
    private EnemyManager enemyManager;
    private EnemyCollisionManager collisionManager;

    private int lives = 3;

    private boolean gameEnded = false;

    private long lastHitTime = 0;

    private final long HIT_DELAY = 1500;

    public Game() {

        // =====================================================
        // WINDOW
        // =====================================================

        setTitle("METROID MAZE EXPLORER");

        setSize(1250, 800);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setLocationRelativeTo(null);

        setResizable(false);

        // =====================================================
        // GAME PANEL
        // =====================================================

        GamePanel gamePanel =
                new GamePanel();

        // =====================================================
        // ENEMY
        // =====================================================

        enemyManager =
                new EnemyManager();

        collisionManager =
                new EnemyCollisionManager();

        // =====================================================
        // ROOM DIFFICULTY
        // =====================================================

        RoomDifficultyPanel difficultyPanel =
                new RoomDifficultyPanel();

        // =====================================================
        // STATUS
        // =====================================================

        statusPanel =
                new GameStatusPanel();
        
        statusPanel.setLives(3);

        statusPanel.setLives(lives);

        // =====================================================
        // MINI MAP
        // =====================================================

        MiniMapPanel miniMapPanel =
                new MiniMapPanel();

        miniMapPanel.setPreferredSize(
                new Dimension(250, 280)
        );

        // =====================================================
        // TREASURE STATUS
        // =====================================================

        TreasureStatusPanel treasureStatusPanel =
                new TreasureStatusPanel();

        // =====================================================
        // RIGHT PANEL
        // =====================================================

        JPanel rightPanel =
                new JPanel();

        rightPanel.setLayout(
                new BoxLayout(
                        rightPanel,
                        BoxLayout.Y_AXIS
                )
        );

        rightPanel.setBackground(
                Color.BLACK
        );

        rightPanel.add(
                miniMapPanel
        );

        rightPanel.add(
                Box.createVerticalStrut(10)
        );

        rightPanel.add(
                treasureStatusPanel
        );

        rightPanel.add(
                Box.createVerticalStrut(10)
        );

        ControlsPanel controlsPanel =
                new ControlsPanel();

        rightPanel.add(
                controlsPanel
        );

        // =====================================================
        // MAIN LAYOUT
        // =====================================================

        getContentPane().setLayout(
                new BorderLayout()
        );

        getContentPane().setBackground(
                Color.BLACK
        );

        // =====================================================
        // TOP PANEL
        // =====================================================

        JPanel topPanel =
                new JPanel();

        topPanel.setLayout(
                new BoxLayout(
                        topPanel,
                        BoxLayout.Y_AXIS
                )
        );

        topPanel.setBackground(
                Color.BLACK
        );

        topPanel.add(
                statusPanel
        );

        topPanel.add(
                difficultyPanel
        );

        getContentPane().add(
                topPanel,
                BorderLayout.NORTH
        );

        // =====================================================
        // GAME ROOM
        // =====================================================

        getContentPane().add(
                gamePanel,
                BorderLayout.CENTER
        );

        // =====================================================
        // RIGHT SIDE
        // =====================================================

        getContentPane().add(
                rightPanel,
                BorderLayout.EAST
        );

        // =====================================================
        // GAME TIMER
        // =====================================================

        Timer gameTimer =
                new Timer(
                        100,
                        e -> {

                            if (gameEnded) {
                                return;
                            }

                            // =================================
                            // ENEMY
                            // =================================

                            enemyManager.update(
                                    gamePanel.getPlayerX(),
                                    gamePanel.getPlayerY(),
                                    gamePanel.getCurrentRoom()
                            );

                            // =================================
                            // ENEMY COLLISION
                            // =================================

                            long currentTime =
                                    System.currentTimeMillis();

                            boolean enemyHit =
                                    collisionManager.enemyCaughtPlayer(
                                            gamePanel.getPlayerX(),
                                            gamePanel.getPlayerY(),
                                            enemyManager,
                                            gamePanel.getCurrentRoom()
                                    );

                            if (enemyHit
                                    && currentTime - lastHitTime
                                    >= HIT_DELAY) {

                                lastHitTime =
                                        currentTime;

                                lives--;

                                statusPanel.setLives(
                                        lives
                                );

                                // =============================
                                // GAME OVER
                                // =============================

                                if (lives <= 0) {

                                    gameEnded = true;

                                    ((Timer) e.getSource()).stop();

                                    showGameOverMessage();

                                    return;
                                }
                            }

                            // =================================
                            // MINI MAP
                            // =================================

                            miniMapPanel.setCurrentRoom(
                                    gamePanel.getCurrentRoom()
                            );

                            // =================================
                            // ROOM DIFFICULTY
                            // =================================

                            difficultyPanel.updateRoom(
                                    gamePanel.getCurrentRoom()
                            );

                            // =================================
                            // TREASURE COUNTS
                            // =================================

                            int keys =
                                    gamePanel.getCollectedKeys();

                            int blue =
                                    gamePanel.getCollectedBlue();

                            int green =
                                    gamePanel.getCollectedGreen();

                            int red =
                                    gamePanel.getCollectedRed();

                            int purple =
                                    gamePanel.getCollectedPurple();

                            int coins =
                                    gamePanel.getCollectedCoins();

                            int fire =
                                    gamePanel.getCollectedFire();

                            int boxes =
                                    gamePanel.getCollectedBoxes();

                            int finalTreasure =
                                    gamePanel.getCollectedFinal();

                            // =================================
                            // TREASURE DISPLAY
                            // =================================

                            treasureStatusPanel.setTreasureCounts(
                                    keys,
                                    blue,
                                    green,
                                    red,
                                    purple,
                                    coins,
                                    fire,
                                    boxes,
                                    finalTreasure
                            );

                            // =================================
                            // SCORE
                            // =================================

                            int score =
                                    (keys * 50)
                                    + (blue * 20)
                                    + (green * 30)
                                    + (red * 40)
                                    + (purple * 50)
                                    + (coins * 10)
                                    + (fire * 30)
                                    + (boxes * 40)
                                    + (finalTreasure * 100);

                            statusPanel.setScore(
                                    score
                            );

                            // =================================
                            // TOTAL TREASURES
                            // =================================

                            int totalCollected =
                                    keys
                                    + blue
                                    + green
                                    + red
                                    + purple
                                    + coins
                                    + fire
                                    + boxes
                                    + finalTreasure;

                            // =================================
                            // GAME COMPLETED
                            // =================================

                            if (totalCollected >= 26) {

                                gameEnded = true;

                                ((Timer) e.getSource()).stop();

                                showGameCompleteMessage(
                                        score
                                );
                            }
                        }
                );

        // =====================================================
        // START
        // =====================================================

        gameTimer.start();

        setVisible(true);
    }

    // =========================================================
    // GAME COMPLETED
    // =========================================================

    private void showGameCompleteMessage(
            int score) {

        Object[] options = {
                "RESTART GAME",
                "EXIT GAME"
        };

        int choice =
                JOptionPane.showOptionDialog(
                        this,

                        "CONGRATULATIONS!\n\n"
                        + "GAME COMPLETED!\n\n"
                        + "You collected all treasures!\n\n"
                        + "ALL 26 TREASURES COLLECTED\n\n"
                        + "FINAL SCORE: "
                        + score
                        + "\n\n"
                        + "Excellent work!",

                        "METROID MAZE EXPLORER",

                        JOptionPane.DEFAULT_OPTION,

                        JOptionPane.INFORMATION_MESSAGE,

                        null,

                        options,

                        options[0]
                );

        if (choice == 0) {

            restartGame();

        } else {

            System.exit(0);
        }
    }

    // =========================================================
    // GAME OVER
    // =========================================================

    private void showGameOverMessage() {

    Object[] options = {
        "RESTART GAME",
        "EXIT GAME"
    };

    int choice = JOptionPane.showOptionDialog(
            this,

            "GAME OVER!\n\n"
            + "The enemy caught you 3 times.\n"
            + "Your lives reached 0.\n\n"
            + "TRY AGAIN!",

            "METROID MAZE EXPLORER",

            JOptionPane.DEFAULT_OPTION,

            JOptionPane.ERROR_MESSAGE,

            null,

            options,

            options[0]
    );

    if (choice == 0) {

        // Restart the complete game
        dispose();

        SwingUtilities.invokeLater(
                Game::new
        );

    } else {

        // Exit game
        System.exit(0);
    }
}

    // =========================================================
    // RESTART
    // =========================================================

    private void restartGame() {

        dispose();

        SwingUtilities.invokeLater(
                Game::new
        );
    }

    // =========================================================
    // MAIN
    // =========================================================

    public static void main(
            String[] args) {

        SwingUtilities.invokeLater(
                Game::new
        );
    }
}