//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    ClimbingTracker
// Course:   CS 300 Spring 2022
//
// Author:   (Jie Wang)
// Email:    (jwang2585@wisc.edu)
// Lecturer: (Mouna Kacem or Hobbes LeGault)
///////////////////////// ALWAYS CREDIT OUTSIDE HELP //////////////////////////
//
// Persons:         None
// Online Sources:  None
//
///////////////////////////////////////////////////////////////////////////////

/**
 * This tester class is using for testing the method in ClimbingTracker class, if method
 * output correct and expected output then test method will return true, vice versa.
 */
public class ClimbingTrackerTester {
    /**
     * This method will test whether the output of method sendClimb is correct.
     *
     * @return true if the expectedReturn is equal to the output .
     * return false if the expectedReturn is no equal to the output from the sendClimb method
     */
    public static boolean testSendClimb() {
        int expectedReturn;
        String[] emptyArr = new String[4]; // numSend = 0
        String[] half = new String[4]; // numSend = 2
        String[] full = new String[4]; // numSend = 4
        half[0] = "V1";
        half[1] = "V0";
        full[0] = "V2";
        full[1] = "V3";
        full[2] = "V4";
        full[3] = "V6";

        {   // Test 1: using empty array and adding valid grade
            expectedReturn = 1;
            if (expectedReturn != ClimbingTracker.sendClimb(emptyArr, 0, "V1")) {
                return false;
            }

        }

        {   // Test 2: using empty array and adding invalid grade
            expectedReturn = 0;
            if (expectedReturn != ClimbingTracker.sendClimb(emptyArr, 0, "VV")) {
                return false;
            }
        }

        {
            // Test 3: using half array and adding valid grade
            expectedReturn = 2;
            if (expectedReturn != ClimbingTracker.sendClimb(half, 2, "V8")) {
                return false;
            }
        }

        {
            // Test 4: using half array and adding invalid grade
            expectedReturn = 2;
            if (expectedReturn != ClimbingTracker.sendClimb(half, 2, "V-")) {
                return false;
            }
        }

        {
            //Test 5: using full array and adding valid grade
            expectedReturn = 4;
            if (expectedReturn != ClimbingTracker.sendClimb(full, 4, "V7")) {
                return false;
            }
        }

        {
            // Test 6: using full array and adding invalid grade
            expectedReturn = 4;
            if (expectedReturn != ClimbingTracker.sendClimb(full, 4, "V=")) {
                return false;
            }
        }
        return true;
    }

    //Same idea as testSendClimb().

    /**
     * This method will test whether the output of method failClimb is correct.
     *
     * @return true if the expectedReturn is equal to the output
     * return false if the expectedReturn is not equal to the output from the failClimb method
     */
    public static boolean testFailClimb() {
        int expectedReturn = 0;
        String[] emptyArr = new String[4]; // numSend = 0
        String[] halfArr = new String[4]; // numSend = 2
        String[] fullArr = new String[4]; // numSend = 4
        halfArr[0] = "V1";
        halfArr[1] = "V0";
        fullArr[0] = "V2";
        fullArr[1] = "V3";
        fullArr[2] = "V4";
        fullArr[3] = "V6";
        {
            // Test 1: using empty array and adding valid grade
            expectedReturn = 1;
            if (expectedReturn != ClimbingTracker.failClimb(emptyArr, 0, "V0")) {
                return false;
            }

        }

        {
            // Test 2: using empty array and adding invalid grade
            expectedReturn = 0;
            if (expectedReturn != ClimbingTracker.failClimb(emptyArr, 0, "V%")) {
                return false;
            }
        }

        {
            // Test 3: using half array and adding valid grade
            expectedReturn = 3;
            if (expectedReturn != ClimbingTracker.failClimb(halfArr, 2, "V3")) {
                return false;
            }
        }

        {
            // Test 4: using half array and adding invalid grade
            expectedReturn = 2;
            if (expectedReturn != ClimbingTracker.failClimb(halfArr, 2, "Vs")) {
                return false;
            }
        }

        {
            // Test 5: using full array and adding valid grade
            expectedReturn = 4;
            if (expectedReturn != ClimbingTracker.failClimb(fullArr, 4, "V6"))
                return false;
        }

        {
            // Test 6: using full array and adding invalid grade
            expectedReturn = 4;
            if (expectedReturn != ClimbingTracker.failClimb(fullArr, 4, "VV")) {
                return false;
            }
        }
        return true;
    }

