package metroidmaze;

import javax.swing.*;
import java.awt.*;

public class EnemyStatusPanel extends JPanel {

    private JLabel enemyLabel;
    private JLabel roomLabel;

    public EnemyStatusPanel() {

        setPreferredSize(
                new Dimension(280, 65)
        );

        setBackground(
                Color.BLACK
        );

        setLayout(
                new GridLayout(
                        2,
                        1
                )
        );

        setBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(
                                Color.WHITE
                        ),
                        "ENEMY",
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

        enemyLabel =
                new JLabel(
                        "👾 ENEMY ACTIVE",
                        SwingConstants.CENTER
                );

        enemyLabel.setFont(
                new Font(
                        "Segoe UI Emoji",
                        Font.PLAIN,
                        15
                )
        );

        enemyLabel.setForeground(
                Color.WHITE
        );

        roomLabel =
                new JLabel(
                        "Room 2",
                        SwingConstants.CENTER
                );

        roomLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );

        roomLabel.setForeground(
                Color.WHITE
        );

        add(enemyLabel);
        add(roomLabel);
    }

    // =====================================================
    // UPDATE ENEMY STATUS
    // =====================================================

    public void updateStatus(
            boolean active,
            int room
    ) {

        if (active) {

            enemyLabel.setText(
                    "👾 ENEMY ACTIVE"
            );

        } else {

            enemyLabel.setText(
                    "NO ENEMY"
            );
        }

        roomLabel.setText(
                "Enemy Room: " + room
        );
    }
}