//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    P07 Quizzer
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
//// Partner Lecturer's Name: Mouna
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

import java.util.Iterator;

/**
 * This class checks the correctness of the an implementation of cs300 Fall 2022 p07 Quizzer
 */
public class QuizzerTester {
    /**
     * Tester for ListQuizzer.addFirst() method
     *
     * @return true when this test verifies a correct functionality, and false otherwise
     */
    public static boolean testAddFirst() {
        boolean correct = true;
        MultipleChoiceQuestion question1 =
            new MultipleChoiceQuestion("Q1", "Q", new String[] {"A"}, 0, 1);
        MultipleChoiceQuestion question2 =
            new MultipleChoiceQuestion("Q2", "Q", new String[] {"A"}, 0, 1);
        ListQuizzer quiz1 = new ListQuizzer();
        quiz1.addFirst(question1);
        if (!quiz1.getFirst().equals(question1) || !quiz1.getFirst().equals(question1)) {
            correct = false;
        }
        quiz1.addFirst(question2);
        if (!quiz1.getFirst().equals(question2)) {
            correct = false;
        }
        return correct;
    }

    /**
     * Tester for ListQuizzer.addLast() method
     *
     * @return true when this test verifies a correct functionality, and false otherwise
     */
    public static boolean testAddLast() {
        boolean correct = true;

        MultipleChoiceQuestion question1 =
            new MultipleChoiceQuestion("Q1", "Q", new String[] {"A"}, 0, 1);
        MultipleChoiceQuestion question2 =
            new MultipleChoiceQuestion("Q2", "Q", new String[] {"A"}, 0, 1);
        ListQuizzer quiz1 = new ListQuizzer();
        quiz1.addLast(question1);
        if (!quiz1.getLast().equals(question1)) {
            correct = false;
        }
        quiz1.addLast(question2);
        if (!quiz1.getLast().equals(question2) || !quiz1.getFirst().equals(question1)) {
            correct = false;
        }
        return correct;

    }

    /**
     * Tester for ListQuizzer.add() method
     *
     * @return true when this test verifies a correct functionality, and false otherwise
     */
    public static boolean testAdd() {
        MultipleChoiceQuestion question1 =
            new MultipleChoiceQuestion("Q1", "Q", new String[] {"A"}, 0, 1);
        MultipleChoiceQuestion question2 =
            new MultipleChoiceQuestion("Q2", "Q", new String[] {"A"}, 0, 1);
        MultipleChoiceQuestion question3 =
            new MultipleChoiceQuestion("Q3", "Q", new String[] {"A"}, 0, 1);
        ListQuizzer quiz = new ListQuizzer();
        quiz.addFirst(question1);
        quiz.addLast(question3);
        quiz.add(1, question2);

        return quiz.get(0).equals(question1) && quiz.get(1).equals(question2) && quiz.get(2)
            .equals(question3);
    }


    /**
     * Tester for ListQuizzer.remove() method
     *
     * @return true when this test verifies a correct functionality, and false otherwise
     */
    public static boolean testRemove() {
        MultipleChoiceQuestion question1 =
            new MultipleChoiceQuestion("Q1", "Q", new String[] {"A"}, 0, 1);
        MultipleChoiceQuestion question2 =
            new MultipleChoiceQuestion("Q2", "Q", new String[] {"A"}, 0, 1);
        MultipleChoiceQuestion question3 =
            new MultipleChoiceQuestion("Q3", "Q", new String[] {"A"}, 0, 1);
        ListQuizzer quiz = new ListQuizzer();
        quiz.addFirst(question1);
        quiz.addLast(question3);
        quiz.add(1, question2);
        return quiz.remove(1).equals(question2) && quiz.getFirst().equals(question1)
            && quiz.getLast().equals(question3);
    }

    /**
     * Tester for ListQuizzer.removeFirst() method
     *
     * @return true when this test verifies a correct functionality, and false otherwise
     */
    public static boolean testRemoveFirst() {
        MultipleChoiceQuestion question1 =
            new MultipleChoiceQuestion("Q1", "Q", new String[] {"A"}, 0, 1);
        MultipleChoiceQuestion question2 =
            new MultipleChoiceQuestion("Q2", "Q", new String[] {"A"}, 0, 1);
        MultipleChoiceQuestion question3 =
            new MultipleChoiceQuestion("Q3", "Q", new String[] {"A"}, 0, 1);
        ListQuizzer quiz = new ListQuizzer();
        quiz.addFirst(question1);
        quiz.addLast(question3);
        quiz.add(1, question2);

        return quiz.removeFirst().equals(question1) && quiz.getFirst().equals(question2)
            && quiz.getLast().equals(question3);

    }

