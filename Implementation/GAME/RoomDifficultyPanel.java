package metroidmaze;

import javax.swing.*;
import java.awt.*;

public class RoomDifficultyPanel extends JPanel {

    private JLabel roomLabel;

    public RoomDifficultyPanel() {

        setPreferredSize(
                new Dimension(650, 40)
        );

        setBackground(Color.BLACK);

        roomLabel = new JLabel(
                "ROOM 1 | EASY TREASURE ROOM",
                SwingConstants.CENTER
        );

        roomLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        18
                )
        );

        roomLabel.setForeground(
                Color.WHITE
        );

        add(roomLabel);
    }

    public void updateRoom(int room) {

        String difficulty;

        if (room == 1 || room == 2) {

            difficulty =
                    "EASY TREASURE ROOM";

        } else if (
                room == 3 ||
                room == 4 ||
                room == 5
        ) {

            difficulty =
                    "MEDIUM TREASURE ROOM";

        } else {

            difficulty =
                    "HARD TREASURE ROOM";
        }

        roomLabel.setText(
                "ROOM " +
                room +
                " | " +
                difficulty
        );
    }
}