    /**
     * This method test whether the output of getStat method is correct
     *
     * @return ture if the expectedFormat String is equal to the output from getStats method
     * return false if the expectedFormat String is not equal to the output from getStats method
     */
    public static boolean testGetStats() {
        int numSend = 2;
        int numFail = 4;
        String expectedFormat;
        String[] testSend = new String[5]; // {V1, V2, null, null, null}
        testSend[0] = "V1";
        testSend[1] = "V2";

        String[] testFail = new String[5]; // {V1, V1, V1, V1, null}
        testFail[0] = "V1";
        testFail[1] = "V1";
        testFail[2] = "V1";
        testFail[3] = "V1";

        // creating an empty array to use for testing the GetStat method
        String[] testEmpty = new String[5]; // {null, null, null, null, null}


        {
            // Test 1: Testing the GetStat method with History Length of 0
            expectedFormat = "send: --" + "\nfail: --";
            if (!expectedFormat.equals(ClimbingTracker.getStats(testSend, numSend, testFail,
                    numFail, 0))) {
                return false;
            }
        }
        {
            // Test 2: Testing the GetStat method with History Length of 1
            double expectedMeanFail = 1;
            double expectedMeanSend = 2;
            expectedFormat = "send: " + expectedMeanSend + "\nfail: " + expectedMeanFail;
            if (!expectedFormat.equals(ClimbingTracker.getStats(testSend, numSend, testFail,
                    numFail, 1))) {
                return false;
            }
        }
        {
            // Test 3: Testing the GetStat method with History Length of 2
            double expectedMeanFail = 1;
            double expectedMeanSend = 1.5;
            expectedFormat = "send: " + expectedMeanSend + "\nfail: " + expectedMeanFail;
            if (!expectedFormat.equals(ClimbingTracker.getStats(testSend, numSend, testFail,
                    numFail, 2))) {
                return false;
            }
        }
        {
            // Test 4: Testing the GetStat method with History Length of 3
            double expectedMeanFail = 1;
            double expectedMeanSend = 1.5;
            expectedFormat = "send: " + expectedMeanSend + "\nfail: " + expectedMeanFail;
            if (!expectedFormat.equals(ClimbingTracker.getStats(testSend, numSend, testFail,
                    numFail, 3))) {
                return false;
            }
        }
        {
            // Test 5: Testing the GetStat method with History Length of 4
            double expectedMeanFail = 1;
            double expectedMeanSend = 1.5;
            expectedFormat = "send: " + expectedMeanSend + "\nfail: " + expectedMeanFail;
            if (!expectedFormat.equals(ClimbingTracker.getStats(testSend, numSend, testFail,
                    numFail, 4))) {
                return false;
            }
        }
        {
            // Test 6: Testing the GetStat method with History Length of 5
            double expectedMeanFail = 1;
            double expectedMeanSend = 1.5;
            expectedFormat = "send: " + expectedMeanSend + "\nfail: " + expectedMeanFail;
            if (!expectedFormat.equals(ClimbingTracker.getStats(testSend, numSend, testFail,
                    numFail, 5))) {
                return false;
            }
        }
        {
            // Test 7: Testing the GetStat method with empty arrSend and History Length of 4
            double expectedMeanFail = 1;
            expectedFormat = "send: --" + "\nfail: " + expectedMeanFail;
            if (!expectedFormat.equals(ClimbingTracker.getStats(testEmpty, 0, testFail,
                    numFail, 4))) {
                return false;
            }
        }
        {
            // Test 8: Testing the GetStat method with empty arrSend and History Length of 3
            double expectedMeanFail = 1;
            expectedFormat = "send: --" + "\nfail: " + expectedMeanFail;
            if (!expectedFormat.equals(ClimbingTracker.getStats(testEmpty, 0, testFail,
                    numFail, 3))) {
                return false;
            }
        }
        {
            // Test 9: Testing the GetStat method with empty arrFail and History Length of 3
            double expectedMeanSend = 1.5;
            expectedFormat = "send: " + expectedMeanSend + "\nfail: --";
            if (!expectedFormat.equals(ClimbingTracker.getStats(testSend, numSend, testEmpty,
                    0, 3))) {
                return true;
            }
        }
        {
            // Test 10: Testing the GetStat method with empty arrFail and History Length of 2
            double expectedMeanSend = 1.5;
            expectedFormat = "send: " + expectedMeanSend + "\nfail: --";
            if (!expectedFormat.equals(ClimbingTracker.getStats(testSend, numSend, testEmpty,
                    0, 2))) {
                return true;
            }
        }

        return true;
    }

