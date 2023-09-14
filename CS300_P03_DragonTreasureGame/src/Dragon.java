//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    (DragonTreasureRoom)
// Course:   CS 300 Fall 2022
//
// Author:   (Xuexuan Wang)
// Email:    (xwang2568@wisc.edu)
// Lecturer: (Mouna Kacem, Hobbes LeGault, or Jeff Nyhoff)
///////////////////////////////////////////////////////////////////////////////
import java.util.Random;

/**
 * This class is a class to create dragon object and implementation of
 * dragon object.
 *
 * @author Xuexuan Wang
 */
public class Dragon {
    private Room currentRoom; //current location of the dragon
    private Random randGen; //random num generator used for moving
    private static final String DRAGON_WARNING = "You hear a fire breathing nearby!\n";

    /**
     * This is a dragon constructor to create a dragon object.
     *
     * @param currentRoom is the current room of the dragon.
     */
    public Dragon(Room currentRoom) {
        this.currentRoom = currentRoom;
        randGen = new Random();
    }

    /**
     * This is a getter method to get the current room of the dragon.
     *
     * @return the current room of the dragon.
     */
    public Room getCurrentRoom() {
        return this.currentRoom;
    }

    /**
     * This method is using for randomly assigning a new room if the random
     * room is not a portal room.
     */
    public void changeRooms() {
        int randomIndex;
        boolean condition = true;
        while (condition) {
            randomIndex = randGen.nextInt(this.currentRoom.getAdjacentRooms().size());
            if (this.currentRoom.getAdjacentRooms().get(randomIndex).getType() != RoomType.PORTAL) {
                this.currentRoom = this.currentRoom.getAdjacentRooms().get(randomIndex);
                condition = false;
            }
        }
    }

    /**
     * This method is a method to get the dragon warning.
     *
     * @return the dragon warning
     */
    public static String getDragonWarning() {
        return DRAGON_WARNING;
    }
}
