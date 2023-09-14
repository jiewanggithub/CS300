//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    (DragonTreasureRoom)
// Course:   CS 300 Fall 2022
//
// Author:   (Xuexuan Wang)
// Email:    (xwang2568@wisc.edu)
// Lecturer: (Mouna Kacem, Hobbes LeGault, or Jeff Nyhoff)
///////////////////////////////////////////////////////////////////////////////
import java.util.ArrayList;

/**
 * This class is using for creating Player object and the implementation of
 * player object
 */
public class Player {
    private Room currentRoom; //current location of the player

    /**
     * This is a constructor for Player object.
     *
     * @param currentRoom is the current room of the player we just
     *                    created.
     */
    public Player(Room currentRoom) {
        this.currentRoom = currentRoom;
    }

    /**
     * This is a getter method to get the current room of the player object.
     *
     * @return the current room of the player.
     */
    public Room getCurrentRoom() {
        return this.currentRoom;
    }

    // setter

    /**
     * This is a setter method to set the current room of the player object.
     */
    public void changeRoom(Room newRoom) {
        this.currentRoom = newRoom;
    }

    /**
     * This method is to verify whether the user can go to the destination room.
     *
     * @param destination the room user type in .
     * @return true if the destination room is one of the player's adjacent rooms;
     * Otherwise, return false.
     */
    public boolean canMoveTo(Room destination) {
        for (int i = 0; i < this.currentRoom.getAdjacentRooms().size(); i++) {
            if (this.currentRoom.getAdjacentRooms().get(i).equals(destination)) {
                return true;
            }
        }
        return false;
    }

    /**
     * This method is to verify whether the player can be transported in the current room.
     *
     * @return true if the type of the current room of the player object is portal;
     * otherwise, return false.
     */
    public boolean shouldTeleport() {
        if (this.currentRoom.getType().equals(RoomType.PORTAL)) {
            return true;
        }
        return false;
    }

    /**
     * This method is to identify the adjacent rooms around the current room of the player
     * object.
     *
     * @return a lists of adjacent rooms of the current room.
     */
    public ArrayList<Room> getAdjacentRoomsToPlayer() {
        return this.currentRoom.getAdjacentRooms();
    }

    /**
     * This method is to verify whether there is a dragon nearby the current room of player
     * object.
     *
     * @param d is the dragon object.
     * @return true is there is a dragon in any adjacent rooms of the current room;
     * otherwise, return false.
     */
    public boolean isDragonNearby(Dragon d) {
        for (int i = 0; i < this.currentRoom.getAdjacentRooms().size(); i++) {
            if (this.currentRoom.getAdjacentRooms().get(i).equals(d.getCurrentRoom())) {
                return true;
            }
        }
        return false;
    }

    /**
     * This method is to verify whether there is portal rooms nearby the current room of player
     * object.
     *
     * @return true is there is one or more than one portal rooms nearby;
     * otherwise, return false.
     */
    public boolean isPortalNearby() {
        for (int i = 0; i < this.currentRoom.getAdjacentRooms().size(); i++) {
            if (this.currentRoom.getAdjacentRooms().get(i).getType().equals(RoomType.PORTAL)) {
                return true;
            }
        }
        return false;
    }

    /**
     * This method is to verify whether there is a treasure room nearby.
     *
     * @return true if the types of any adjacent rooms is TREASURE;
     * otherwise, return false.
     */
    public boolean isTreasureNearby() {
        for (int i = 0; i < this.currentRoom.getAdjacentRooms().size(); i++) {
            if (this.currentRoom.getAdjacentRooms().get(i).getType().equals(RoomType.TREASURE)) {
                return true;
            }
        }
        return false;
    }
}