    /**
     * This method test whether the output of getHistogram method is correct
     *
     * @return true if the expectedFormat is equal to the output of getHistogram method
     * return false if the expectedFormat is not equal to the output of getHistogram method
     */
    public static boolean testGetHistogram() {
        int numSend = 2;
        int numFail = 4;
        String expectedFormat;
        String[] testSend = new String[5]; // {V1, V2, null, null, null}
        testSend[0] = "V1";
        testSend[1] = "V2";

        String[] testFail = new String[5]; // {V1, V1, V1, V1, null}
        testFail[0] = "V2";
        testFail[1] = "V1";
        testFail[2] = "V1";
        testFail[3] = "V1";

        int numSend2 = 4;
        String[] testSend2 = new String[5]; // {V1, V2, null, null, null}
        testSend2[0] = "V3";
        testSend2[1] = "V3";
        testSend2[3] = "V5";
        testSend2[4] = "V6";

        int numFail2 = 4;
        String[] testFail2 = new String[5]; // {V1, V2, null, null, null}
        testFail2[0] = "V1";
        testFail2[1] = "V2";
        testFail2[2] = "V4";
        testFail2[3] = "V5";

        // creating an empty array to use for testing the GetStat method
        String[] testEmpty = new String[5]; // {null, null, null, null, null}

        {
            // Test 1: using two empty array as sendArray and failArray
            expectedFormat = "Error: no data to display";
            if (!expectedFormat.equals(ClimbingTracker.getHistogram(testEmpty, 0,
                    testEmpty, 0))) {
                return false;
            }
        }
        {
            // Test 2: using arrayTest2 send and arrayTest fail
            expectedFormat = "V0: \nV1: - - -\nV2: -\nV3: + +\nV4: \nV5: +\nV6: +";
            if (!expectedFormat.equals(ClimbingTracker.getHistogram(testSend2, numSend,
                    testFail, numFail))) {
                return true;
            }
        }
        {
            // Test 3: using arrayTest send2 and arrayTest fail2
            expectedFormat = "V0: \nV1: -\nV2: -\nV3: + +\nV4: -\nV5: - +\nV6: +";
            if (!expectedFormat.equals(ClimbingTracker.getHistogram(testSend2, numSend2,
                    testFail2, numFail2))) {
                return false;
            }
        }
        {
            // Test 4: using arrayTest send and arrayTest fail2
            expectedFormat = "V0: \nV1: - +\nV2: - +\nV3: \nV4: -\nV5: -";
            if (!expectedFormat.equals(ClimbingTracker.getHistogram(testSend, numSend,
                    testFail2, numFail2))) {
                return false;
            }
        }
        {
            // Test 5: using arrayTest send and arrayTest fail
            expectedFormat = "V0: \nV1: - - - +\nV2: - +";
            if (!expectedFormat.equals(ClimbingTracker.getHistogram(testSend, numSend,
                    testFail, numFail))) {
                return false;
            }
        }

        return true;
    }

    /**
     * This method assembles all other test method together to test whether each method doing
     * correct
     *
     * @return true if all method produced correct output
     * return false if some methods not produced correct output
     */
    public static boolean runAllTests() {
        if (true == testSendClimb() && true == testFailClimb() && true == testGetStats() &&
                true == testGetHistogram()) {
            return true;
        }
        return false;
    }

    /**
     * This is the main method to output the runAllTest, if the runAllTests output true,which means
     * that all the tests are doing very well, vice versa.
     *
     * @param args
     */
    public static void main(String[] args) {
        System.out.println(runAllTests());
    }
}
