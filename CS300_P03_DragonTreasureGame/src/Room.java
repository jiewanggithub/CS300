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
 * This class is using for creating Room object and the implementation of
 * room object.
 */
public class Room {
    private RoomType type; //one of the four types a room could be
    private String roomDescription; //a brief description of the room
    private ArrayList<Room> adjRooms; //arraylist that holds the rooms adjacent
    private final int ID; //c
    private static int teleportLocationID; //place where all portal rooms will go to
    private static final String PORTAL_WARNING = "You feel a distortion in space nearby.\n";
    private static final String TREASURE_WARNING = "You sense that there is treasure nearby.\n";

    /**
     * This is a constructor to create the Room object.
     *
     * @param id              The unique id for each room to identify it.
     * @param roomDescription A brief description of the room.
     */
    public Room(int id, String roomDescription) {
        this.ID = id;
        this.roomDescription = roomDescription;
        this.setRoomType(RoomType.NORMAL);
        this.adjRooms = new ArrayList<>(0);
    }

    /**
     * This is a getter method to get the adjacent rooms around the current room.
     *
     * @return adjacent rooms nearby the current room.
     */
    public ArrayList<Room> getAdjacentRooms() {
        return this.adjRooms;
    }

    /**
     * This is a getter method to get the ID of the current room.
     *
     * @return unique ID for the current room to identify it
     */
    public int getID() {
        return this.ID;
    }

    /**
     * This method is a getter method to get a brief description of the current room.
     *
     * @return a brief description of the current room.
     */
    public String getRoomDescription() {
        return this.roomDescription;
    }

    /**
     * This is a getter method to get one of the four types a room could be.
     *
     * @return the type of the current room.
     */
    public RoomType getType() {
        return this.type;
    }

    /**
     * This is a setter method to set a new type of the current room.
     *
     * @param newType is the new room type used to replace the old one.
     */
    public void setRoomType(RoomType newType) {
        this.type = newType;
    }

    /**
     * This method is using for assigning the teleport location ID.
     *
     * @param teleportID is the teleport location ID
     */
    public static void assignTeleportLocation(int teleportID) {
        teleportLocationID = teleportID;
    }

    /**
     * THis method is using for checking whether there is
     * adjacent room.
     *
     * @param r the room candidate to check
     * @return true if the room r is adjacent for current room,
     * vice versa.
     */
    public boolean isAdjacent(Room r) {
        for (int i = 0; i < adjRooms.size(); i++) {
            if (adjRooms.get(i).equals(r)) {
                return true;
            }
        }
        return false;
    }

    /**
     * This method is a getter method to get the portal warning.
     *
     * @return the portal warning
     */
    public static String getPortalWarning() {
        return PORTAL_WARNING;
    }

    /**
     * This method is using for getting the treasure warning.
     *
     * @return the treasure warning
     */
    public static String getTreasureWarning() {
        return TREASURE_WARNING;
    }

    /**
     * This method is using for getting the teleport location room ID
     *
     * @return the teleport location room ID
     */
    public static int getTeleportationRoom() {
        return teleportLocationID;
    }

    /**
     * This method is using for adding a new adjacent room to the
     * current room.
     *
     * @param toAdd the new room to be added to adjacent room
     */
    public void addToAdjacentRooms(Room toAdd) {
        this.adjRooms.add(toAdd);
    }

    /**
     * Determines if the given object is equal to this room.
     * They are equal if other is a Room and their IDs are the same.
     *
     * @param other, another object to check if it is equal to this
     * @return true if the two rooms are equal, false otherwise
     * @author Michelle
     */
    @Override public boolean equals(Object other) {
        if (other instanceof Room) {
            Room otherRoom = (Room) other;
            return this.ID == otherRoom.ID;
        }
        return false;
    }

    /**
     * Returns a String representation of this room.
     *
     * @return the string representation of this room and
     * it’s object data field values
     * @author Michelle
     */
    @Override public String toString() {
        String s = this.ID + ": " + this.roomDescription + " (" + type + ")\n Adjacent Rooms: ";
        for (int i = 0; i < adjRooms.size(); i++) {
            s += adjRooms.get(i).ID + " ";
        }
        return s;
    }
}
