//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title: Fish Tank with mutiple fishes and decorations
// Course: CS 300 Summer 2022
//
// Author: (Jie Wang)
// Email: (jwang2585@wisc.edu email address)
// Lecturer: (Michelle Jensen)
//
//////////////////// PAIR PROGRAMMERS COMPLETE THIS SECTION ///////////////////
//
// Partner Name: (YunFei Kan)
// Partner Email: ykan5@wisc.edu
// Partner Lecturer's Name: (JMichelle Jensen)
//
// VERIFY THE FOLLOWING BY PLACING AN X NEXT TO EACH TRUE STATEMENT:
// __yes_ Write-up states that pair programming is allowed for this assignment.
// __yes _ We have both read and understand the course Pair Programming Policy.
// ___yes We have registered our team prior to the team registration deadline.
//
///////////////////////// ALWAYS CREDIT OUTSIDE HELP //////////////////////////
/**
 * This ClearThanButton class wil clear all of the fish objects in the tank
 * 
 * @author Jie Wang
 *
 */
public class ClearTankButton extends Button {
  /**
   * Creating a clear button in the tank positioning at x and y
   * 
   * @param x x position of the clear button
   * @param y y position of the clear button
   */
  public ClearTankButton(float x, float y) {
    super("clear", x, y);

  }

  /**
   * If the mouse is pressed the clear button in the display window, then all of the fishes in the
   * tank will be cleared.
   */
  public void mousePressed() {
    tank.clear();
  }

}
