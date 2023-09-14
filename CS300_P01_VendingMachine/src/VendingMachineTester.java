//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    (descriptive title of the program making use of this file)
// Course:   CS 300 Fall 2022
//
// Author:   (Xuexuan Wang)
// Email:    (xwang2568 @wisc.edu email address)
// Lecturer: (Mouna Kacem, Hobbes LeGault, or Jeff Nyhoff)
//
//
// Persons:         (identify each by name and describe how they helped)
// Online Sources:  (identify each by URL and describe how it helped)
//
///////////////////////////////////////////////////////////////////////////////

import java.util.Arrays;

/**
 * This tester class will test the correctness of methods in vending machine class. If all these methods are
 * doing well, the tester main method will return true otherwise returning false;
 */
public class VendingMachineTester {
    /**
     * This method checks the correctness of containsItem defined in the VendingMachine class. This method
     * returns true if the test verifies a correct functionality and false if any bug is detected
     *
     * @return true if the test verifies a correct functionality and false if any bug is detected
     */
    public static boolean testGetIndexNextItem() {
        // 1. Next item to be dispensed is NOT found: the expected output is -1
        {
            // define the vending machine
            String[][] items =
                    new String[][]{{"Water", "15"}, {"Chocolate", "10"}, {"Juice", "20"}, null, null, null};
            int itemsCount = 3;

            // check the correctness of the output
            if (VendingMachine.getIndexNextItem("candy", items, itemsCount) != -1) {
                System.out.println(
                        "testGetIndexNextItem-scenario 1. Problem detected: Your getIndexNextItem did not return "
                                + "-1 when no match found.");
                return false;
            }
            // Check that the method did not make change to the contents of the array items passed as
            // input
            String[][] originalItems =
                    new String[][]{{"Water", "15"}, {"Chocolate", "10"}, {"Juice", "20"}, null, null, null};
            if (!Arrays.deepEquals(items, originalItems)) {
                System.out.println(
                        "testGetIndexNextItem-scenario 1. Problem detected: Your getIndexNextItem did make "
                                + "changes to the content of the array passed as input.");
                return false;
            }
        }

        // 2. Next item to be dispensed is at index 0
        {
            String[][] items = new String[][]{{"Water", "1"}, {"Chocolate", "10"}, {"Juice", "20"},
                    {"Water", "5"}, {"Candy", "30"}, {"Water", "15"}, {"Chocolate", "10"}, null, null};
            int itemsCount = 7;

            // check the correctness of the output
            if (VendingMachine.getIndexNextItem("Water", items, itemsCount) != 0) {
                System.out.println(
                        "testGetIndexNextItem-scenario 2. Problem detected: Your getIndexNextItem did not return "
                                + "the expected output when the vending machines contains multiple matches with the "
                                + "provided item description and the matching item with the soonest expiration date "
                                + "is at index 0.");
                return false;
            }
            // Check that the method did not make change to the contents of the array items passed as
            // input
            String[][] originalItems =
                    new String[][]{{"Water", "1"}, {"Chocolate", "10"}, {"Juice", "20"}, {"Water", "5"},
                            {"Candy", "30"}, {"Water", "15"}, {"Chocolate", "10"}, null, null};
            if (!Arrays.deepEquals(items, originalItems)) {
                System.out.println(
                        "testGetIndexNextItem-scenario 2. Problem detected: Your getIndexNextItem did make "
                                + "changes to the content of the array passed as input.");
                return false;
            }
        }

        // 3. Next item to be dispensed is at the end of the array
        {
            String[][] items = new String[][]{{"Water", "15"}, {"Chocolate", "20"}, {"Juice", "20"},
                    {"Water", "5"}, {"Candy", "30"}, {"Water", "15"}, {"Chocolate", "10"}, null, null};
            int itemsCount = 7;

            // check the correctness of the output
            if (VendingMachine.getIndexNextItem("Chocolate", items, itemsCount) != 6) {
                System.out.println(
                        "testGetIndexNextItem-scenario 3. Problem detected: Your getIndexNextItem did not return "
                                + "the expected output when the vending machines contains multiple matches with the "
                                + "provided item description and the matching item with the soonest expiration date "
                                + "is at the end of the array");
                return false;
            }
            // Check that the method did not make change to the contents of the array items passed as
            // input
            String[][] originalItems =
                    new String[][]{{"Water", "15"}, {"Chocolate", "20"}, {"Juice", "20"}, {"Water", "5"},
                            {"Candy", "30"}, {"Water", "15"}, {"Chocolate", "10"}, null, null};
            if (!Arrays.deepEquals(items, originalItems)) {
                System.out.println(
                        "testGetIndexNextItem-scenario 3. Problem detected: Your getIndexNextItem did make "
                                + "changes to the content of the array passed as input.");
                return false;
            }
        }

        // 4. Next item to be dispensed is at the middle of the array
        {
            String[][] items = new String[][]{{"Water", "15"}, {"Chocolate", "10"}, {"Juice", "20"},
                    {"Water", "5"}, {"Candy", "30"}, {"Water", "15"}, {"Chocolate", "10"}, null, null};
            int itemsCount = 7;

            // check the correctness of the output
            if (VendingMachine.getIndexNextItem("Water", items, itemsCount) != 3) {
                System.out.println(
                        "testGetIndexNextItem-scenario 4. Problem detected: Your getIndexNextItem did not return "
                                + "the expected output when the vending machines contains matches with the provided "
                                + "item description with different expiration dates.");
                return false;
            }
            // Check that the method did not make change to the contents of the array items passed as
            // input
            String[][] originalItems =
                    new String[][]{{"Water", "15"}, {"Chocolate", "10"}, {"Juice", "20"}, {"Water", "5"},
                            {"Candy", "30"}, {"Water", "15"}, {"Chocolate", "10"}, null, null};
            if (!Arrays.deepEquals(items, originalItems)) {
                System.out.println(
                        "testGetIndexNextItem-scenario 4. Problem detected: Your getIndexNextItem did make "
                                + "changes to the content of the array passed as input.");
                return false;
            }
        }

        // 5. Next item to be dispensed is at the middle of the array
        {
            String[][] items = new String[][]{{"Water", "15"}, {"Chocolate", "10"}, {"Juice", "20"},
                    {"Water", "5"}, {"Candy", "30"}, {"Water", "15"}, {"Chocolate", "10"}, null, null};
            int itemsCount = 7;

            // check the correctness of the output
            if (VendingMachine.getIndexNextItem("Juice", items, itemsCount) != 2) {
                System.out.println(
                        "testGetIndexNextItem-scenario 4. Problem detected: Your getIndexNextItem did not return "
                                + "the expected output when the vending machines contains matches with the provided "
                                + "item description with different expiration dates.");
                return false;
            }
            // Check that the method did not make change to the contents of the array items passed as
            // input
            String[][] originalItems =
                    new String[][]{{"Water", "15"}, {"Chocolate", "10"}, {"Juice", "20"}, {"Water", "5"},
                            {"Candy", "30"}, {"Water", "15"}, {"Chocolate", "10"}, null, null};
            if (!Arrays.deepEquals(items, originalItems)) {
                System.out.println(
                        "testGetIndexNextItem-scenario 4. Problem detected: Your getIndexNextItem did make "
                                + "changes to the content of the array passed as input.");
                return false;
            }
        }

        return true; // No bug detected
    }

