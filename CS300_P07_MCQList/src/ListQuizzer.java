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

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * This class models an iterable singly-linked list data structure which stores elements of type
 * MultipleChoiceQuestion.
 */
public class ListQuizzer implements Iterable<MultipleChoiceQuestion> {
    private LinkedNode<MultipleChoiceQuestion> head;
    //Head of this singly linked list

    private ListingMode listingMode;
    //The listing mode of this list quizzer which defines which questions are going to be listed
    //while iterating through this list

    private int size;
    //Total number of MultipleChoiceQuestions stored in this ListQuizzer

    private LinkedNode<MultipleChoiceQuestion> tail;
    //Tail of this singly linked list

    /**
     * this constructor creates a new empty instance of ListQuizzer which contains zero elements
     * and sets its listing mode to be ListingMode.ALL by default.
     */
    public ListQuizzer() {
        head = null;
        tail = null;
        size = 0;
        listingMode = ListingMode.ALL;
    }

    /**
     * Checks whether this list is empty
     *
     * @return true if this list is empty and false otherwise
     */
    public boolean isEmpty() {
        return size == 0; //check whether the size of this list is 0
    }

    /**
     * Gets the size of this list
     *
     * @return the size of this list
     */
    public int size() {
        return size; //return the size of this list
    }

    /**
     * Sets the listing mode of this list to the one provided as input
     *
     * @param listingMode listing mode to set
     */
    public void switchMode(ListingMode listingMode) {
        this.listingMode = listingMode;
    }

    /**
     * Adds a specific MultipleChoiceQuestion to a given position of this list
     *
     * @param index    position index where to add the newQuestion to this list
     * @param question some MultipleChoiceQuestion to add to this list
     * @throws NullPointerException      with a descriptive error message if newQuestion is null
     * @throws IndexOutOfBoundsException with a descriptive error message if index is OUT of the
     *                                   range 0 .. size() inclusive
     */
    public void add(int index, MultipleChoiceQuestion question)
        throws NullPointerException, IndexOutOfBoundsException {
        if (index < 0 || index > size()) {
            throw new IndexOutOfBoundsException("Index is OUT of the range 0 .. size() inclusive");
        }
        if (isEmpty()) {
            addFirst(question);
        } else if (index == size()) {
            addLast(question);
        } else {
            LinkedNode<MultipleChoiceQuestion> nodeAtIndexMinusOne = head;
            LinkedNode<MultipleChoiceQuestion> nodeAtIndex;

            for (int i = 0; i < index - 1; i++) {
                nodeAtIndexMinusOne = nodeAtIndexMinusOne.getNext();
            }
            nodeAtIndex = nodeAtIndexMinusOne.getNext();
            nodeAtIndexMinusOne.setNext(new LinkedNode<>(question, nodeAtIndex));
        }
        size++;
    }

    /**
     * Adds a specific MutlipleChoiceQuestion to the head of this list
     *
     * @param question some MultipleChoiceQuestion to add to the head of this list
     * @throws NullPointerException with a descriptive error message if newQuestion is null
     */
    public void addFirst(MultipleChoiceQuestion question) throws NullPointerException {
        LinkedNode<MultipleChoiceQuestion> newHead = new LinkedNode<>(question, head);
        if (isEmpty()) {
            tail = newHead;
        }
        head = newHead;
        size++;
    }

    /**
     * Adds a specific MutlipleChoiceQuestion to the tail of this list
     *
     * @param question some MultipleChoiceQuestion to add to the tail of this list
     * @throws NullPointerException with a descriptive error message if newQuestion is null
     */
    public void addLast(MultipleChoiceQuestion question) throws NullPointerException {
        LinkedNode<MultipleChoiceQuestion> newTail = new LinkedNode<>(question); //create a new
        // node without next node
        if (isEmpty()) {
            head = newTail;
        } else {
            tail.setNext(newTail); //set the next node of the current tail to the new tail
        }// modify the tail field
        tail = newTail;
        size++; //increment the size
    }

