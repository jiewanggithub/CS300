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
 * This Blue Fish class creates a new blue fish object with specific behavior
 * 
 * @author Jie Wang
 *
 */
public class BlueFish extends Fish {
  public BlueFish() {
    super(2, "images" + File.separator + "blue.png");
  }

  /**
   * This method specifies the behavior of blue fish if the fish is swimming
   */
  @Override
  public void swim() {
    super.setX(getX() - super.speed() % tank.width);
    if (super.getX() < 0) {
      super.setX(tank.width);

    }
  }
}
