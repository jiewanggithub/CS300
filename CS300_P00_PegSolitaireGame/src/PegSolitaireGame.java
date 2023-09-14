import java.util.InputMismatchException;
import java.util.Scanner;

public class PegSolitaireGame {
    /**
     * This method is responsible for everything from displaying the opening
     * welcome message to printing out the final thank you.  It will clearly be
     * helpful to call several of the following methods from here, and from the
     * methods called from here.  See the Sample Runs below for a more complete
     * idea of everything this method is responsible for.
     *
     * @param args - any command line arguments may be ignored by this method.
     */
    public static void main(String[] args) {
        String prompt = "Please enter your choice as an integer between 1 and 4: ";
        Scanner in = new Scanner(System.in);
        System.out.println("WELCOME TO CS300 PEG SOLITAIRE! + \n" + "===============================");
        System.out.print("\n");
        System.out.println("Board Style Menu" + "\n" +
                "  1) Cross\n" +
                "  2) Circle\n" +
                "  3) Triangle\n" +
                "  4) Simple T");

        System.out.print("Choose a board style: ");

        char[][] board = createBoard(readValidInt(in, prompt, 1, 4));
        displayBoard(board);

        while (countMovesAvailable(board) > 0) {
            int[] parameter = readValidMove(in, board);
            if (isValidMove(board, parameter[1], parameter[0], parameter[2])) {
                performMove(board, parameter[1], parameter[0], parameter[2]);
                displayBoard(board);
                if (countPegsRemaining(board) == 1) {
                    System.out.println("Congrats, you won!");
                } else if (countMovesAvailable(board) == 0) {
                    System.out.println("It looks like there are no more legal moves.  Please try again.");
                }
            } else {
                String directionString = null;
                switch (parameter[2]) {
                    case 1:
                        directionString = "UP";
                        break;
                    case 2:
                        directionString = "DOWN";
                        break;
                    case 3:
                        directionString = "LEFT";
                        break;
                    case 4:
                        directionString = "RIGHT";
                        break;
                }
                System.out.println("Moving a peg from row " + parameter[1] + " and column " + parameter[0] + " " +
                        directionString + " is not currently a legal move.");
            }
        }
        System.out.println();
        System.out.println("==========================================\n" +
                "THANK YOU FOR PLAYING CS300 PEG SOLITAIRE!");
    }

    /**
     * This method is used to read in all inputs from the user.  After printing
     * the specified prompt, it will check whether the user’s input is in fact
     * an integer within the specified range.  If the user’s input does not
     * represent an integer or does not fall within the required range, print
     * an error message asking for a value within that range before giving the
     * user another chance to enter valid input.  The user should be given as
     * many chances as they need to enter a valid integer within the specified
     * range.  See the Sample Runs to see how these error messages should be
     * phrased, and to see how the prompts are repeated when multiple invalid
     * inputs are entered by the user.
     *
     * @param in     - user input from standard in is ready through this.
     * @param prompt - message describing what the user is expected to enter.
     * @param min    - the smallest valid integer that the user may enter.
     * @param max    - the largest valid integer that the user may enter.
     * @return - the valid integer between min and max entered by the user.
     */
    public static int readValidInt(Scanner in, String prompt, int min, int max) {
        int returnValue = 0;
        do {
            try {
                returnValue = in.nextInt();
                if (returnValue >= min && returnValue <= max) {
                    return returnValue;
                } else {
                    System.out.print(prompt);
                }
            } catch (InputMismatchException e) {
                System.out.print(prompt);
            }
            in.nextLine();
        } while (returnValue < min || returnValue > max);


        return returnValue;
    }