    /**
     * This method removes all the question from this list. The list should be empty after this
     * method is called.
     */
    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    /**
     * Checks whether this list contains a match with someQuestion
     *
     * @param someQuestion some question to find
     * @return true if this list contains a match with someQuestion and false otherwise
     */
    public boolean contains(MultipleChoiceQuestion someQuestion) {
        LinkedNode<MultipleChoiceQuestion> start = head;
        while (start != null) {
            if (start.getData().equals(someQuestion)) {
                return true;
            }
            start = start.getNext();
        }
        return false;
    }

    /**
     * Returns the MultipleChoiceQuestion stored at the given index within this list
     *
     * @param index index of the MultipleChoiceQuestion to return
     * @return the MultipleChoiceQuestion stored at the given index within this list
     * @throws IndexOutOfBoundsException if index is out of the range 0 .. size()-1 inclusive
     */
    public MultipleChoiceQuestion get(int index) throws IndexOutOfBoundsException {
        LinkedNode<MultipleChoiceQuestion> currentNode = head;
        int count = 0;
        while (currentNode != null) {
            if (count == index) {
                return currentNode.getData();
            }
            count++;
            currentNode = currentNode.getNext();
        }
        throw new IndexOutOfBoundsException("Index is out of the range 0 .. size()-1 inclusive.");

    }

    /**
     * Gets the MultipleChoiceQuestion at the head of this list
     *
     * @return the MultipleChoiceQuestion at the head of this list
     * @throws NoSuchElementException with a descriptive error message if this list is empty
     */
    public MultipleChoiceQuestion getFirst() throws NoSuchElementException {
        return head.getData();
    }

    /**
     * Gets the MultipleChoiceQuestion at the tail of this list
     *
     * @return the MultipleChoiceQuestion at the tail of this list
     * @throws NoSuchElementException with a descriptive error message if this list is empty
     */
    public MultipleChoiceQuestion getLast() throws NoSuchElementException {
        return tail.getData();
    }

    /**
     * Removes and returns the MultipleChoiceQuestion at the given index
     *
     * @param index of the MultipleChoiceQuestion to remove
     * @return the removed MultipleChoiceQuestion
     * @throws IndexOutOfBoundsException with a descriptive error message if index is out of the
     *                                   range 0 .. size()-1 inclusive
     */

