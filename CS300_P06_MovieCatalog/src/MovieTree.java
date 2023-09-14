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
 * This class is used create a binary tree to store movie, and used to determine the attributes of
 * the movie binary tree, including height, size.
 * <p>
 * Meanwhile, the methods in this class also allow to search movie and change the movie BST to
 * String value. There are lots of functions in the classes be determined.
 *
 * @author Jie Wang
 * @author Sirui Li
 */
public class MovieTree {
  private BSTNode<Movie> root;
  // root of this movie BST (binary search tree)

  private int size;
  // size of this movie tree

  /**
   * Checks whether this binary search tree (BST) is empty
   *
   * @return true if this MovieTree is empty, false otherwise
   */
  public boolean isEmpty() {
    return size == 0 && root == null;
    /*
     * if the size is zero, and root is null. Then the MovieTree is empty
     */

  }

  /**
   * Returns the number of movies stored in this BST.
   *
   * @return the size of this MovieTree
   */
  public int size() {
    return this.size;
    // return the size of the MovieTree

  }


  /**
   * Adds a new movie to this MovieTree
   *
   * @param newMovie a new movie to add to this BST.
   * @return true if the newMovie was successfully added to this BST, and returns false if there is
   * a match with this movie already stored in this BST.
   */
  public boolean addMovie(Movie newMovie) {
    if (isEmpty()) {
      // Add newMovie to an empty MovieTree

      this.root = new BSTNode<Movie>(newMovie);
      size++;
      return true;

    } else {
      // Add newMovie to an non-empty MovieTree

      if (addMovieHelper(newMovie, root)) {
        size++;
        return true;
      }
    }
    return false;
  }

  /**
   * Recursive helper method to add a new movie to a MovieTree rooted at current.
   *
   * @param current  The "root" of the subtree we are inserting new movie into.
   * @param newMovie The movie to be added to a BST rooted at current.
   * @return true if the newMovie was successfully added to this MovieTree, false otherwise
   */
  protected static boolean addMovieHelper(Movie newMovie, BSTNode<Movie> current) {

    // base case 1, it belongs in the left subtree
    if (newMovie.compareTo(current.getData()) < 0 && current.getLeft() == null) {
      // if correct location and space to insert

      BSTNode<Movie> newNode = new BSTNode<Movie>(newMovie);
      current.setLeft(newNode);
      // make the new node the left child

      return true;
    }

    // base case 2 it belongs in the right subtree
    if (newMovie.compareTo(current.getData()) > 0 && current.getRight() == null) {
      // if correct location and space to insert

      BSTNode<Movie> newNode = new BSTNode<Movie>(newMovie);
      current.setRight(newNode);
      // make the new node the right child

      return true;
    }

    // base case 3
    if (newMovie.equals(current.getData())) {
      return false;
    }

    // recursive case
    boolean toReturn;
    if (newMovie.compareTo(current.getData()) < 0) {
      // determine where should go

      toReturn = addMovieHelper(newMovie, current.getLeft());
    } else {
      toReturn = addMovieHelper(newMovie, current.getRight());
    }
    return toReturn; // A default return statement added to let this code compile.
  }

  /**
   * Returns a String representation of all the movies stored within this BST in the increasing
   * order, separating by a newline "\n". For instance
   * <p>
   * "[(Year: 1988) (Rate: 7.0) (Name: Light Years)]" + "\n" + "[(Year: 2015) (Rate: 6.5) (Name:
   * Cinderella)]" + "\n"
   *
   * @return a String representation of all the movies stored within this BST sorted in an
   * increasing order with respect to the result of Movie.compareTo() method (year, rating,
   * name). Returns an empty string "" if this BST is empty.
   */
  @Override
  public String toString() {
    return toStringHelper(root);
  }

  /**
   * Recursive helper method which returns a String representation of the BST rooted at current. An
   * example of the String representation of the contents of a MovieTree is provided in the
   * description of the above toString() method.
   *
   * @param current reference to the current movie within this BST (root of a subtree)
   * @return a String representation of all the movies stored in the sub-tree rooted at current in
   * increasing order with respect to the result of Movie.compareTo() method (year, rating,
   * name). Returns an empty String "" if current is null.
   */
  protected static String toStringHelper(BSTNode<Movie> current) {
    // base case
    if (current == null) {
      return "";
    }
    if (current.getLeft() == null && current.getRight() == null) {
      return current.getData().toString() + "\n";
    }

    // recursive case
    String toReturn = "";
    if (current.getLeft() == null && current.getRight() != null) {
      toReturn = current.getData().toString() + "\n" + toStringHelper(current.getRight());
      // if there is nothing on the left, ignore it

    } else if (current.getRight() == null && current.getLeft() != null) {
      toReturn = toStringHelper(current.getLeft()) + current.getData().toString() + "\n";
      // if there is nothing on the Right, ignore it

    } else if (current.getLeft() != null && current.getRight() != null) {
      toReturn = toStringHelper(current.getLeft()) + current.getData().toString() + "\n"
          + toStringHelper(current.getRight());
      // both direction not null

    }

    return toReturn;

  }


