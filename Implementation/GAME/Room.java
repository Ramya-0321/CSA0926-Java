package metroidmaze;

public class Room {

    private final int roomNumber;
    private final String theme;

    private boolean topDoor;
    private boolean bottomDoor;
    private boolean leftDoor;
    private boolean rightDoor;

    public Room(
            int roomNumber,
            String theme,
            boolean topDoor,
            boolean bottomDoor,
            boolean leftDoor,
            boolean rightDoor) {

        this.roomNumber = roomNumber;
        this.theme = theme;

        this.topDoor = topDoor;
        this.bottomDoor = bottomDoor;
        this.leftDoor = leftDoor;
        this.rightDoor = rightDoor;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getTheme() {
        return theme;
    }

    public boolean hasTopDoor() {
        return topDoor;
    }

    public boolean hasBottomDoor() {
        return bottomDoor;
    }

    public boolean hasLeftDoor() {
        return leftDoor;
    }

    public boolean hasRightDoor() {
        return rightDoor;
    }
}