    /**
     * This method checks the correctness of containsItem defined in the VendingMachine class. This method
     * returns true if the test verifies a correct functionality and false if any bug is detected
     *
     * @return true if the test verifies a correct functionality and false if any bug is detected
     */
    public static boolean testContainsItem() {

        { // 1.successful search returning true
            String[][] items = new String[][]{{"Water", "50"}, {"Soda", "60"}, {"Cookies", "10"}, {"Water", "20"},
                    {"Soda", "100"}, null};
            int itemsCount = 5;

            String description = "Water";
            if (true != VendingMachine.containsItem(description, items, 5)) {
                return false;
            }
            String[][] originalItems =
                    new String[][]{{"Water", "50"}, {"Soda", "60"}, {"Cookies", "10"}, {"Water", "20"},
                            {"Soda", "100"}, null};

            if (!Arrays.deepEquals(items, originalItems)) {
                System.out.println(
                        "test-ContainsItem scenario 1. Problem detected: Your ContainsItem did make "
                                + "changes to the content of the array passed as input.");
                return false;
            }

        }

        { // 2.successful search returning false
            String[][] items = new String[][]{{"Water", "50"}, {"Soda", "60"}, {"Cookies", "10"}, {"Water", "20"},
                    {"Soda", "100"}, null};
            int itemsCount = 5;
            String description = "This is Hip-hop";
            if (false != VendingMachine.containsItem(description, items, 5)) {
                return false;
            }
            String[][] originalItems =
                    new String[][]{{"Water", "50"}, {"Soda", "60"}, {"Cookies", "10"}, {"Water", "20"},
                            {"Soda", "100"}, null};

            if (!Arrays.deepEquals(items, originalItems)) {
                System.out.println(
                        "test-ContainsItem scenario 2. Problem detected: Your ContainsItem did make "
                                + "changes to the content of the array passed as input.");
                return false;
            }

        }
        return true;
    }

