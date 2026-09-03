package metroidmaze;

import java.util.ArrayList;
import java.util.List;

public class EnemyManager {

    private final List<Enemy> enemies =
            new ArrayList<>();

    public EnemyManager() {
        createEnemies();
    }

    // =====================================================
    // CREATE FIXED ENEMIES
    // =====================================================

    private void createEnemies() {

    enemies.clear();

    // Room 1 - STARTING ROOM - NO ENEMY

    // Room 2 - Enemy
    enemies.add(new Enemy(2, 400, 250, 0));

    // Room 3 - Enemy
    enemies.add(new Enemy(3, 550, 350, 0));

    // Room 4 - No enemy

    // Room 5 - Enemy
    enemies.add(new Enemy(5, 550, 250, 0));

    // Room 6 - No enemy

    // Room 7 - Enemy
    enemies.add(new Enemy(7, 550, 300, 0));

    // Room 8 - GOAL ROOM - No enemy
}

    // =====================================================
    // UPDATE
    // =====================================================

    public void update(
            int playerX,
            int playerY,
            int currentRoom) {

        // Enemy does NOT move.
        // Its position remains fixed.
    }

    // =====================================================
    // GET ENEMIES
    // =====================================================

    public List<Enemy> getEnemies() {
        return enemies;
    }
}