    /**
     * Tester for ListQuizzer.removeLast() method
     *
     * @return true when this test verifies a correct functionality, and false otherwise
     */
    public static boolean testRemoveLast() {
        MultipleChoiceQuestion question1 =
            new MultipleChoiceQuestion("Q1", "Q", new String[] {"A"}, 0, 1);
        MultipleChoiceQuestion question2 =
            new MultipleChoiceQuestion("Q2", "Q", new String[] {"A"}, 0, 1);
        MultipleChoiceQuestion question3 =
            new MultipleChoiceQuestion("Q3", "Q", new String[] {"A"}, 0, 1);
        ListQuizzer quiz = new ListQuizzer();
        quiz.addFirst(question1);
        quiz.addLast(question3);
        quiz.add(1, question2);

        return quiz.removeLast().equals(question3) && quiz.getFirst().equals(question1)
            && quiz.getLast().equals(question2);
    }


    /**
     * This method checks for the correctness of QuizQuestionsIterator class
     *
     * @return true when this test verifies a correct functionality, and false otherwise
     */
    public static boolean testQuizQuestionsIterator() {
        boolean correct = true;
        MultipleChoiceQuestion question1 =
            new MultipleChoiceQuestion("Q1", "Q", new String[] {"A"}, 0, 1);
        MultipleChoiceQuestion question2 =
            new MultipleChoiceQuestion("Q2", "Q", new String[] {"A"}, 0, 1);
        MultipleChoiceQuestion question3 =
            new MultipleChoiceQuestion("Q3", "Q", new String[] {"A"}, 0, 1);
        ListQuizzer quiz = new ListQuizzer();
        quiz.addFirst(question1);
        quiz.addLast(question3);
        quiz.add(1, question2);

        Iterator<MultipleChoiceQuestion> itr = quiz.iterator();
        if (!itr.hasNext()) {
            correct = false;
        }

        if (!itr.next().equals(question1)) {
            correct = false;
        }

        if (!itr.hasNext()) {
            correct = false;
        }

        if (!itr.next().equals(question2)) {
            correct = false;
        }

        if (!itr.hasNext()) {
            correct = false;
        }

        if (!itr.next().equals(question3)) {
            correct = false;
        }

        if (itr.hasNext()) {
            correct = false;
        }

        return correct;
    }

    /**
     * This method checks for the correctness of IncorrectQuestionsIterator class
     *
     * @return true when this test verifies a correct functionality, and false otherwise
     */
    public static boolean testInCorrectQuestionsIterator() {
        boolean correct1 = true;
        {
            MultipleChoiceQuestion question1 = new MultipleChoiceQuestion("Q1", "Q", new String[] {"A"}, 0, 1);
            question1.setStudentAnswerIndex(0);

            MultipleChoiceQuestion question2 = new MultipleChoiceQuestion("Q2", "Q", new String[] {"A", "B"}, 1, 1);
            question2.setStudentAnswerIndex(0);

            MultipleChoiceQuestion question3 = new MultipleChoiceQuestion("Q3", "Q", new String[] {"A"}, 0, 1);
            question3.setStudentAnswerIndex(0);

            ListQuizzer quiz = new ListQuizzer();

            quiz.addFirst(question1);
            quiz.addLast(question3);
            quiz.add(1, question2);
            quiz.switchMode(ListingMode.INCORRECT);

            Iterator<MultipleChoiceQuestion> itr = quiz.iterator();
            if(!itr.hasNext() || !itr.next().equals(question2)){
                correct1 = false;
            }
        }
        return correct1;
    }