    /**
     * This method checks the correctness of getItemAtIndex defined in the VendingMachine class. This method
     * returns true if the test verifies a correct functionality and false if any bug is detected
     *
     * @return true if the test verifies a correct functionality and false if any bug is detected
     */

    public static boolean testGetItemAtIndex() {

        {   //(1) the provided index is out of the range 0 - itemsCount-1
            String[][] items =
                    new String[][]{{"Water", "50"}, {"Soda", "60"}, {"Cookies", "10"}, {"Water", "20"},
                            {"Soda", "100"}, {"Water", "30"}, {"Soda", "20"}, null, null, null};
            int itemsCount = 7;
            String expected = "ERROR INVALID INDEX";
            if (!expected.equals(VendingMachine.getItemAtIndex(-1, items, itemsCount))) {
                return false;
            }
            String[][] originalItems =
                    new String[][]{{"Water", "50"}, {"Soda", "60"}, {"Cookies", "10"}, {"Water", "20"},
                            {"Soda", "100"}, {"Water", "30"}, {"Soda", "20"}, null, null, null};

            if (!Arrays.deepEquals(items, originalItems)) {
                System.out.println(
                        "test-GetItemAtIndex scenario 1. Problem detected: Your GetItemAtIndex did make "
                                + "changes to the content of the array passed as input.");
                return false;
            }
        }

        {   //(2) the provided index is out of the range 0 - itemsCount-1
            String[][] items =
                    new String[][]{{"Water", "50"}, {"Soda", "60"}, {"Cookies", "10"}, {"Water", "20"},
                            {"Soda", "100"}, {"Water", "30"}, {"Soda", "20"}, null, null, null};
            int itemsCount = 7;
            String expected = "ERROR INVALID INDEX";
            if (!expected.equals(VendingMachine.getItemAtIndex(7, items, itemsCount))) {
                return false;
            }
            String[][] originalItems =
                    new String[][]{{"Water", "50"}, {"Soda", "60"}, {"Cookies", "10"}, {"Water", "20"},
                            {"Soda", "100"}, {"Water", "30"}, {"Soda", "20"}, null, null, null};

            if (!Arrays.deepEquals(items, originalItems)) {
                System.out.println(
                        "test-GetItemAtIndex scenario 2. Problem detected: Your GetItemAtIndex did make "
                                + "changes to the content of the array passed as input.");
                return false;
            }
        }

        {   //(3) the provided index is in bounds [0..itemsCount-1].
            String[][] items =
                    new String[][]{{"Water", "50"}, {"Soda", "60"}, {"Cookies", "10"}, {"Water", "20"},
                            {"Soda", "100"}, {"Water", "30"}, {"Soda", "20"}, null, null, null};
            int itemsCount = 7;
            String expected = "Water (50)";
            if (!expected.equals(VendingMachine.getItemAtIndex(0, items, itemsCount))) {
                return false;
            }
            String[][] originalItems =
                    new String[][]{{"Water", "50"}, {"Soda", "60"}, {"Cookies", "10"}, {"Water", "20"},
                            {"Soda", "100"}, {"Water", "30"}, {"Soda", "20"}, null, null, null};

            if (!Arrays.deepEquals(items, originalItems)) {
                System.out.println(
                        "test-GetItemAtIndex scenario 3. Problem detected: Your GetItemAtIndex did make "
                                + "changes to the content of the array passed as input.");
                return false;
            }
        }

        {   //(4) the provided index is in bounds [0..itemsCount-1].
            String[][] items =
                    new String[][]{{"Water", "50"}, {"Soda", "60"}, {"Cookies", "10"}, {"Water", "20"},
                            {"Soda", "100"}, {"Water", "30"}, {"Soda", "20"}, null, null, null};
            int itemsCount = 7;
            String expected = "Cookies (10)";
            if (!expected.equals(VendingMachine.getItemAtIndex(2, items, itemsCount))) {
                return false;
            }
            String[][] originalItems =
                    new String[][]{{"Water", "50"}, {"Soda", "60"}, {"Cookies", "10"}, {"Water", "20"},
                            {"Soda", "100"}, {"Water", "30"}, {"Soda", "20"}, null, null, null};

            if (!Arrays.deepEquals(items, originalItems)) {
                System.out.println(
                        "test-GetItemAtIndex scenario 4. Problem detected: Your GetItemAtIndex did make "
                                + "changes to the content of the array passed as input.");
                return false;
            }
        }
        return true;
    }

