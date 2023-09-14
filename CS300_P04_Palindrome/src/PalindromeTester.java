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
 * This class is a tester method to test both valid and invalid input when calling
 * the method within Palindrome class
 *
 * @author Jie Wang
 */
public class PalindromeTester {
    /**
     * This method is a tester method of Mirror A method in Palindrome class
     *
     * @return true if there is no unhandled exception or the expected output
     * equal to the string returned from method Mirror A and vice versa.
     */
    public static boolean testMirrorA() {

        {   // Test of invalid value of char ?
            char start = '?';
            try {
                Palindrome.mirrorA(start);
            } catch (IllegalArgumentException e) {
                if (e.getMessage() == null || e.getMessage().length() == 0) {
                    return false;
                }
            }

        }
        {   // Test of valid value of char E
            try {
                char start = 'E';
                String expected = "E D C B A B C D E";
                if (!expected.equals(Palindrome.mirrorA(start))) {
                    return false;
                }
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
                return false;
            }
        }

        {   // Test of valid value of char A
            try {
                char start = 'A';
                String expected = "A";
                if (!expected.equals(Palindrome.mirrorA(start))) {
                    return false;
                }
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
                return false;
            }
        }
        {   // Test of valid value of char B
            try {
                char start = 'B';
                String expected = "B A B";
                if (!expected.equals(Palindrome.mirrorA(start))) {
                    return false;
                }
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
                return false;
            }
        }

        return true;
    }

    /**
     * This method is a tester method of Mirror A with step method in Palindrome class
     *
     * @return true if there is no unhandled exception or the expected output
     * equal to the string returned from method Mirror A with step, and vice versa.
     */
    public static boolean testMirrorAStep() {

        {
            // Test of valid value of char 'E' and step 3
            try {
                int step = 3;
                char start = 'E';
                String expected = "E B B E";
                if (!expected.equals(Palindrome.mirrorA(start, step))) {
                    return false;
                }
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
                return false;
            }
        }

        {   // Test of valid value of step 1 and char 'E'
            try {
                int step = 1;
                char start = 'E';
                String expected = "E D C B A B C D E";
                if (!expected.equals(Palindrome.mirrorA(start, step))) {
                    return false;
                }
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
                return false;
            }

        }

        {   // Test of valid value of step 2 and char 'E'
            try {
                int step = 2;
                char start = 'E';
                String expected = "E C A C E";
                if (!expected.equals(Palindrome.mirrorA(start, step))) {
                    return false;
                }
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
                return false;
            }
        }
        {   // Test of invalid value of step 0 and char 'D'
            int step = 0;
            char start = 'D';
            try {
                Palindrome.mirrorA(start, step);
            } catch (IllegalArgumentException e) {
                if (e.getMessage() == null || e.getMessage().length() == 0) {
                    return false;
                }

            }
        }

        {   // Test of invalid value of char '?' and step 1
            int step = 1;
            char start = '?';
            try {
                Palindrome.mirrorA(start, step);
            } catch (IllegalArgumentException e) {
                if (e.getMessage() == null || e.getMessage().length() == 0) {
                    return false;
                }

            }
        }


        return true;
    }

    /**
     * This method is a tester method of Mirror Z method in Palindrome class
     *
     * @return true if there is no unhandled exception or the expected output
     * equal to the string returned from method Mirror Z
     */
    public static boolean testMirrorZ() {

        {   // Test of valid char 'Z'
            try {
                char start = 'Z';
                String expected = "Z";
                if (!expected.equals(Palindrome.mirrorZ(start))) {
                    return false;
                }
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
                return false;
            }

        }
        {   // Test of valid char 'V'
            try {
                char start = 'V';
                String expected = "V W X Y Z Y X W V";
                if (!expected.equals(Palindrome.mirrorZ(start))) {
                    return false;
                }
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
                return false;
            }
        }
        {   // Test of valid char 'A'
            try {
                char start = 'A';
                String expected = "A B C D E F G H I J K L M N O P Q R S T U V W X Y Z Y X W V " +
                        "U T S R Q P O N M L K J I H G F E D C B A";
                if (!expected.equals(Palindrome.mirrorZ(start))) {
                    return false;
                }

            } catch (IllegalArgumentException e) {
                e.printStackTrace();
                return false;
            }
        }
        {   // Test of invalid char '?'
            char start = '?';
            try {
                Palindrome.mirrorZ(start);
            } catch (IllegalArgumentException e) {
                if (e.getMessage() == null || e.getMessage().length() == 0) {
                    return false;
                }
            }

        }
        {   // Test of valid char 'V'
            try {
                char start = 'V';
                String expected = "V W X Y Z Y X W V";
                if (!expected.equals(Palindrome.mirrorZ(start))) {
                    return false;
                }
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
                return false;
            }

        }
        return true;
    }

    /**
     * This method is a tester method of Mirror Z with step method in Palindrome class
     *
     * @return true if there is no unhandled exception or the expected output
     * equal to the string returned from method Mirror Z with step
     */
    public static boolean testMirrorZStep() {

        {   // Test of valid char 'Z' and step 1
            try {
                char start = 'Z';
                int step = 1;
                String expected = "Z";
                if (!expected.equals(Palindrome.mirrorZ(start, step))) {
                    return false;
                }
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
                return false;
            }
        }
        {   // Test of valid char 'V' and step 2
            try {
                char start = 'V';
                int step = 2;
                String expected = "V X Z X V";
                if (!expected.equals(Palindrome.mirrorZ(start, step))) {
                    return false;
                }
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
                return false;
            }

        }
        {   // Test of invalid char '%' and valid step 3
            char start = '%';
            int step = 3;
            try {
                Palindrome.mirrorZ(start, step);
            } catch (IllegalArgumentException e) {
                if (e.getMessage() == null || e.getMessage().length() == 0) {
                    return false;
                }
            }
        }
        {   // Test of invalid char '&' and invalid step -9
            char start = '&';
            int step = -9;
            try {
                Palindrome.mirrorZ(start, step);
            } catch (IllegalArgumentException e) {
                if (e.getMessage() == null || e.getMessage().length() == 0) {
                    return false;
                }
            }
        }
        {   // Test of valid char 'V' and step 3
            try {
                char start = 'V';
                int step = 3;
                String expected = "V Y Y V";
                if (!expected.equals(Palindrome.mirrorZ(start, step))) {
                    return false;
                }
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
                return false;
            }

        }
        return true;
    }

    /**
     * This method test all of these four tester method above
     *
     * @return true if all these methods return true, and vice versa
     */
    public static boolean runAllTests() {
        if (testMirrorA() == true && testMirrorAStep() == true && testMirrorZ() == true
                && testMirrorZStep() == true) {
            return true;
        }
        return false;
    }

    /**
     * This main method will print the output of run all test method to the console
     */
    public static void main(String[] args) {
        System.out.println(runAllTests());
    }

}