  /**
   * Computes and returns the height of this BST, counting the number of NODES from root to the
   * deepest leaf.
   *
   * @return the height of this Binary Search Tree
   */
  public int height() {
    return heightHelper(root);
    // calling the helper method

  }

  /**
   * Recursive helper method that computes the height of the subtree rooted at current counting the
   * number of nodes and NOT the number of edges from current to the deepest leaf
   *
   * @param current pointer to the current BSTNode within a MovieTree (root of a subtree)
   * @return height of the subtree rooted at current
   */
  protected static int heightHelper(BSTNode<Movie> current) {

    // base case
    if (current == null) {
      return 0;
    }

    // recursive case
    int leftHeight = heightHelper(current.getLeft());
    int rightHeight = heightHelper(current.getRight());

    return 1 + Math.max(leftHeight, rightHeight);
    // count from the back

  }

  /**
   * Checks whether this MovieTree contains a movie given its name, production year, and rating.
   *
   * @param year   year of production of the movie to search
   * @param rating rating of the movie to search
   * @param name   name of the movie to search
   * @return true if there is a match with this movie in this BST, and false otherwise
   */
  public boolean contains(int year, double rating, String name) {
    return containsHelper(new Movie(year, rating, name), root);
    // check whether there is corresponding movie

  }

  /**
   * Recursive helper method to search wether there is a match with a given movie in the subtree
   * rooted at current
   *
   * @param target  a reference to a movie we are searching for a match in the BST rooted at
   *                current.
   * @param current "root" of the subtree we are checking whether it contains a match to target.
   * @return true if match found and false otherwise
   */
  protected boolean containsHelper(Movie target, BSTNode<Movie> current) {
    // base case
    if (current == null) {
      // reach the leaf, but there is no matching movie

      return false;
    } else if (target.equals(current.getData())) {
      return true;
    }
    // Recursive case
    else if (target.compareTo(current.getData()) < 0) {
      return containsHelper(target, current.getLeft());
    } else {
      return containsHelper(target, current.getRight());
    }

  }


  /**
   * Gets the best (maximum) movie in this BST
   *
   * @return the best (largest) movie (the most recent, highest rated, and having the largest name)
   * in this MovieTree, and null if this tree is empty.
   */
  public Movie getBestMovie() {
    if (root == null && size == 0) {
      // the tree is empty

      return null;
    }
    BSTNode<Movie> preCurrent = null;
    BSTNode<Movie> current = root;
    while (current != null) {
      preCurrent = current;
      current = current.getRight();
    }
    // the best movie will the the rightmost position

    return preCurrent.getData();
  }


  /**
   * Search for movies given the year and minimum rating as lookup key.
   *
   * @param year   production year of a movie
   * @param rating rating value of a movie
   * @return a list of movies whose year equals our lookup year key and having a rating greater or
   * equal to a given rating.
   * @throws NoSuchElementException with a descriptive error message if there is no Movie found in
   *           this BST having the provided year and a rating greater or equal to the provided
   *           rating
   */
  public ArrayList<Movie> lookup(int year, double rating) {

    ArrayList<Movie> movieList = new ArrayList<Movie>();
    // call lookupHelper given the year, rating, the root of this MovieTree and an empty arrayList)

    lookupHelper(year, rating, root, movieList);
    /*
     * If no match found by the lookupHelper throw a NoSuchElementException with a descriptive error
     * message
     */

    if (movieList.isEmpty()) {
      throw new NoSuchElementException("No search results.");
    } else {
      return movieList;
    }
    // else return the list of movies

  }

  /**
   * Recursive helper method to lookup the list of movies given their year of production and a
   * minimum value of rating
   *
   * @param year      the year we would like to search for a movie
   * @param rating    the minimum rating we would like to search for a movie
   * @param movieList an arraylist which stores the list of movies matching our search criteria
   *                  (exact year of production and having at least the provided rating) within the
   *                  subtree rooted at current
   * @param current   "root" of the subtree we are looking for a match to find within it.
   */
  protected void lookupHelper(int year, double rating, BSTNode<Movie> current,
                              ArrayList<Movie> movieList) {

    // base case
    if (current == null) {
      return;
    }

    // recursive case
    if (current.getData().getYear() == year && current.getData().getRating() >= rating) {
      movieList.add(current.getData());
    }
    // check whether the movie is matching

    lookupHelper(year, rating, current.getLeft(), movieList);
    lookupHelper(year, rating, current.getRight(), movieList);

  }
}