    /**
     * This method checks the correctness of getItemOccurrences defined in the VendingMachine class.
     *
     * @return true if all cases doing well, otherwise returning false;
     */
    public static boolean testGetItemsOccurrences() {

        {   //(1) no match found so that the method returns zero

            String[][] items =
                    new String[][]{{"Water", "50"}, {"Soda", "60"}, {"Cookies", "10"}, {"Water", "20"},
                            {"Soda", "100"}, {"Water", "30"}, {"Soda", "20"}, null, null, null};
            int itemsCount = 7;

            String description = "Cherry";
            int expected = 0;
            if (expected != VendingMachine.getItemOccurrences(description, items, itemsCount)) {
                return false;
            }
            String[][] originalItems =
                    new String[][]{{"Water", "50"}, {"Soda", "60"}, {"Cookies", "10"}, {"Water", "20"},
                            {"Soda", "100"}, {"Water", "30"}, {"Soda", "20"}, null, null, null};

            if (!Arrays.deepEquals(items, originalItems)) {
                System.out.println(
                        "test-GetItemsOccurrences scenario 1. Problem detected: Your GetItemsOccurrences did make "
                                + "changes to the content of the array passed as input.");
                return false;
            }
        }

        {   //(2) the items array contains multiple occurrences of the provided item description.

            String[][] items =
                    new String[][]{{"Water", "50"}, {"Soda", "60"}, {"Cookies", "10"}, {"Water", "20"},
                            {"Soda", "100"}, {"Water", "30"}, {"Soda", "20"}, null, null, null};
            int itemsCount = 7;

            String description = "Soda";
            int expected = 3;
            if (expected != VendingMachine.getItemOccurrences(description, items, itemsCount)) {
                return false;
            }
            String[][] originalItems =
                    new String[][]{{"Water", "50"}, {"Soda", "60"}, {"Cookies", "10"}, {"Water", "20"},
                            {"Soda", "100"}, {"Water", "30"}, {"Soda", "20"}, null, null, null};

            if (!Arrays.deepEquals(items, originalItems)) {
                System.out.println(
                        "test-GetItemsOccurrences scenario 2. Problem detected: Your GetItemsOccurrences did make "
                                + "changes to the content of the array passed as input.");
                return false;
            }
        }
        return true;
    }

