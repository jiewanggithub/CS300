//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    (DragonTreasureRoom)
// Course:   CS 300 Fall 2022
//
// Author:   (Xuexuan Wang)
// Email:    (xwang2568@wisc.edu)
// Lecturer: (Mouna Kacem, Hobbes LeGault, or Jeff Nyhoff)
///////////////////////////////////////////////////////////////////////////////


/**
 * This is a tester class to test the methods in Player, Room, Dragon.
 */
public class DragonTreasureTester {
    /**
     * This is a method to test the implementation of the instance method in room class.
     *
     * @return false if the instance method runs incorrectly;
     * otherwise, return true.
     */
    public static boolean testRoomInstanceMethods() {

        {
            // Test for constructor
            try {
                Room test = new Room(3, "Room3");
                if (test.getID() != 3 || !test.getRoomDescription().equals("Room3")) {
                    return false;
                }

            } catch (NullPointerException e) {
                // an unexpected exception was thrown
                e.printStackTrace(); // this will help locate the source of the bug
                return false;
            } catch (Exception e) {
                return false;
            }
        }
        {
            // Test for constructor
            try {
                Room test = new Room(4, "Room6");
                if (test.getID() != 4 || !test.getRoomDescription().equals("Room6")) {
                    return false;
                }

            } catch (NullPointerException e) {
                // an unexpected exception was thrown
                e.printStackTrace(); // this will help locate the source of the bug
                return false;
            } catch (Exception e) {
                return false;
            }
        }
        {
            // Test for room type
            try {
                Room test = new Room(22222, "RedRoom");
                test.setRoomType(RoomType.TREASURE);
                if (test.getID() != 22222 || !test.getRoomDescription().equals("RedRoom")
                    || test.getType() != RoomType.TREASURE) {
                    return false;
                }

            } catch (NullPointerException e) {
                // an unexpected exception was thrown
                e.printStackTrace(); // this will help locate the source of the bug
                return false;
            } catch (Exception e) {
                return false;
            }
        }
        {
            // Test for room type
            try {
                Room test = new Room(22222, "RedRoom");
                test.setRoomType(RoomType.TREASURE);
                if (test.getID() != 22222 || !test.getRoomDescription().equals("RedRoom")
                    || test.getType() != RoomType.TREASURE) {
                    return false;
                }

            } catch (NullPointerException e) {
                // an unexpected exception was thrown
                e.printStackTrace(); // this will help locate the source of the bug
                return false;
            } catch (Exception e) {
                return false;
            }
        }

        {
            try {

                // Test for the method of addToAdjacentRooms and getAdjacentRooms
                Room test = new Room(1, "Room1");
                test.setRoomType(RoomType.TREASURE);
                Room test1 = new Room(2, "Room2");
                test1.setRoomType(RoomType.TREASURE);
                Room test2 = new Room(3, "Room3");
                test2.setRoomType(RoomType.TREASURE);
                Room test3 = new Room(4, "Room4");
                test3.setRoomType(RoomType.TREASURE);

                test.addToAdjacentRooms(test1);
                test.addToAdjacentRooms(test2);
                test.addToAdjacentRooms(test3);
                // Added test1 test2 test3 into my adj array list. There should be 3 adj rooms around test room
                if (test.getAdjacentRooms().size() != 3 || !test.getAdjacentRooms().get(0)
                    .equals(test1) || !test.getAdjacentRooms().get(1).equals(test2)
                    || !test.getAdjacentRooms().get(2).equals(test3)) {
                    return false;
                }

            } catch (NullPointerException e) {
                // an unexpected exception was thrown
                e.printStackTrace(); // this will help locate the source of the bug
                return false;
            } catch (Exception e) {
                return false;
            }
        }
        {
            try {

                Room test = new Room(1, "Room1");
                test.setRoomType(RoomType.PORTAL);
                Room test1 = new Room(2, "Room2");
                test1.setRoomType(RoomType.TREASURE);
                Room test2 = new Room(3, "Room3");
                test2.setRoomType(RoomType.PORTAL);
                Room test3 = new Room(4, "Room4");
                test3.setRoomType(RoomType.TREASURE);

                test.addToAdjacentRooms(test1);
                test.addToAdjacentRooms(test2);
                test.addToAdjacentRooms(test3);
                // Added test1 test2 test3 into my adj array list. There should be 3 adj rooms around test room
                if (test.getAdjacentRooms().size() != 3 || !test.getAdjacentRooms().get(0)
                    .equals(test1) || test1.getType() != RoomType.TREASURE
                    || !test.getAdjacentRooms().get(1).equals(test2)
                    || test2.getType() != RoomType.PORTAL || !test.getAdjacentRooms().get(2)
                    .equals(test3) || test3.getType() != RoomType.TREASURE) {
                    return false;
                }

            } catch (NullPointerException e) {
                // an unexpected exception was thrown
                e.printStackTrace(); // this will help locate the source of the bug
                return false;
            } catch (Exception e) {
                return false;
            }
        }
        return true;
    }

