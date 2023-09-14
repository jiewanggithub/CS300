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
import java.io.File;

/**
 * This AddYellowFishButton class will add a yellow fish button to the display window
 * 
 * @author Jie Wang
 *
 */
public class AddYellowFishButton extends Button {

  /**
   * This method creates a button called Add Yellow, and positioning the button at x and y
   * 
   * @param x x position of the new button
   * @param y y position of the new button
   */
  public AddYellowFishButton(float x, float y) {
    super("Add Yellow", x, y);
    // TODO Auto-generated constructor stub

  }

  /**
   * If mouse press the button in the display window, then there will have a new yellow fish in the
   * tank
   */
  public void mousePressed() {
    Fish newYellow = new Fish(2, "images" + File.separator + "yellow.png");
    tank.objects.add(newYellow);
  }

}