    /**
     * This method checks the correctness of addItem defined in the VendingMachine class.
     *
     * @return true if all cases doing well, otherwise returning false;
     */
    public static boolean testAddItem() {

        { // 1. adding a new item to an empty vending machine whose size is zero
            String items[][] = new String[][]{null, null};
            int itemsCount = 0;
            int expected = 1;
            if (expected != VendingMachine.addItem("Sparking water", "50", items, itemsCount)) {
                return false;
            }
            String[][] originalItems =
                    new String[][]{{"Sparking water", "50"}, null};

            if (!Arrays.deepEquals(items, originalItems)) {
                System.out.println(
                        "test-AddItem scenario 1. Problem detected: Your AddItem did not make "
                                + "changes to the content of the array passed as input.");
                return false;
            }

        }

        { // 2. adding a new item to a non-tempty non-full ending machine
            String items[][] = new String[][]{{"Water", "50"}, {"Soda", "60"}, {"Cookies", "10"}, {"Water", "20"},
                    null, null};
            int itemsCount = 4;
            int expected = 5;
            if (expected != VendingMachine.addItem("Sparking Water", "20", items, itemsCount)) {
                return false;
            }
            String[][] originalItems =
                    new String[][]{{"Water", "50"}, {"Soda", "60"}, {"Cookies", "10"}, {"Water", "20"}, {"Sparking Water", "20"},
                            null};

            if (!Arrays.deepEquals(items, originalItems)) {
                System.out.println(
                        "test-AddItem scenario 2. Problem detected: Your AddItem did not make "
                                + "changes to the content of the array passed as input.");
                return false;
            }
        }
        { // 3.adding a new item to a full vending machine where the provided itemsCount equals the length of the provided items array;
            String[][] items = new String[][]{{"Water", "50"}, {"Soda", "60"}, {"Cookies", "10"}, {"Water", "20"}};
            int itemsCount = 4;
            int expected = 4;
            if (expected != VendingMachine.addItem("Water", "40", items, itemsCount)) {
                return false;
            }
            String[][] originalItems =
                    new String[][]{{"Water", "50"}, {"Soda", "60"}, {"Cookies", "10"}, {"Water", "20"}};
            if (!Arrays.deepEquals(items, originalItems)) {
                System.out.println(
                        "test-AddItem scenario 3. Problem detected: Your AddItem did make "
                                + "changes to the content of the array passed as input.");
                return false;
            }
        }
        return true;
    }

    /**
     * This method checks the correctness of removeNextItem defined in the VendingMachine class.
     *
     * @return true if all cases doing well, otherwise returning false
     */
    public static boolean testRemoveNextItem() {
        { // (1) trying to remove a non-existing item from a vending machine (the vending machine can be empty or not)
            String[][] items =
                    new String[][]{{"Water", "50"}, {"Soda", "60"}, {"Cookies", "10"}, {"Water", "20"},
                            {"Soda", "100"}, {"Water", "30"}, {"Soda", "20"}, null, null, null};
            int itemsCount = 7;
            if (7 != VendingMachine.removeNextItem("Hip-Hop", items, 7)) {
                return false;
            }
            String[][] newItems =
                    new String[][]{{"Water", "50"}, {"Soda", "60"}, {"Cookies", "10"}, {"Water", "20"},
                            {"Soda", "100"}, {"Water", "30"}, {"Soda", "20"}, null, null, null};

            if (!Arrays.deepEquals(items, newItems)) {
                System.out.println(
                        "test-RemoveNextItem scenario 1. Problem detected: Your RemoveNextItem did make "
                                + "changes to the content of the array passed as input.");
                return false;
            }
        }
        {   //(2) the next item to be removed matching the provided description is at index 0 of the array
            String[][] items =
                    new String[][]{{"Water", "50"}, {"Soda", "60"}, {"Cookies", "10"}, {"Water", "20"},
                            {"Soda", "100"}, {"Water", "30"}, {"Soda", "20"}, null, null, null};
            int itemsCount = 7;
            if (6 != VendingMachine.removeNextItem("Water", items, itemsCount)) {
                return false;
            }

            String[][] newItems =
                    new String[][]{{"Water", "50"}, {"Soda", "60"}, {"Cookies", "10"},
                            {"Soda", "100"}, {"Water", "30"}, {"Soda", "20"}, null, null, null, null};
            if (!Arrays.deepEquals(items, newItems)) {
                System.out.println(
                        "test-RemoveNextItem scenario 2. Problem detected: Your RemoveNextItem did not make "
                                + "changes to the content of the array passed as input.");
                return false;
            }
        }
        {   // (3) the next item to be removed is at index itemsCount of the array (at the end of the array)
            String[][] items =
                    new String[][]{{"Water", "50"}, {"Soda", "60"}, {"Cookies", "10"}, {"Water", "20"},
                            {"Soda", "100"}, {"Water", "30"}, {"Soda", "20"}, null, null, null};
            int itemsCount = 7;
            if (6 != VendingMachine.removeNextItem("Soda", items, itemsCount)) {
                return false;
            }

            String[][] newItems =
                    new String[][]{{"Water", "50"}, {"Soda", "60"}, {"Cookies", "10"}, {"Water", "20"},
                            {"Soda", "100"}, {"Water", "30"}, null, null, null, null};
            if (!Arrays.deepEquals(items, newItems)) {
                System.out.println(
                        "test-RemoveNextItem scenario 3. Problem detected: Your RemoveNextItem did not make "
                                + "changes to the content of the array passed as input.");
                return false;
            }
        }
        {   // (4) the next item to be removed is at a middle index of the provided items array
            String[][] items =
                    new String[][]{{"Water", "50"}, {"Soda", "60"}, {"Cookies", "10"}, {"Water", "20"},
                            {"Soda", "100"}, {"Water", "30"}, null, null, null};
            int itemsCount = 6;
            if (5 != VendingMachine.removeNextItem("Cookies", items, itemsCount)) {
                return false;
            }

            String[][] newItems =
                    new String[][]{{"Water", "50"}, {"Soda", "60"}, {"Water", "20"},
                            {"Soda", "100"}, {"Water", "30"}, null, null, null, null};
            if (!Arrays.deepEquals(items, newItems)) {
                System.out.println(
                        "test-RemoveNextItem scenario 4. Problem detected: Your RemoveNextItem did not make "
                                + "changes to the content of the array passed as input.");
                return false;
            }
        }
        return true;
    }

