//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    Movie Tree
// Course:   CS 300 Summer 2022
//
// Author:   Jie Wang
// Email:    jwang2585@wisc.edu
// Lecturer: Michelle Jensen
//
//////////////////// PAIR PROGRAMMERS COMPLETE THIS SECTION ///////////////////
//
// Partner Name:    Sirui Li
// Partner Email:   sli869@wisc.edu
// Partner Lecturer's Name: Michelle Jensen
//
// VERIFY THE FOLLOWING BY PLACING AN X NEXT TO EACH TRUE STATEMENT:
//   _X_ Write-up states that pair programming is allowed for this assignment.
//   _X_ We have both read and understand the course Pair Programming Policy.
//   _X_ We have registered our team prior to the team registration deadline.
//
///////////////////////// ALWAYS CREDIT OUTSIDE HELP //////////////////////////
//
// Persons:         None
// Online Sources:  None
//
///////////////////////////////////////////////////////////////////////////////

import java.util.ArrayList;
import java.util.NoSuchElementException;

/**
 * This class checks the correctness of the implementation of the methods defined in the class
 * MovieTree.
 */

public class MovieTreeTester {

  /**
   * Checks the correctness of the implementation of both addMovie() and toString() methods
   * implemented in the MovieTree class. This unit test considers at least the following scenarios.
   * (1) Create a new empty MovieTree, and check that its size is 0, it is empty, and that its
   * string representation is an empty string "".
   * <p>
   * (2) try adding one movie and then check that the addMovie() method call returns true, the tree
   * is not empty, its size is 1, and the .toString() called on the tree returns the expected
   * output.
   * <p>
   * (3) Try adding another movie which is smaller that the movie at the root,
   * <p>
   * (4) Try adding a third movie which is greater than the one at the root,
   * <p>
   * (5) Try adding at least two further movies such that one must be added at the left subtree, and
   * the other at the right subtree. For all the above scenarios, and more, double check each time
   * that size() method returns the expected value, the add method call returns true, and that the
   * .toString() method returns the expected string representation of the contents of the binary
   * search tree in an increasing order from the smallest to the greatest movie with respect to
   * year, rating, and then name.
   * <p>
   * (6) Try adding a movie already stored in the tree. Make sure that the addMovie() method call
   * returned false, and that the size of the tree did not change.
   *
   * @return true when this test verifies a correct functionality, and false otherwise
   */
  public static boolean testAddMovieToStringSize() {

    /*
     * (1) Create a new empty MovieTree, and check that its size is 0, it is empty, and that its
     * string representation is an empty string "".
     */

    MovieTree testerTree = new MovieTree();
    int expectedSizeOne = 0;
    int resultSizeOne = testerTree.size();
    if (expectedSizeOne != resultSizeOne || !testerTree.isEmpty()) {
      return false;
    }
    String expectedStringValueOne = "";
    String resultStringValueOne = testerTree.toString();
    if (!expectedStringValueOne.equals(resultStringValueOne)) {
      return false;
    }

    /*
     * (2) try adding one movie and then check that the addMovie() method call returns true, the
     * tree is not empty, its size is 1, and the .toString() called on the tree returns the expected
     * output.
     */
    Movie moiveOne = new Movie(2018, 6.5, "Airplanes");
    if (!testerTree.addMovie(moiveOne)) {
      return false;
    }
    int expectedSizeTwo = 1;
    int resultSizeTwo = testerTree.size();
    if (expectedSizeTwo != resultSizeTwo || testerTree.isEmpty()) {
      return false;
    }
    String expectedStringValueTwo = "[(Year: 2018) (Rate: 6.5) (Name: Airplanes)]" + "\n";
    String resultStringValueTwo = testerTree.toString();
    if (!expectedStringValueTwo.equals(resultStringValueTwo)) {
      return false;
    }

    /*
     * (3)Try adding another movie which is smaller that the movie at the root,
     */
    Movie moiveTwo = new Movie(2018, 6.0, "Flights");
    if (!testerTree.addMovie(moiveTwo)) {
      return false;
    }
    int expectedSizeThree = 2;
    int resultSizeThree = testerTree.size();
    if (expectedSizeThree != resultSizeThree || testerTree.isEmpty()) {
      return false;
    }

    String expectedStringValueThree = "[(Year: 2018) (Rate: 6.0) (Name: Flights)]" + "\n"
        + "[(Year: 2018) (Rate: 6.5) (Name: Airplanes)]" + "\n";
    String resultStringValueThree = testerTree.toString();
    if (!expectedStringValueThree.equals(resultStringValueThree)) {
      return false;
    }

    /*
     * (4) Try adding a third movie which is greater than the one at the root,
     */
    Movie moiveThree = new Movie(2018, 7.5, "Earth");
    if (!testerTree.addMovie(moiveThree)) {
      return false;
    }
    int expectedSizeFourth = 3;
    int resultSizeFourth = testerTree.size();
    if (expectedSizeFourth != resultSizeFourth || testerTree.isEmpty()) {
      return false;
    }
    String expectedStringValueFourth = "[(Year: 2018) (Rate: 6.0) (Name: Flights)]" + "\n"
        + "[(Year: 2018) (Rate: 6.5) (Name: Airplanes)]" + "\n"
        + "[(Year: 2018) (Rate: 7.5) (Name: Earth)]" + "\n";
    String resultStringValueFourth = testerTree.toString();
    if (!expectedStringValueFourth.equals(resultStringValueFourth)) {
      return false;
    }

    /*
     * (5) Try adding at least two further movies such that one must be added at the left subtree,
     * and the other at the right subtree. For all the above scenarios, and more, double check each
     * time that size() method returns the expected value, the add method call returns true, and
     * that the .toString() method returns the expected string representation of the contents of the
     * binary search tree in an increasing order from the smallest to the greatest movie with
     * respect to year, rating, and then name.
     */
    // add one
    Movie moiveFourth = new Movie(2017, 5.5, "Dogs");
    if (!testerTree.addMovie(moiveFourth)) {
      return false;
    }
    int expectedSizeFifth = 4;
    int resultSizeFifth = testerTree.size();
    if (expectedSizeFifth != resultSizeFifth || testerTree.isEmpty()) {
      return false;
    }
    String expectedStringValueFifth = "[(Year: 2017) (Rate: 5.5) (Name: Dogs)]" + "\n"
        + "[(Year: 2018) (Rate: 6.0) (Name: Flights)]" + "\n"
        + "[(Year: 2018) (Rate: 6.5) (Name: Airplanes)]" + "\n"
        + "[(Year: 2018) (Rate: 7.5) (Name: Earth)]" + "\n";
    String resultStringValueFifth = testerTree.toString();
    if (!expectedStringValueFifth.equals(resultStringValueFifth)) {
      return false;
    }

    // add another one
    Movie moiveFifth = new Movie(2018, 8.5, "Cats");
    if (!testerTree.addMovie(moiveFifth)) {
      return false;
    }
    int expectedSizeSixth = 5;
    int resultSizeSixth = testerTree.size();
    if (expectedSizeSixth != resultSizeSixth || testerTree.isEmpty()) {
      return false;
    }
    String expectedStringValueSixth = "[(Year: 2017) (Rate: 5.5) (Name: Dogs)]" + "\n"
        + "[(Year: 2018) (Rate: 6.0) (Name: Flights)]" + "\n"
        + "[(Year: 2018) (Rate: 6.5) (Name: Airplanes)]" + "\n"
        + "[(Year: 2018) (Rate: 7.5) (Name: Earth)]" + "\n"
        + "[(Year: 2018) (Rate: 8.5) (Name: Cats)]" + "\n";
    String resultStringValueSixth = testerTree.toString();
//    System.out.println(resultStringValueSixth);
    if (!expectedStringValueSixth.equals(resultStringValueSixth)) {
      return false;
    }

    /*
     * (6) Try adding a movie already stored in the tree. Make sure that the addMovie() method call
     * returned false, and that the size of the tree did not change.
     */
    Movie moiveAddFail = new Movie(2017, 5.5, "Dogs");
    if (testerTree.addMovie(moiveAddFail)) {
      return false;
    }
    int expectedSizeAddFail = 5;

    int resultSizeAddFail = testerTree.size();
    if (expectedSizeAddFail != resultSizeAddFail || testerTree.isEmpty()) {
      return false;
    }

    return true;
  }

