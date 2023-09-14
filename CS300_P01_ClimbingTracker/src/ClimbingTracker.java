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
 * This ClimbingTracker Class uses for to record the tracking process !
 */
public class ClimbingTracker {
    /**
     * This method adds a valid grade to end of the Array of Successful Climbs if there
     * is additional room to add the new grade and the new grade is valid.
     *
     * @param send    is the array to be added with valid grade at the end of the send array
     *                if there is enough room to add it
     * @param numSend is the number of grades in this oversize array (send)
     * @param grade   is the new grade tried to add to end of the Array named send
     * @return the number of grade in the array after verifying the validness of the new grade and
     * whether there is enough room to add the new grade. if there is no enough room or new grade
     * is an invalid grade, then return the original number of grade in this array
     */
    public static int sendClimb(String[] send, int numSend, String grade) {
        // if there is no room left
        if (send.length <= numSend) {
            return numSend;
        }

        // if the grade is valid
        if (grade != null && grade.length() == 2 && grade.charAt(0) == 'V' &&
                (grade.charAt(1) - '0' >= 0 && grade.charAt(1) - '0' <= 7)) {
            send[numSend] = grade;
            return numSend + 1;
        }
        // if the grade is invalid
        return numSend;
    }

    /**
     * This method is kind same as the method sendClimb.This method adds a valid grade to end of the
     * array of Successful Climbs if there is additional room to add the new grade and the new grade
     * is valid.
     *
     * @param fail    is the array to be added with valid grade at the end of the array named fail
     *                *             if there is enough room to add it
     * @param numFail is the number of grades in this oversize array (send)
     * @param grade
     * @return is the new grade tried to add to end of the Array named fail
     * * @return the number of grade in the array after verifying the validness of the new grade and
     * * whether there is enough room to add the new grade. if there is no enough room or new grade
     * * is an invalid grade, then return the original number of grade in this array
     */
    public static int failClimb(String[] fail, int numFail, String grade) {
        if (fail.length > numFail && grade.charAt(0) == 'V' &&
                (grade.charAt(1) - '0' >= 0 && grade.charAt(1) - '0' <= 7)) {
            fail[numFail] = grade;
            return numFail + 1;
        }

        return numFail;
    }

    /**
     * This method is using to create a new string to contain the average mean climb grade either
     * in send array and fail array;
     *
     * @param send          is the array containing completely sent grades
     * @param numSend       is hte number of grades within the send array
     * @param fail          is the array containing grade failed to send
     * @param numFail       is the number of grades within the fail array
     * @param historyLength is the most recently history of length in each array
     * @return a formatted string containing the average (mean) grade over each array. If there
     * is no grades in either array, the method will return --.
     */
    public static String getStats(String[] send, int numSend, String[] fail,
                                  int numFail, int historyLength) {

        String gradeFormattedSend = null;
        String gradeFormattedFail = null;
        double failSum = 0, sendSum = 0; // store the sum of recent records
        double sendMean = 0;
        // Dealing with historyLength is non-positive
        if (historyLength <= 0) {
            return "send: --" + "\nfail: --";
        }
        // Dealing with Send Array is empty
        if (numSend == 0) {
            gradeFormattedSend = new String("send: --\n");
        }
        // Dealing with numSend is smaller than historyLength

        else if (numSend < historyLength) {
            int difference = historyLength - numSend;
            for (int i = numSend + difference - 1; i >= numSend - historyLength && i >= 0; i--) {
                if (send[i] != null) {
                    sendSum += send[i].charAt(1) - '0';
                    sendMean = sendSum / numSend;
                } else
                    sendSum = sendSum;
                gradeFormattedSend = new String("send: " + sendMean + "\n");
            }
            // Dealing with numSend is greater than or equal to historyLength
        } else {
            for (int i = numSend - 1; i >= numSend - historyLength && i >= 0; i--) {
                if (send[i] != null) {
                    sendSum += send[i].charAt(1) - '0';
                    sendMean = sendSum / historyLength;
                } else
                    sendSum = sendSum;
                gradeFormattedSend = new String("send: " + sendMean + "\n");
            }
        }
        double failMean = 0;
        if (numFail == 0) {
            gradeFormattedFail = new String("fail: --");
        } else if (numFail < historyLength) {
            int difference = historyLength - numFail;
            for (int i = numFail + difference - 1; i >= numFail - historyLength && i >= 0; i--) {
                if (fail[i] != null) {
                    failSum += fail[i].charAt(1) - '0';
                    failMean = failSum / numFail;
                } else
                    failSum = failSum;
                gradeFormattedFail = new String("fail: " + failMean);
            }


        } else {
            for (int i = numFail - 1; i >= numFail - historyLength && i >= 0; i--) {
                if (fail[i] != null) {
                    failSum += fail[i].charAt(1) - '0';
                    failMean = failSum / historyLength;
                } else
                    failSum = failSum;
            }
            gradeFormattedFail = new String("fail: " + failMean);
        }
        String gradeFormatted = gradeFormattedSend + gradeFormattedFail;
        return gradeFormatted;
    }

    /**
     * This method can help us to get a histogram that shows how many same grade in both send and
     * fail array. The grade within send array will be marked as +, and the grade within fail array
     * will be marked as -.
     *
     * @param send    is the array that contains completely sent grades
     * @param numSend is the number of grade within the array named send
     * @param fail    is the array that ocntain non-send grades
     * @param numFail is the number of grade within the array named fail
     * @return a string that records the number of each specific grades in both send and fail array
     */
    public static String getHistogram(String[] send, int numSend, String[]
            fail, int numFail) {
        String[] stringFormatted = new String[16];
        int maxLevel = 0;
        // both arrays are empty
        if (numFail == 0 && numSend == 0) {
            return "Error: no data to display";
        }

        for (int i = 0; i < numFail; i++) {
            int currentLevel = fail[i].charAt(1) - '0';
            maxLevel = Math.max(currentLevel, maxLevel);
            if (stringFormatted[currentLevel] == null)
                stringFormatted[currentLevel] = new String("-");
            else
                stringFormatted[currentLevel] += " -";
        }

        for (int i = 0; i < numSend; i++) {
            int currentLevel = send[i].charAt(1) - '0';
            maxLevel = Math.max(currentLevel, maxLevel);
            if (stringFormatted[currentLevel] == null)
                stringFormatted[currentLevel] = new String("+");
            else
                stringFormatted[currentLevel] += " +";

        }
        String answer = "";
        for (int i = 0; i <= maxLevel; i++) {
            answer += "V" + i + ": ";
            if (stringFormatted[i] != null) {
                answer += stringFormatted[i];
            }
            answer += "\n";
        }

        return answer;
    }
}
