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
 * This AddBlueFishButton class will creates a new Add Blue button to the display window
 * 
 * @author Jie Wang
 *
 */
public class AddBlueFishButton extends Button {
  /**
   * This method creates a new blue fish button to the tank
   * 
   * @param x x position of the blue fish button
   * @param y y position of the blue fish button
   */
  public AddBlueFishButton(float x, float y) {

    super("Add Blue", x, y);
    // TODO Auto-generated constructor stub
  }

  /**
   * If the mouse press the ad blue fish button then new blue fish creates
   */
  public void mousePressed() {
    BlueFish newBlue = new BlueFish();
    tank.objects.add(newBlue);
  }



}
