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
 * This AddOrangeFishButton class will create a new orange fish button to the display window
 * 
 * @author Jie Wang
 *
 */
public class AddOrangeFishButton extends Button {
  /**
   * This method creates a Add Orange button in the tank positioning x and y
   * 
   * @param x x position of the orange button
   * @param y y position of the orange button
   */
  public AddOrangeFishButton(float x, float y) {
    super("Add Orange", x, y);


  }

  /**
   * If the mouse press the button, then there will have a new orange fish in the tank
   */
  public void mousePressed() {
    Fish newOrange = new Fish();
    tank.objects.add(newOrange);
  }

}