    /**
     * This method creates, initializes, and then returns a rectangular two
     * dimensional array of characters according to the specified boardType.
     * Initial configurations for each of the possible board types are depicted
     * below.  Note that pegs are displayed as @s, empty holes are displayed as
     * -s, and extra blank positions that are neither pegs nor holes within
     * each rectangular array are displayed as #s.
     *
     * @param boardType - 1-4 indicating one of the following initial patterns:
     *                  1) Cross
     *                  ###@@@###
     *                  ###@@@###
     * @return - the fully initialized two dimensional array.
     * @@@@@@@@@
     * @@@@-@@@@
     * @@@@@@@@@ ###@@@###
     * ###@@@###
     * <p>
     * 2) Circle
     * #-@@-#
     * -@@@@-
     * @@@@@@
     * @@@@@@ -@@@@-
     * #-@@-#
     * <p>
     * 3) Triangle
     * ###-@-###
     * ##-@@@-##
     * #-@@-@@-#
     * -@@@@@@@-
     * <p>
     * 4) Simple T
     * -----
     * -@@@-
     * --@--
     * --@--
     * -----
     */
    public static char[][] createBoard(int boardType) {
        char[][] toReturn;
        switch (boardType) {
            case 1:
                toReturn = new char[][]{
                        {'#', '#', '#', '@', '@', '@', '#', '#', '#'},
                        {'#', '#', '#', '@', '@', '@', '#', '#', '#'},
                        {'@', '@', '@', '@', '@', '@', '@', '@', '@'},
                        {'@', '@', '@', '@', '-', '@', '@', '@', '@'},
                        {'@', '@', '@', '@', '@', '@', '@', '@', '@'},
                        {'#', '#', '#', '@', '@', '@', '#', '#', '#'},
                        {'#', '#', '#', '@', '@', '@', '#', '#', '#'},
                };
                break;
            case 2:
                toReturn = new char[][]{
                        {'#', '-', '@', '@', '-', '#'},
                        {'-', '@', '@', '@', '@', '-'},
                        {'@', '@', '@', '@', '@', '@'},
                        {'@', '@', '@', '@', '@', '@'},
                        {'-', '@', '@', '@', '@', '-'},
                        {'#', '-', '@', '@', '-', '#'}
                };
                break;
            case 3:
                toReturn = new char[][]{
                        {'#', '#', '#', '-', '@', '-', '#', '#', '#'},
                        {'#', '#', '-', '@', '@', '@', '-', '#', '#'},
                        {'#', '-', '@', '@', '-', '@', '@', '-', '#'},
                        {'-', '@', '@', '@', '@', '@', '@', '@', '_'},
                };
                break;
            case 4:
                toReturn = new char[][]{
                        {'-', '-', '-', '-', '-'}, // row 1
                        {'-', '@', '@', '@', '-'}, // row 2
                        {'-', '-', '@', '-', '-'},
                        {'-', '-', '@', '-', '-'},
                        {'-', '-', '-', '-', '-'},
                };
                break;
            default:
                throw new IllegalStateException("Unexpected value: " + boardType);
        }
        return toReturn;
    }

    /**
     * This method prints out the contents of the specified board using @s to
     * represent pegs, -s to represent empty hole, and #s to represent empty
     * positions that are neither pegs nor holes.  In addition to this, the
     * columns and rows of this board should be labelled with numbers starting
     * at one and increasing from left to right (for column labels) and from
     * top to bottom (for row labels).  See the Sample Runs for examples of how
     * these labels appear next to boards with different dimensions.
     *
     * @param board - the current state of the board being drawn.
     */
    public static void displayBoard(char[][] board) {
        System.out.println();
        System.out.print(" ");
        for (int i = 1; i <= board[0].length; i++) {
            System.out.print(i);
        }
        System.out.println();
        for (int j = 1; j <= board.length; j++) {
            String game = "";
            for (int k = 0; k < board[j - 1].length; k++) {
                game = game + board[j - 1][k];
            }
            System.out.println(j + game);
        }
    }


    /**
     * This method is used to read in and validate each part of a user’s move
     * choice: the row and column that they wish to move a peg from, and the
     * direction that they would like to move/jump that peg in.  When the
     * player’s row, column, and direction selection does not represent a valid
     * move, your program should report that their choice does not constitute a
     * legal move before giving them another chance to enter a different move.
     * They should be given as many chances as necessary to enter a legal move.
     * The array of three integers that this method returns will contain: the
     * user’s choice of column as the first integer, their choice of row as the
     * second integer, and their choice of direction as the third.
     *
     * @param in    - user input from standard in is ready through this.
     * @param board - the state of the board that moves must be legal on.
     * @return - the user's choice of column, row, and direction representing
     * a valid move and store in that order with an array.
     */
    public static int[] readValidMove(Scanner in, char[][] board) {
        System.out.print("Choose the COLUMN of a peg you'd like to move: ");
        int[] move = new int[3];
        do {
            try {
                move[0] = in.nextInt();
                if (move[0] >= 1 && move[0] <= board[0].length) {
                    break;
                } else {
                    System.out.print("Please enter your choice as an integer between 1 and " + board[0].length + ": ");
                }
            } catch (InputMismatchException e) {
                System.out.print("Please enter your choice as an integer between 1 and " + board[0].length + ": ");
            }
            in.nextLine();
        }
        while (move[0] < 1 || move[0] > board[0].length);


        System.out.print("Choose the ROW of a peg you'd like to move: ");
        do {
            try {
                move[1] = in.nextInt();
                if (move[1] >= 1 && move[1] <= board.length) {
                    break;
                } else {
                    System.out.print("Please enter your choice as an integer between 1 and " + board.length + ": ");
                }
            } catch (InputMismatchException e) {
                System.out.print("Please enter your choice as an integer between 1 and " + board.length + ": ");
            }
            in.nextLine();
        }
        while (move[1] < 1 || move[1] > board.length);


        System.out.print("Choose a DIRECTION to move that peg 1) UP, 2) DOWN, 3) LEFT, or 4) RIGHT: ");
        do {
            try {
                move[2] = in.nextInt();
                if (move[2] >= 1 && move[2] <= 4) {
                    break;
                } else {
                    System.out.print("Please enter your choice as an integer between 1 and 4: ");
                }
            } catch (InputMismatchException e) {
                System.out.print("Please enter your choice as an integer between 1 and 4: ");
            }
            in.nextLine();
        }
        while (move[2] < 1 || move[2] > 4);
        return move;
    }

