package metroidmaze;

import java.util.HashMap;
import java.util.Map;

public class DoorManager {

    // =====================================================
    // DOOR -> REQUIRED KEY
    // =====================================================

    private static final Map<String, String> doorKeys =
            new HashMap<>();

    static {

        // Room 1 -> Room 2
        doorKeys.put(
                "1-2",
                "KEY_1"
        );

        // Room 2 -> Room 3
        doorKeys.put(
                "2-3",
                "KEY_3"
        );

        // Room 3 -> Room 4
        doorKeys.put(
                "3-4",
                "KEY_5"
        );

        // Room 4 -> Room 5
        doorKeys.put(
                "4-5",
                "KEY_5"
        );

        // Room 5 -> Room 6
        doorKeys.put(
                "5-6",
                "KEY_3"
        );

        // Room 6 -> Room 7
        doorKeys.put(
                "6-7",
                "KEY_6"
        );

        // Room 7 -> Room 8
        doorKeys.put(
                "7-8",
                "KEY_3"
        );
    }

    // =====================================================
    // CHECK REQUIRED KEY
    // =====================================================

    public static boolean canOpenDoor(
            int fromRoom,
            int toRoom,
            int availableKeys) {

        String door =
                fromRoom + "-" + toRoom;

        String requiredKey =
                doorKeys.get(door);

        // No key required
        if (requiredKey == null) {
            return true;
        }

        // Player must have a key
        return availableKeys > 0;
    }

    // =====================================================
    // GET REQUIRED KEY
    // =====================================================

    public static String getRequiredKey(
            int fromRoom,
            int toRoom) {

        return doorKeys.get(
                fromRoom + "-" + toRoom
        );
    }

    // =====================================================
    // DOOR LOCKED MESSAGE
    // =====================================================

    public static String getLockedMessage(
            int fromRoom,
            int toRoom) {

        String key =
                getRequiredKey(
                        fromRoom,
                        toRoom
                );

        if (key == null) {
            return "";
        }

        return "🔒 DOOR LOCKED - "
                + key
                + " REQUIRED";
    }
}