  /**
   * This method checks mainly for the correctness of the MovieTree.contains() method. It must
   * consider at least the following test scenarios. (1) Create a new MovieTree. Then, check that
   * calling the contains() method on an empty MovieTree returns false. (2) Consider a MovieTree of
   * height 3 which contains at least 5 movies. Then, try to call contains() method to search for
   * the movie having a match at the root of the tree. (3) Then, search for a movie at the right and
   * left subtrees at different levels considering successful and unsuccessful search operations.
   * Make sure that the contains() method returns the expected output for every method call.
   *
   * @return true when this test verifies a correct functionality, and false otherwise
   */
  public static boolean testContains() {
    /*
     * (1) Create a new MovieTree. Then, check that calling the contains() method on an empty
     * MovieTree returns false.
     */
    MovieTree testerTree = new MovieTree();
    if (testerTree.contains(2017, 5.5, "Dogs") != false) {
      return false;
    }

    /*
     * (2) Consider a MovieTree of height 3 which contains at least 5 movies. Then, try to call
     * contains() method to search for the movie having a match at the root of the tree.
     */

    if (!testerTree.addMovie(new Movie(2018, 6.0, "Flights"))) {
      return false;
    }

    if (!testerTree.addMovie(new Movie(2015, 8.5, "Grand Parents"))) {
      return false;
    }

    if (!testerTree.addMovie(new Movie(2018, 6.5, "Airplanes"))) {
      return false;
    }

    if (!testerTree.addMovie(new Movie(1988, 9.5, "Best"))) {
      return false;
    }

    if (!testerTree.addMovie(new Movie(2017, 5.5, "Dogs"))) {
      return false;
    }

    if (!testerTree.addMovie(new Movie(2018, 6.0, "Yes"))) {
      return false;
    }


    if (testerTree.contains(2018, 6.0, "Flights") != true) {
      return false;
    }

    /*
     * (3) Then, search for a movie at the right and left subtrees at different levels considering
     * successful and unsuccessful search operations. Make sure that the contains() method returns
     * the expected output for every method call.
     */

    // movie exist
    if (testerTree.contains(1988, 9.5, "Best") != true) {
      return false;
    }

    // movie exist
    if (testerTree.contains(2017, 5.5, "Dogs") != true) {
      return false;
    }

    // movie exist
    if (testerTree.contains(2018, 6.0, "Yes") != true) {
      return false;
    }

    // movie exist
    if (testerTree.contains(2015, 8.5, "Grand Parents") != true) {
      return false;
    }

    // movie exist
    if (testerTree.contains(2018, 6.5, "Airplanes") != true) {
      return false;
    }

    // movie not exist
    if (testerTree.contains(2018, 8.5, "Cats") != false) {
      return false;
    }

    int expectedSize = 6;
    int resultSize = testerTree.size();
    if (expectedSize != resultSize) {
      return false;
    }


    return true;


  }