    /**
     * This method checks whether a specific move (column + row + direction) is
     * valid within a specific board configuration.  In order for a move to be
     * a valid: 1)there must be a peg at position row, column within the board,
     * 2)there must be another peg neighboring that first one in the specified
     * direction, and 3)there must be an empty hole on the other side of that
     * neighboring peg (further in the specified direction).  This method
     * only returns true when all three of these conditions are met.  If any of
     * the three positions being checked happen to fall beyond the bounds of
     * your board array, then this method should return false.  Note that the
     * row and column parameters here begin with one, and may need to be
     * adjusted if your programming language utilizes arrays with zero-based
     * indexing.
     *
     * @param board     - the state of the board that moves must be legal on.
     * @param row       - the vertical position of the peg proposed to be moved.
     * @param column    - the horizontal position of the peg proposed to be moved.
     * @param direction - the direction proposed to move/jump that peg in.
     * @return - true when the proposed move is legal, otherwise false.
     */
    public static boolean isValidMove(char[][] board, int row, int column, int direction) {

        try {
            if (board[row - 1][column - 1] != '@') {
                return false;
            }

            switch (direction) {
                case 1:
                    if (board[row - 2][column - 1] != '@') {
                        return false;
                    }
                    break;
                case 2:
                    if (board[row][column - 1] != '@') {
                        return false;
                    }
                    break;
                case 3:
                    if (board[row - 1][column - 2] != '@') {
                        return false;
                    }
                    break;
                case 4:
                    if (board[row - 1][column] != '@') {
                        return false;
                    }
                    break;
            }

            switch (direction) {
                case 1:
                    if (board[row - 3][column - 1] != '-') {
                        return false;
                    }
                    break;
                case 2:
                    if (board[row + 1][column - 1] != '-') {
                        return false;
                    }
                    break;
                case 3:
                    if (board[row - 1][column - 3] != '-') {
                        return false;
                    }
                    break;
                case 4:
                    if (board[row - 1][column + 1] != '-') {
                        return false;
                    }
                    break;
            }
        } catch (IndexOutOfBoundsException e) {
            return false;
        }
        return true;
    }

    /**
     * The parameters of this method are the same as those of the isValidMove()
     * method.  However this method changes the board state according to this
     * move parameter (column + row + direction), instead of validating whether
     * the move is valid.  If the move specification that is passed into this
     * method does not represent a legal move, then do not modify the board.
     *
     * @param board     - the state of the board will be changed by this move.
     * @param row       - the vertical position that a peg will be moved from.
     * @param column    - the horizontal position that a peg will be moved from.
     * @param direction - the direction of the neighbor to jump this peg over.
     * @return - the updated board state after the specified move is taken.
     */
    public static char[][] performMove(char[][] board, int row, int column, int direction) {
        char[][] newOne = board;
        String directionString = null;
        if (isValidMove(board, row, column, direction) == true) {
            board[row - 1][column - 1] = '-';

            switch (direction) {
                case 1:
                    board[row - 2][column - 1] = '-';
                    break;
                case 2:
                    board[row][column - 1] = '-';
                    break;
                case 3:
                    board[row - 1][column - 2] = '-';
                    break;
                case 4:
                    board[row - 1][column] = '-';
                    break;
            }

            switch (direction) {
                case 1:
                    board[row - 3][column - 1] = '@';
                    break;
                case 2:
                    board[row + 1][column - 1] = '@';
                    break;
                case 3:
                    board[row - 1][column - 3] = '@';
                    break;
                case 4:
                    board[row - 1][column + 1] = '@';
                    break;
            }
        }
        return newOne;
    }

    /**
     * This method counts up the number of pegs left within a particular board
     * configuration, and returns that number.
     *
     * @param board - the board that pegs are counted from.
     * @return - the number of pegs found in that board.
     */
    public static int countPegsRemaining(char[][] board) {
        int numberOfPeg = 0;
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j] == '@') {
                    numberOfPeg++;
                }
            }
        }
        return numberOfPeg;
    }

    /**
     * This method counts up the number of legal moves that are available to be
     * performed in a given board configuration.
     * <p>
     * HINT: Would it be possible to call the isValidMove() method for every
     * direction and from every position within your board?  Counting up the
     * number of these calls that return true should yield the total number of
     * moves available within a specific board.
     *
     * @param board - the board that possible moves are counted from.
     * @return - the number of legal moves found in that board.
     */
    public static int countMovesAvailable(char[][] board) {
        int numberOfMovesAvailable = 0;
        for (int i = 1; i <= board.length; i++) {
            for (int j = 1; j <= board[0].length; j++) {
                for (int k = 1; k <= 4; k++) {
                    if (isValidMove(board, i, j, k) == true) {
                        numberOfMovesAvailable++;
                    }
                }
            }
        }
        return numberOfMovesAvailable;
    }

}