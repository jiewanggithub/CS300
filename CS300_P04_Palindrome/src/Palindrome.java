/////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title: Palindrome
// Course: CS 300 Summer 2022
//
// Author: (Jie Wang)
// Email: (jwang2585@wisc.edu email address)
// Lecturer: (Michelle Jensen)
///////////////////////// ALWAYS CREDIT OUTSIDE HELP //////////////////////////

/**
 * This class includes several methods to create a simple alphabet with a specific step and a
 * specific char letter. The input letter should only being capital letter A-Z. Otherwise, there
 * will be IllegalArgumentException be thrown. Also, If the step size is a non-positive number,
 * exception throws as well.
 *
 * @author Jie Wang
 */
public class Palindrome {
    /**
     * This method will recursively create a simple alphabet pattern, starting at the provided
     * character, moving backward to the beginning of the alphabet, and then forward again to the
     * provided letter,separating each letter with a space.This method is only valid for capital
     * letter input; if anything other than a capital letter is provided as an argument, throw an
     * IllegalArgumentException with a descriptive error message.
     *
     * @param start the input letter
     * @return the output alphabet pattern
     * @throws IllegalArgumentException if the input is invalid
     */
    public static String mirrorA(char start) throws IllegalArgumentException {
        // check the validness of char letter
        if (start < 65 || start > 90) {
            throw new IllegalArgumentException("This method is only valid for capital letter input" +
                    "between A to Z");
        }
        // if the char letter is A, we return string "A"
        else if (start == 'A') {
            return Character.toString(start);
        }
        // recursive case towards the base case
        else {
            return start + " " + mirrorA((char) (start - 1)) + " " + start;
        }
    }

    /**
     * This method recursively create an alphabet pattern, starting at the provided character, and
     * moving back and forth to the beginning of the alphabet by steps of size step. As before, the
     * method is only valid for capital letter input and strictly positive (not zero or negative)
     * step sizes. For invalid input, throw an IllegalArgumentException with a descriptive error
     * message.
     *
     * @param start input letter
     * @param step  input step size
     * @return alphabet pattern
     * @throws IllegalArgumentException if the input is invalid
     */
    public static String mirrorA(char start, int step) throws IllegalArgumentException {
        // Check the validness of char and step
        if (start < 65 || start > 90 || step < 1) {
            throw new IllegalArgumentException("This method is only valid for capital letter input" +
                    "between A to Z");
        }
        // if the step is 1 we call the mirrorA method above
        else if (step == 1) {
            return mirrorA(start);
        }
        // if the start char is 'A' then we just return the string "A"
        else if (start == 'A') {
            return Character.toString(start);
        }
        // if the alphabet is not enough to support going one more step
        else if ((start - 'A') < step) {
            return Character.toString(start) + " " + Character.toString(start);
        }
        // recursive case towards to the base case
        else {
            return start + " " + mirrorA((char) (start - step), step) + " " + start;
        }
    }

    /**
     * This method Recursively create a simple alphabet pattern, starting the provided character, and
     * moving forward to the end of the alphabet, and then backward again to the provided letter,
     * separating each letter with a space.This method is only valid for capital letter input; if
     * anything other than a capital letter is provided as an argument, throw an
     * IllegalArgumentException with a descriptive error message.
     *
     * @param start input letter
     * @return alphabet pattern
     * @throws IllegalArgumentException if the input is invalid
     */
    public static String mirrorZ(char start) throws IllegalArgumentException {
        // check the validness of the char
        if (start < 65 || start > 90) {
            throw new IllegalArgumentException("This method is only valid for capital letter input" +
                    "between A to Z");
        }
        // if the char is 'Z', then return string "Z";
        else if (start == 'Z') {
            return Character.toString(start);
        } else {
            return start + " " + mirrorZ((char) (start + 1)) + " " + start;
        }
    }

    /**
     * Recursively create an alphabet pattern, starting at the provided character, and moving
     * forward and back to the end of the alphabet by steps of size step.As before, the method is
     * only valid for capital letter input and strictly positive(not zero or negative) step sizes.
     * For invalid input, throw an IllegalArgumentException with a descriptive error message.
     *
     * @param start input letter
     * @param step  step size
     * @return alphabet pattern
     * @throws IllegalArgumentException if the input is invalid
     */
    public static String mirrorZ(char start, int step) throws IllegalArgumentException {
        // check the validness of the char
        if (start < 65 || start > 90 || step < 1) {
            throw new IllegalArgumentException("This method is only valid for capital letter input" +
                    "between A to Z");
        }
        // if the step is 1 we call the mirrorZ method above
        else if (step == 1) {
            return mirrorZ(start);
        }
        // if the start char is 'Z' then we just return the string "Z"
        else if (start == 'Z') {
            return Character.toString(start);
        }
        // if the alphabet is not enough to support going one more step
        else if (('Z' - start) < step) {
            return Character.toString(start) + " " + Character.toString(start);
        }
        // recursive case towards to the base case
        else {
            return start + " " + mirrorZ((char) (start + step), step) + " " + start;
        }
    }
}