    public MultipleChoiceQuestion remove(int index) throws IndexOutOfBoundsException {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid index (out of bounds)");
        }
        if (index == 0) {
            MultipleChoiceQuestion onlyFirst = head.getData();
            if (size == 1) {
                head = null;
                tail = null;
                size = 0;
                return onlyFirst;
            }
            head = head.getNext();
            size--;
            return onlyFirst;
        }
        if (index == size - 1) {
            return getLast();
        }
        LinkedNode<MultipleChoiceQuestion> current = head;
        int index1 = 0;
        while (index1 < index) {
            current = current.getNext();
            index1++;
        }
        MultipleChoiceQuestion removed = current.getData();
        size--;
        return removed;
    }

    /**
     * Removes and returns the MultipleChoiceQuestion at the head of this list
     *
     * @return the MultipleChoiceQuestion at the head of this list
     * @throws NoSuchElementException with a descriptive error message if this list is empty
     */
    public MultipleChoiceQuestion removeFirst() throws NoSuchElementException {
        if (size == 0) {
            throw new NoSuchElementException("Empty");
        }
        MultipleChoiceQuestion question = getFirst();
        if (size() == 1) {
            head = null;
            tail = null;
            size = 0;
        } else {
            head = head.getNext();
            size--;
        }
        return question;
    }

    /**
     * Removes and returns the MultipleChoiceQuestion at the tail of this list
     *
     * @return the MultipleChoiceQuestion at the tail of this list
     * @throws NoSuchElementException with a descriptive error message if this list is empty
     */
    public MultipleChoiceQuestion removeLast() throws NoSuchElementException {
        if (size == 0) {
            throw new NoSuchElementException("Empty");
        }
        MultipleChoiceQuestion question = getLast();
        if (size() == 1) {
            head = null;
            tail = null;
            size = 0;
        } else {
            LinkedNode<MultipleChoiceQuestion> node = head;
            for (int i = 0; i < size() - 2; i++) {
                node = node.getNext();
            }
            node.setNext(null);
            tail = node;
            size--;
        }
        return question;
    }

    /**
     * Returns an iterator to iterate through this list with respect to the listingMode. If the
     * listingMode is ALL, the returned iterator is initialized to the head of this list. If the
     * listingMode is CORRECT, the returned iterator is initialized to the node carrying first
     * correctly answered question If the listingMode is INCORRECT, the returned iterator is
     * initialized to the node carrying first incorrectly answered question
     * @return
     */
    //    public Iterator<MultipleChoiceQuestion> iterator(){
    //        return ;
    //    }

    /**
     * Calculates the total points of the correctly answered questions of this ListQuizzer
     *
     * @return the score of this ListQuizzer
     */
    public int calculateScore() {
        int score = 0;
        LinkedNode<MultipleChoiceQuestion> start = head;
        while (start != null) {
            if (start.getData().isCorrect()) {
                score += start.getData().getPointsPossible();
            }
            start = start.getNext();
        }
        return score;
    }

    /**
     * Calculates the total possible points of this ListQuizzer
     *
     * @return the score of this ListQuizzer
     */
    public int calculateTotalPoints() {
        int score = 0;
        LinkedNode<MultipleChoiceQuestion> start = head;
        while (start != null) {
            score += start.getData().getPointsPossible();
            start = start.getNext();
        }
        return score;

    }

    /**
     * Returns a deep copy of this list. This method creates a copy of this list as a new
     * ListQuizzer and adds deep copies of each MultipleChoiceQuestion stored in this list to the
     * deep copy.
     *
     * @return a deep copy of this list.
     */
    public ListQuizzer copy() {
        ListQuizzer copy = new ListQuizzer();
        LinkedNode<MultipleChoiceQuestion> start = head;
        while (start != null) {
            copy.addLast(head.getData().copy());
            start = start.getNext();
        }
        return copy;
    }

    /**
     * Loads MultipleChoiceQuestions from a file
     *
     * @param file file to read
     * @return the number of added MultipleChoiceQuestions to this list
     * @throws FileNotFoundException if the file is not found
     * @author Jeff and Mouna
     */
    public int loadQuestions(File file) throws FileNotFoundException {
        int loadedCount = 0; // count of loaded multiple choice questions
        int answerCount = 0; // count of possible answers per question
        int indexCorrectAnswer = 0; // index of the correct answer
        int points = 0; // possible points for a multiple choice question
        // try to read the file
        Scanner reader = null; // scanner to read the file line by line
        int lineNumber = 0; // number of the last read line

        try {
            reader = new Scanner(file);
            // parse the file lines - while loop to read parts of each multiple choice question
            while (reader.hasNextLine()) { // no more lines to read
                // read title
                String title = reader.nextLine();
                lineNumber++;

                // read question stem
                if (!reader.hasNextLine()) { // no more lines to read
                    return loadedCount;
                }
                String question = reader.nextLine();
                lineNumber++;

                // read possible answers count
                if (!reader.hasNextLine()) { // no more lines to read
                    return loadedCount;
                }
                String count = reader.nextLine();
                lineNumber++;
                // check the validity of count
                try {
                    answerCount = Integer.parseInt(count.trim());
                    if (answerCount <= 0 || answerCount > 10) {
                        throw new NumberFormatException();
                    }
                } catch (NumberFormatException e) { // count invalid - print an error message and
                    // return
                    System.out.println(
                        "Syntax error! A positive integer less or equal to 10 is expected at line "
                            + lineNumber + (". Load questions operation interrupted!"));
                    return loadedCount;
                }
                // valid count -> create the answerList array
                String[] answerList = new String[answerCount];
                int index = 0;
                while (index < answerCount && reader.hasNextLine()) {
                    String answer = reader.nextLine();
                    lineNumber++;
                    answerList[index] = answer;
                    index++;
                }

                // read index of the correct answer
                if (!reader.hasNextLine()) { // no more lines to read
                    return loadedCount;
                }
                String line = reader.nextLine();
                lineNumber++;
                try { // check the validity of the index of the correct answer
                    indexCorrectAnswer = Integer.parseInt(line.trim());
                    if (indexCorrectAnswer < 0 || indexCorrectAnswer >= answerCount) {
                        throw new NumberFormatException();
                    }
                } catch (NumberFormatException e) { // indexCorrectAnswer invalid - print error
                    // and return
                    System.out.println("Syntax error! A positive integer less than " + answerCount
                        + " is expected at line " + lineNumber
                        + (". Load questions operation interrupted!"));
                    return loadedCount;
                }
                // valid index of the correct answer -> read possible points
                // read points
                if (!reader.hasNextLine()) { // no more lines to read
                    return loadedCount;
                }
                line = reader.nextLine();

                lineNumber++;
                try { // check the validity of the index of the correct answer
                    points = Integer.parseInt(line.trim());

                    if (points < 0) {
                        throw new NumberFormatException();
                    }
                } catch (NumberFormatException e) { // invalid points - print error message and
                    // return
                    System.out.println("Syntax error! A positive integer for possible points "
                        + " is expected at line " + lineNumber
                        + (". Load questions operation interrupted!"));

                    return loadedCount;
                }
                // create and add quizQuestion
                MultipleChoiceQuestion quizQuestion =
                    new MultipleChoiceQuestion(title, question, answerList, indexCorrectAnswer,
                        points);

                this.addLast(quizQuestion);
                loadedCount += 1;
                System.out.println("Question " + loadedCount + " loaded!");

            }
        } finally {
            if (reader != null)
                reader.close();
        }

        return loadedCount;
    }

    /**
     * Allows a user to take this quiz. The quiz should be taken on a deep copy of this ListQuizzer.
     * This method should not make any changes to the contents of this ListQuizzer.
     *
     * @return the instance of ListQuizzer taken by the user. It should include the user's
     * responses.
     * @author Jeff and Mouna
     */
    public ListQuizzer takeQuiz() {

        ListQuizzer copy = this.copy();
        copy.switchMode(ListingMode.ALL);
        Scanner input = new Scanner(System.in);
        for (MultipleChoiceQuestion question : copy) {
            System.out.println(question);
            System.out.print("Enter your answer: ");
            int entry = input.nextInt();
            question.setStudentAnswerIndex(entry - 1);
            if (question.isCorrect()) {
                System.out.println("Correct!");
            } else {
                System.out.println("Incorrect!");
            }
        }
        int correctPoints = copy.calculateScore();
        int totalPoints = copy.calculateTotalPoints();
        System.out.println("Your Score: " + correctPoints);
        System.out.println("Percentage: " + correctPoints / totalPoints);
        input.close();
        return copy;
    }

    /**
     * Returns true if o is a ListQuizzer which has the exact same contents as this ListQuizzer
     *
     * @param o an object to compare with
     * @return true if o is instanceof ListQuizzer with the exact same contents as this ListQuizzer
     * @author Mouna
     */
    @Override public boolean equals(Object o) {
        if (o instanceof ListQuizzer) {
            ListQuizzer other = (ListQuizzer) o;
            if (this.size() != other.size())
                return false;
            this.switchMode(ListingMode.ALL);
            other.switchMode(ListingMode.ALL);
            Iterator<MultipleChoiceQuestion> iterator = this.iterator();
            Iterator<MultipleChoiceQuestion> otherIterator = other.iterator();
            while (iterator.hasNext()) {
                if (!iterator.next().equals(otherIterator.next()))
                    return false;
            }
            return true;
        }
        return false;
    }

    /**
     * Returns an iterator to iterate through this list with respect to the listingMode. If the
     * listingMode is ALL, the returned iterator is initialized to the head of this list. If the
     * listingMode is CORRECT, the returned iterator is initialized to the node carrying first
     * correctly answered question If the listingMode is INCORRECT, the returned iterator is
     * initialized to the node carrying first incorrectly answered question
     * @return an iterator to iterate through this list with respect to the listingMode of this
     * list.
     */
    @Override public Iterator<MultipleChoiceQuestion> iterator() {
        if(listingMode == ListingMode.ALL){
            return new QuizQuestionsIterator(head);
        }
        else if(listingMode == ListingMode.CORRECT){
            return new CorrectQuestionsIterator(head);
        }
        else{
            return new IncorrectQuestionsIterator(head);
        }
    }
}