  /**
   * Checks for the correctness of MovieTree.height() method. This test must consider several
   * scenarios such as, (1) ensures that the height of an empty movie tree is zero. (2) ensures that
   * the height of a tree which consists of only one node is 1. (3) ensures that the height of a
   * MovieTree with the following structure for instance, is 4.
   * (*)
   * /    \
   * (*)      (*)
   * \     /  \
   * (*) (*)  (*)
   * /
   * (*)
   *
   * @return true when this test verifies a correct functionality, and false otherwise
   */
  public static boolean testHeight() {
    /*
     * (1) ensures that the height of an empty movie tree is zero.
     */
    MovieTree testerTree = new MovieTree();
    int resultHeightEmpty = testerTree.height();
    int expectedHeightEmpty = 0;
    if (resultHeightEmpty != expectedHeightEmpty) {
      return false;
    }

    /*
     * (2) ensures that the height of a tree which consists of only one node is 1.
     */
    if (!testerTree.addMovie(new Movie(2018, 6.0, "Flights"))) {
      return false;
    }
    int resultHeightOneNode = testerTree.height();
    int expectedHeightOneNode = 1;
    if (resultHeightOneNode != expectedHeightOneNode) {
      return false;
    }

    /*
     * (3) ensures that the height of a MovieTree with the following structure for instance, is 4.
     *       (*)
     *     /    \
     *  (*)      (*)
     *    \     /  \
     *    (*) (*)  (*)
     *             /
     *           (*)
     */


    if (!testerTree.addMovie(new Movie(2015, 8.5, "Grand Parents"))) {
      return false;
    }

    if (!testerTree.addMovie(new Movie(2018, 6.5, "Airplanes"))) {
      return false;
    }


    if (!testerTree.addMovie(new Movie(2017, 5.5, "Dogs"))) {
      return false;
    }

    if (!testerTree.addMovie(new Movie(2018, 6.0, "Yes"))) {
      return false;
    }

    if (!testerTree.addMovie(new Movie(2018, 8.5, "Cats"))) {
      return false;
    }

    if (!testerTree.addMovie(new Movie(2018, 7.5, "Earth"))) {
      return false;
    }

    int resultHeightSeventhNode = testerTree.height();
    int expectedHeightSeventhNode = 4;
    if (resultHeightSeventhNode != expectedHeightSeventhNode) {
      return false;
    }
    int expectedSize = 7;
    int resultSize = testerTree.size();
    if (expectedSize != resultSize) {
      return false;
    }


    return true;
  }