    /**
     * This method checks the correctness of getItemsSummary defined in the VendingMachine class.
     *
     * @return true if all cases doing well, otherwise return false
     */
    public static boolean testGetItemsSummary() {
        {   //(1) the vending machine is empty
            String[][] items =
                    new String[5][];
            int itemsCount = 0;
            String expected = "";
            if (!expected.equals(VendingMachine.getItemsSummary(items, itemsCount))) {
                return false;
            }

        }

        {   //(2) the vending machine contains non duplicate items (no multiple items with the same description)
            String[][] items =
                    new String[][]{{"Can", "50"}, {"Water", "20"}, {"Chip", "30"}, {"Soda", "2"}};
            int itemsCount = 4;
            String expected = "\n" +
                    "Can (1)\n" +
                    "Water (1)\n" +
                    "Chip (1)\n" +
                    "Soda (1)";
            if (!expected.equals(VendingMachine.getItemsSummary(items, itemsCount))) {
                return false;
            }

        }

        {   //(3) the vending machine contains multiple items with the same description at various index locations.
            String[][] items =
                    new String[][]{{"Water", "50"}, {"Water", "60"}, {"Can", "10"}, {"Water", "20"},
                            {"Water", "100"}, {"Chip", "30"}, {"Chip", "2"}, {"Soda", "2"}, null, null};
            int itemsCount = 8;
            String expected = "\n" +
                    "Water (4)\n" +
                    "Can (1)\n" +
                    "Chip (2)\n" +
                    "Soda (1)";
            if (!expected.equals(VendingMachine.getItemsSummary(items, itemsCount))) {
                return false;
            }
        }
        return true; // default return statement to let this incomplete code compiles with no errors.
    }

    /**
     * This method returns false if any of the tester methods defined in this class fails, and true
     * if no bug detected.
     *
     * @return
     */
    public static boolean runAllTests() {
        if (testAddItem() != true || testContainsItem() != true || testRemoveNextItem() != true || testGetIndexNextItem() != true
                || testGetItemsSummary() != true || testGetItemsOccurrences() != true || testGetItemAtIndex() != true) {
            return false;
        }
        return true;
    }

    /**
     * This main method to call the tester methods defined in this class
     *
     * @param args
     */
    public static void main(String[] args) {
        System.out.println("testGetIndexNextItem(): " + testGetIndexNextItem());
        System.out.println("runAllTests(): " + runAllTests());
    }

}