    /**
     * This method checks for the correctness of CorrectQuestionsIterator class
     *
     * @return true when this test verifies a correct functionality, and false otherwise
     */
    public static boolean testCorrectQuestionsIterator() {
        boolean correct1 = true;
        boolean correct2 = true;
        //case 1
        {
            MultipleChoiceQuestion question1 =
                new MultipleChoiceQuestion("Q1", "Q", new String[] {"A"}, 0, 1);
            question1.setStudentAnswerIndex(0);

            MultipleChoiceQuestion question2 =
                new MultipleChoiceQuestion("Q2", "Q", new String[] {"A", "B"}, 1, 1);
            question2.setStudentAnswerIndex(1);

            MultipleChoiceQuestion question3 =
                new MultipleChoiceQuestion("Q3", "Q", new String[] {"A"}, 0, 1);
            question3.setStudentAnswerIndex(0);

            ListQuizzer quiz = new ListQuizzer();

            quiz.addFirst(question1);
            quiz.addLast(question3);
            quiz.add(1, question2);
            quiz.switchMode(ListingMode.CORRECT);

            Iterator<MultipleChoiceQuestion> itr = quiz.iterator();
            if (!itr.hasNext() || !itr.next().equals(question1) || !itr.hasNext() || !itr.next()
                .equals(question2) || !itr.hasNext() || !itr.next().equals(question3)
                || itr.hasNext()) {
                correct1 = false;
            }
        }
        //case 2
        {
            MultipleChoiceQuestion question1 =
                new MultipleChoiceQuestion("Q1", "Q", new String[] {"A"}, 0, 1);
            question1.setStudentAnswerIndex(0);

            MultipleChoiceQuestion question2 =
                new MultipleChoiceQuestion("Q2", "Q", new String[] {"A", "B"}, 1, 1);
            question2.setStudentAnswerIndex(0);

            MultipleChoiceQuestion question3 =
                new MultipleChoiceQuestion("Q3", "Q", new String[] {"A"}, 0, 1);
            question3.setStudentAnswerIndex(0);

            ListQuizzer quiz = new ListQuizzer();

            quiz.addFirst(question1);
            quiz.addLast(question3);
            quiz.add(1, question2);
            quiz.switchMode(ListingMode.CORRECT);

            Iterator<MultipleChoiceQuestion> itr = quiz.iterator();
            if (!itr.hasNext() || !itr.next().equals(question1) || !itr.hasNext() || !itr.next()
                .equals(question3) || itr.hasNext()) {
                correct2 = false;
            }
        }
        return correct1 && correct2;

    }

    /**
     * This method test and make use of the LinkedNode constructor, an accessor (getter) method, and
     * a mutator (setter) method defined in the LinkedNode class.
     *
     * @return true when this test verifies a correct functionality, and false otherwise
     */
    public static boolean testLinkedNode() {
        //test 1: constructors and getData()
        LinkedNode<String> node2 = new LinkedNode<>("12");
        LinkedNode<String> node1 = new LinkedNode<>("21", node2);
        if (!node1.getData().equals("21") || !node2.getData().equals("12")) {
            return false;
        }
        //test 2: getNext()
        if (node1.getNext() != node2) {
            return false;
        }
        //test 3: setNext()
        LinkedNode<String> node3 = new LinkedNode<>("3");
        node1.setNext(node3);
        if (node1.getNext() != node3 || !node1.getNext().getData().equals("3")) {
            return false;
        }
        //test 4: toString()
        if (!node1.toString().equals("21->") || !node3.toString().equals("3")) {
            return false;
        }


        //All tests passed:
        return true;

    }

    /**
     * This method test and make use of the MultipleChoiceQuestion constructor, an accessor (getter)
     * method, overridden method toString() and equal() method defined in the MultipleChoiceQuestion
     * class.
     *
     * @return true when this test verifies a correct functionality, and false otherwise
     */
    public static boolean testMultipleChoiceQuestion() {
        MultipleChoiceQuestion question1 =
            new MultipleChoiceQuestion("Q3", "Q", new String[] {"A"}, 0, 1);
        if (!question1.getQuestion().equals("Q")){
            return false;
        }
        if(question1.getCorrectAnswerIndex() != 0){
           return false;
        }
        if(question1.getPointsPossible() != 1){
            return false;
        }
        return true;
    }

    /**
     * Runs all the tester methods defined in this QuizzerTester
     *
     * @return true if all tests pass and false if any of the tests fails
     */
    public static boolean runAllTests() {
        try {
            if (testAdd() == false || testAddFirst() == false || testAddLast() == false
                || testRemove() == false || testRemoveFirst() == false || testRemoveLast() == false
                || testCorrectQuestionsIterator() == false || testQuizQuestionsIterator() == false
                || testLinkedNode() == false || testMultipleChoiceQuestion() == false
                || testInCorrectQuestionsIterator() == false) {
                return false;
            }
        }
        catch(NullPointerException e){
            return false;
        }
        return true;
    }

    /**
     * Main method
     *
     * @param args list of input arguments if any
     */
    public static void main(String[] args) {
        System.out.println(runAllTests());
    }
}

