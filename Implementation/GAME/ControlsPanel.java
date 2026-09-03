package metroidmaze;

import javax.swing.*;
import java.awt.*;

public class ControlsPanel extends JPanel {

    public ControlsPanel() {

        setPreferredSize(
                new Dimension(280, 70)
        );

        setBackground(Color.BLACK);

        setBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(Color.WHITE),
                        "CONTROLS",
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

        setLayout(
                new GridLayout(
                        2,
                        1
                )
        );

        JLabel moveLabel =
                new JLabel(
                        "↑ ↓ ← →  :  MOVE PLAYER",
                        SwingConstants.CENTER
                );

        moveLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );

        moveLabel.setForeground(
                Color.WHITE
        );

        JLabel collectLabel =
                new JLabel(
                        "E  :  COLLECT TREASURE",
                        SwingConstants.CENTER
                );

        collectLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );

        collectLabel.setForeground(
                Color.WHITE
        );

        add(moveLabel);
        add(collectLabel);
    }
}