//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    P09
// Course:   CS 300 Fall 2022
//
// Author:   Shuyi Li
// Email:    sli857@wisc.edu
// Lecturer: Mouna Kacem
//
////////////////////// PAIR PROGRAMMERS COMPLETE THIS SECTION ///////////////////
////
//// Partner Name:    Xuexuan Wang
//// Partner Email:   xwang2568@wisc.edu
//// Partner Lecturer's Name: Mouna Kacem
////
//// VERIFY THE FOLLOWING BY PLACING AN X NEXT TO EACH TRUE STATEMENT:
////   __x_ Write-up states that pair programming is allowed for this assignment.
////   __x_ We have both read and understand the course Pair Programming Policy.
////   __x_ We have registered our team prior to the team registration deadline.
////
///////////////////////// ALWAYS CREDIT OUTSIDE HELP //////////////////////////
//
// Persons:         none
// Online Sources:  none
//
///////////////////////////////////////////////////////////////////////////////


/**
 * This class models the Chugimon data type.
 */
public class Chugimon implements Comparable<Chugimon> {
    private final int FIRST_ID; //The first ID of the Chugimon
    private final int SECOND_ID; //The second ID of the Chugimon
    private final double HEIGHT; //the height of the Chugimon in meters
    private final double WEIGHT; //The weight of the Chugimon in kilograms
    public static final int MAX_ID = 151; // The maximum ID number
    public static final int MIN_ID = 1; //The minimum ID number
    private final String NAME; //The name of the Chugimon
    private final ChugiType PRIMARY_TYPE; //The primary type of the Chugimon; cannot be null;
    // cannot be the same as the secondary type
    private final ChugiType SECONDARY_TYPE; //The secondary type of the Chugimon; may be null;

    // cannot be the same as the primary type
    public Chugimon(int firstID, int secondID) {
        if (firstID < ChugidexUtility.MIN_CHUGI_ID || firstID > ChugidexUtility.MAX_CHUGI_ID
            || secondID < ChugidexUtility.MIN_CHUGI_ID || secondID > ChugidexUtility.MAX_CHUGI_ID
            || firstID == secondID) {
            throw new IllegalArgumentException(
                "the first and second ID are out of bounds or " + "equal to each other");
        } else {
            FIRST_ID = firstID;
            SECOND_ID = secondID;
            NAME = ChugidexUtility.getChugimonName(FIRST_ID, SECOND_ID);
            WEIGHT = ChugidexUtility.getChugimonWeight(FIRST_ID, SECOND_ID);
            HEIGHT = ChugidexUtility.getChugimonHeight(FIRST_ID, SECOND_ID);
            ChugiType[] types = ChugidexUtility.getChugimonTypes(FIRST_ID, SECOND_ID);
            PRIMARY_TYPE = types[0];
            SECONDARY_TYPE = types[1];
        }
    }


    /**
     * Gets the name of this Chugimon
     *
     * @return the name of the Chugimon
     */
    public String getName() {
        return NAME;
    }

    /**
     * Gets the first ID of this Chugimon
     *
     * @return the first ID of the Chugimon
     */
    public int getFirstID() {
        return FIRST_ID;
    }

    /**
     * Gets the second ID of thid Chugimon
     *
     * @return the second ID of the Chugimon
     */
    public int getSecondID() {
        return SECOND_ID;
    }

    /**
     * Gets the primary type of this Chugimon
     *
     * @return the primary type of the Chugimon
     */
    public ChugiType getPrimaryType() {
        return PRIMARY_TYPE;
    }

    /**
     * Gets the secondary type of this Chugimon
     *
     * @return the secondary type of the Chugimon
     */
    public ChugiType getSecondaryType() {
        return SECONDARY_TYPE;
    }

    /**
     * Gets the height of this Chugimon
     *
     * @return
     */
    public double getHeight() {
        return HEIGHT;
    }

    /**
     * Gets the weight of the Chugimon
     *
     * @return the weight of the Chugimon.
     */
    public double getWeight() {
        return WEIGHT;
    }

    /**
     * Determines the ordering of Chugimon. Chugimon are ordered by: 1) name (alphabetical) 2) the
     * first ID (if name is equal). The one with the smaller first ID is less than the other. 3) the
     * second ID (if name and first ID are equal). The one with the smaller second ID is less than
     * the other. A Chugimon with identical #1-3 are considered equal.
     *
     * @param o
     * @return a negative int if this Chugimon is less than other, a positive int if this Chugimon
     * is greater than other, or 0 if this and the other Chugimon are equal
     */
    @Override public int compareTo(Chugimon o) {
        if (!NAME.equals(o.getName())) {
            return NAME.compareTo(o.getName());
        } else if (FIRST_ID != o.getFirstID()) {
            return FIRST_ID - o.getFirstID();
        } else if (SECOND_ID != o.getSecondID()) {
            return SECOND_ID - o.getSecondID();
        } else {
            return 0;
        }
    }

    /**
     * A Chugimon's String representation is its name followed by "#FIRST_ID.SECOND_ID" -- Example:
     * "Zapchu#145.25"
     *
     * @return a String representation of this Chugimon
     */
    @Override public String toString() {
        return getName() + "#" + FIRST_ID + "." + SECOND_ID;
    }

    public boolean equals(Object other) {
        if (other instanceof Chugimon) {
            return compareTo((Chugimon) other) == 0;
        } else {
            return false;
        }
    }

}