  /**
   * Checks for the correctness of MovieTree.getBestMovie() method.
   *
   * @return true when this test verifies a correct functionality, and false otherwise
   */
  public static boolean testGetBestMovie() {
    MovieTree testerTree = new MovieTree();
    try {
      Movie expectedGetBestBeforeAdd = null;
      Movie resultGetBestBeforeAdd = testerTree.getBestMovie();
      if (!expectedGetBestBeforeAdd.equals(resultGetBestBeforeAdd)) {
        return false;
      }
    } catch (NullPointerException e1) {

    } catch (Exception e2) {
      return false;
    }


    if (!testerTree.addMovie(new Movie(2018, 6.0, "Flights"))) {
      return false;
    }

    if (!testerTree.addMovie(new Movie(2015, 8.5, "Grand Parents"))) {
      return false;
    }

    if (!testerTree.addMovie(new Movie(2018, 6.5, "Airplanes"))) {
      return false;
    }

    if (!testerTree.addMovie(new Movie(2017, 5.5, "Dogs"))) {
      return false;
    }

    if (!testerTree.addMovie(new Movie(2018, 6.0, "Yes"))) {
      return false;
    }

    if (!testerTree.addMovie(new Movie(2018, 8.5, "Cats"))) {
      return false;
    }

    if (!testerTree.addMovie(new Movie(2018, 7.5, "Earth"))) {
      return false;
    }


    int resultHeightSeventhNode = testerTree.height();
    int expectedHeightSeventhNode = 4;
    if (resultHeightSeventhNode != expectedHeightSeventhNode) {
      return false;
    }

    int expectedSize = 7;
    int resultSize = testerTree.size();
    if (expectedSize != resultSize) {
      return false;
    }

    Movie expectedGetBestAfterAdd = new Movie(2018, 8.5, "Cats");
    Movie resultGetBestAfterAdd = testerTree.getBestMovie();
    if (!resultGetBestAfterAdd.equals(expectedGetBestAfterAdd)) {
      return false;
    }


    return true;
  }

