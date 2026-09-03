package metroidmaze;

public class EnemyCollisionManager {

    private final int COLLISION_DISTANCE = 45;

    public boolean enemyCaughtPlayer(
            int playerX,
            int playerY,
            EnemyManager enemyManager,
            int currentRoom) {

        // Check ONLY enemies in the current room
        for (Enemy enemy : enemyManager.getEnemies()) {

            if (enemy.getRoom() != currentRoom) {
                continue;
            }

            int dx = playerX - enemy.getX();
            int dy = playerY - enemy.getY();

            double distance =
                    Math.sqrt(
                            dx * dx + dy * dy
                    );

            if (distance <= COLLISION_DISTANCE) {
                return true;
            }
        }

        // No enemy in this room = no collision
        return false;
    }
}