package metroidmaze;

public class GameCompletionManager {

    // Total treasures in your current game
    private static final int TOTAL_TREASURES = 29;

    public static boolean isGameComplete(
            int keys,
            int blue,
            int green,
            int red,
            int purple,
            int coins,
            int fire,
            int boxes,
            int finalTreasure) {

        int collected =
                keys
                + blue
                + green
                + red
                + purple
                + coins
                + fire
                + boxes
                + finalTreasure;

        return collected >= TOTAL_TREASURES;
    }

    public static void showCompletionMessage(
            int score) {

        String message;

        if (score >= 800) {

            message =
                    "🎉 EXCELLENT! 🎉\n\n"
                    + "You collected ALL treasures!\n"
                    + "Amazing performance!\n\n"
                    + "FINAL SCORE: " + score;

        } else if (score >= 500) {

            message =
                    "👏 GOOD JOB! 👏\n\n"
                    + "You collected ALL treasures!\n"
                    + "Great performance!\n\n"
                    + "FINAL SCORE: " + score;

        } else {

            message =
                    "😊 WELL DONE! 😊\n\n"
                    + "You collected ALL treasures!\n"
                    + "Game completed!\n\n"
                    + "FINAL SCORE: " + score;
        }

        javax.swing.JOptionPane.showMessageDialog(
                null,
                message,
                "METROID MAZE EXPLORER - GAME COMPLETE",
                javax.swing.JOptionPane.INFORMATION_MESSAGE
        );
    }
}