  /**
   * Checks for the correctness of MovieTree.lookup() method. This test must consider at least 3
   * test scenarios. (1) Ensures that the MovieTree.lookup() method throws a NoSuchElementException
   * when called on an empty tree. (2) Ensures that the MovieTree.lookup() method returns an array
   * list which contains all the movies satisfying the search criteria of year and rating, when
   * called on a non empty movie tree with one match, and two matches and more. Vary your search
   * criteria such that the lookup() method must check in left and right subtrees. (3) Ensures that
   * the MovieTree.lookup() method throws a NoSuchElementException when called on a non-empty movie
   * tree with no search results found.
   *
   * @return true when this test verifies a correct functionality, and false otherwise
   */
  public static boolean testLookup() {

    /*
     * (1) Ensures that the MovieTree.lookup() method throws a NoSuchElementException when called on
     * an empty tree.
     */
    MovieTree testerTree = new MovieTree();
    try {
      ArrayList<Movie> lookUpArrayListone = testerTree.lookup(2018, 6.5);
    } catch (NoSuchElementException e1) {
      if (e1.getMessage() == null || e1.getMessage().length() == 0) {
        return false;
      }
    } catch (Exception e2) {
      return false;
    }

    /*
     * (2) Ensures that the MovieTree.lookup() method returns an array list which contains all the
     * movies satisfying the search criteria of year and rating, when called on a non empty movie
     * tree with one match, and two matches and more. Vary your search criteria such that the
     * lookup() method must check in left and right subtrees.
     */
    if (!testerTree.addMovie(new Movie(2018, 6.5, "Airplanes"))) {
      return false;
    }

    if (!testerTree.addMovie(new Movie(2018, 6.0, "Flights"))) {
      return false;
    }

    if (!testerTree.addMovie(new Movie(2018, 7.5, "Earth"))) {
      return false;
    }


    if (!testerTree.addMovie(new Movie(2017, 5.5, "Dogs"))) {
      return false;
    }

    if (!testerTree.addMovie(new Movie(2018, 6.0, "Yes"))) {
      return false;
    }

    if (!testerTree.addMovie(new Movie(2018, 8.5, "Cats"))) {
      return false;
    }

    ArrayList<Movie> expectedOneMovie = new ArrayList<Movie>();
    expectedOneMovie.add(new Movie(2017, 5.5, "Dogs"));

    if (!testerTree.lookup(2017, 5.5).equals(expectedOneMovie)) {
      return false;
    }

    ArrayList<Movie> expectedTwoMovie = new ArrayList<Movie>();
    expectedTwoMovie.add(new Movie(2018, 7.5, "Earth"));
    expectedTwoMovie.add(new Movie(2018, 8.5, "Cats"));
    if (!testerTree.lookup(2018, 7.5).equals(expectedTwoMovie)) {
      return false;
    }

    ArrayList<Movie> expectedMoreMovie = new ArrayList<Movie>();
    expectedMoreMovie.add(new Movie(2018, 6.5, "Airplanes"));
    expectedMoreMovie.add(new Movie(2018, 6.0, "Flights"));
    expectedMoreMovie.add(new Movie(2018, 6.0, "Yes"));
    expectedMoreMovie.add(new Movie(2018, 7.5, "Earth"));
    expectedMoreMovie.add(new Movie(2018, 8.5, "Cats"));
    if (!testerTree.lookup(2018, 6.0).equals(expectedMoreMovie)) {
      return false;
    }

    // not have corresponding movie
    try {
      testerTree.lookup(2019, 6.0);
    } catch (NoSuchElementException e1) {
      if (e1.getMessage() == null || e1.getMessage().length() == 0) {
        return false;
      }
    } catch (Exception e2) {
      return false;
    }

    return true;
  }

  /**
   * Calls the test methods
   *
   * @param args input arguments if any
   */
  public static void main(String[] args) {
    System.out.println(testAddMovieToStringSize());
    System.out.println(testContains());
    System.out.println(testHeight());
    System.out.println(testGetBestMovie());
    System.out.println(testLookup());
  }

}
