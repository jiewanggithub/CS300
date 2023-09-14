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
 * This is a Fish class that extends the super class TankObject. Also, this class creates new Fishes
 * to the fish tank.
 * 
 * @author Jie Wang
 *
 */
public class Fish extends TankObject {
  private int speed;
  boolean isSwimming;

  /**
   * This Fish constructor creates a new fish objects with specific speed and fish name
   * 
   * @param speed             the speed of fish swimming
   * @param fishImageFileName the file name of fishes to be created
   * @throws IllegalArgumentException if the speed is a negative number then throws exception
   */
  public Fish(int speed, String fishImageFileName) throws IllegalArgumentException {
    // random the position of fishes
    super((float) tank.randGen.nextInt(tank.width), (float) tank.randGen.nextInt(tank.height),
        fishImageFileName);
    this.speed = speed;
    if (speed <= 0)
      // throw IllegalArgumentException if the speed of fish is a negtaive number
      throw new IllegalArgumentException("Warning: speed cannot be negative");


  }

  /**
   * This Fish constructor creates a new orange fish in the fish tank with speed of 5 and file named
   * orange.png
   */
  public Fish() {
    this(5, "images" + File.separator + "orange.png");



  }


  /**
   * This draw() method implemented in the parent class. This method sets the position of this fish
   * to follow the mouse moves if it is dragging, calls its swim() method if it is swimming, and
   * draws it to the display window.
   */
  @Override
  public void draw() {
    super.draw();
    // specific behavior of fishes
    if (isSwimming()) {
      swim();
    }


  }


  /**
   * This method checks whether this fish is swimming
   * 
   * @return isSwimming
   */
  public boolean isSwimming() {
    return isSwimming;

  }

  /**
   * This method starts swimming the fish, setting the boolean type of isSwimming to true
   */
  public void startSwimming() {
    this.isSwimming = true;


  }

  /**
   * This method stops swimming the fish, setting the boolean type of isSwimming to false
   */
  public void stopSwimming() {
    this.isSwimming = false;
  }

  /**
   * This method stops the speed of this fish
   * 
   * @return speed
   */
  public int speed() {
    return speed;
  }

  /**
   * This method moves horizontally the fish one speed step from left to right
   */
  public void swim() {

    setX((getX() + speed) % tank.width);

  }



}