    /**
     * This is a method to test the implementation of the static method in room class.
     *
     * @return false if the instance method runs incorrectly;
     * otherwise, return true.
     */
    public static boolean testRoomStaticMethods() {
        {
            try {
                Room test = new Room(1, "1");
                test.setRoomType(RoomType.PORTAL);
                String warning = "";
                if (test.getType() == RoomType.PORTAL) {
                    warning = Room.getPortalWarning();
                    if (warning == "") {
                        return false;
                    }
                }

            } catch (Exception e) {
                // an unexpected exception was thrown
                e.printStackTrace(); // this will help locate the source of the bug
                return false;
            }

        }
        {
            try {
                // Test for getTreasureWarning method in Room class
                Room test = new Room(1, "1");
                test.setRoomType(RoomType.TREASURE);
                String warning = "";
                if (test.getType() == RoomType.TREASURE) {
                    warning = Room.getTreasureWarning();
                    if (warning == "") {
                        return false;
                    }
                }

            } catch (Exception e) {
                // an unexpected exception was thrown
                e.printStackTrace(); // this will help locate the source of the bug
                return false;
            }

        }
        {
            try {
                // Test for assignTeleportLocation and getTeleportlocation method
                Room.assignTeleportLocation(1);
                if (Room.getTeleportationRoom() != 1) {
                    return false;
                }

            } catch (Exception e) {
                // an unexpected exception was thrown
                e.printStackTrace(); // this will help locate the source of the bug
                return false;
            }

        }
        return true;
    }

    /**
     * This is a method to test the implementation of the canMoveTo method in player class.
     *
     * @return false if the method runs incorrectly;
     * otherwise, return true.
     */
    public static boolean testPlayerCanMoveTo() {
        {
            Room test1 = new Room(1, "1");
            Room test2 = new Room(2, "2");
            Room test3 = new Room(3, "3");
            Room test4 = new Room(4, "4");
            Player test = new Player(test1);
            test1.addToAdjacentRooms(test2);
            test1.addToAdjacentRooms(test3);
            test1.addToAdjacentRooms(test4);
            if (!test.canMoveTo(test2) || !test.canMoveTo(test3) || !test.canMoveTo(test4)) {
                return false;
            }
        }

        {
            Room test1 = new Room(1, "1");
            Room test2 = new Room(2, "2");
            Room test3 = new Room(3, "3");
            Room test4 = new Room(4, "4");
            Player test = new Player(test1);
            test1.addToAdjacentRooms(test2);
            test1.addToAdjacentRooms(test3);
            if (!test.canMoveTo(test2) || !test.canMoveTo(test3) || test.canMoveTo(test4)) {
                return false;
            }
        }
        return true;
    }

    /**
     * This is a method to test the implementation of the shouldTeleport method in player class.
     *
     * @return false if the instance method runs incorrectly;
     * otherwise, return true.
     */
    public static boolean testPlayerShouldTeleport() {
        {
            Room test1 = new Room(1, "1");
            test1.setRoomType(RoomType.PORTAL);
            Player test = new Player(test1);
            if (!test.shouldTeleport()) {
                return false;
            }
        }

        {
            Room test1 = new Room(1, "1");
            test1.setRoomType(RoomType.TREASURE);
            Player test = new Player(test1);
            if (test.shouldTeleport()) {
                return false;
            }
        }
        return true;
    }

    /**
     * This is a method to test the implementation of the instance method in player class.
     *
     * @return false if the instance method runs incorrectly;
     * otherwise, return true.
     */
    public static boolean testPlayerDetectNearbyRooms() {
        {
            Room test1 = new Room(1, "1");
            Room test2 = new Room(2, "2");
            Player test = new Player(test1);
            test1.addToAdjacentRooms(test2);
            test2.setRoomType(RoomType.PORTAL);
            if (!test.isPortalNearby()) {
                return false;
            }
            if (test.isTreasureNearby()) {
                return false;
            }
        }

        {
            Room test1 = new Room(1, "1");
            Room test2 = new Room(2, "2");
            Player test = new Player(test1);
            test1.addToAdjacentRooms(test2);
            test2.setRoomType(RoomType.TREASURE);
            if (test.isPortalNearby()) {
                return false;
            }
            if (!test.isTreasureNearby()) {
                return false;
            }
        }
        return true;
    }

    /**
     * This is a method to test the implementation of the method chengRoom in dragon class.
     *
     * @return false if the instance method runs incorrectly;
     * otherwise, return true.
     */
    public static boolean testDragonChangeRooms() {
        {
            Room test1 = new Room(1, "2");
            Room test2 = new Room(1, "4");
            Room test3 = new Room(23, "3");
            Room testRoom = new Room(1, "Room1");
            testRoom.addToAdjacentRooms(test2);
            testRoom.addToAdjacentRooms(test3);
            test3.setRoomType(RoomType.PORTAL);
            testRoom.addToAdjacentRooms(test1);
            test1.setRoomType(RoomType.PORTAL);
            Dragon newDragon = new Dragon(testRoom);
            if (!newDragon.getCurrentRoom().equals(testRoom)) {
                return false;
            }
            newDragon.changeRooms();
            if (!newDragon.getCurrentRoom().equals(test2)) {
                return false;
            }
        }
        {
            Room test1 = new Room(1, "2");
            Room test2 = new Room(1, "4");
            Room test3 = new Room(23, "3");
            Room testRoom = new Room(1, "Room1");
            testRoom.addToAdjacentRooms(test2);
            testRoom.addToAdjacentRooms(test3);
            test3.setRoomType(RoomType.PORTAL);
            testRoom.addToAdjacentRooms(test1);
            Dragon newDragon = new Dragon(testRoom);
            if (!newDragon.getCurrentRoom().equals(testRoom)) {
                return false;
            }
            newDragon.changeRooms();
            if (newDragon.getCurrentRoom().getType() == RoomType.PORTAL) {
                return false;
            }
        }

        return true;
    }

    /**
     * this main will print out the test method return value
     *
     * @param args
     */
    public static void main(String[] args) {
        System.out.println(testRoomInstanceMethods());
        System.out.println(testRoomStaticMethods());
        System.out.println(testPlayerCanMoveTo());
        System.out.println(testPlayerShouldTeleport());
        System.out.println(testPlayerDetectNearbyRooms());
        System.out.println(testDragonChangeRooms());
    }
}
