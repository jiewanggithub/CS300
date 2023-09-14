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
 * This BalckFish class extends the super Fish class. This class creates new objects of black fish.
 * And adding some specific behaviors to the black fishes created
 * 
 * @author Jie Wang
 *
 */
public class BlackFish extends Fish {
  private TankObject source;
  private TankObject destination;

  /**
   * This constructor creates a new black fish with speed of 2 and black fish file. Setting the
   * source decoration and destination decoration to the black fish
   * 
   * @param source
   * @param destination
   */
  public BlackFish(TankObject source, TankObject destination) {
    super(2, "images" + File.separator + "black.png");
    this.source = source;
    this.destination = destination;
  }

  /**
   * This method makes one speed move towards destination
   */
  public void moveTowardsDestination() {
    float dx = this.destination.getX() - super.getX();
    float dy = this.destination.getY() - super.getY();
    int d = (int) Math.sqrt(dx * dx + dy * dy);

    setX(super.getX() + (super.speed() * (this.destination.getX() - super.getX())) / d);
    setY(super.getY() + (super.speed() * (this.destination.getY() - super.getY())) / d);
  }

  /**
   * This method returns true if this black fish is over another tank object, and false otherwise
   * 
   * @param other the tank object
   * @return true if this black fish is over another tank object, and false otherwise
   */
  public boolean isOver(TankObject other) {
    float x1 = this.getX() - image.width / 2;
    float x2 = this.getX() + image.width / 2;
    float y1 = this.getY() - image.height / 2;
    float y2 = this.getY() + image.height / 2;

    float x3 = other.getX() - other.image.width / 2;
    float x4 = other.getX() + other.image.width / 2;
    float y3 = other.getY() - other.image.height / 2;
    float y4 = other.getY() + other.image.height / 2;

    if ((x1 > x4) || (x3 > x2) || (y1 > y4) || (y3 > y2)) {
      return false;
    }
    return true;
  }

  // Overrides Fish.swim() method
  /**
   * This method moves the fish towards its destination if destination is reached (meaning this fish
   * is over its destination, switch source and destination
   */
  @Override
  public void swim() {

    if (isOver(destination)) {
      TankObject temp = destination;
      destination = source;
      source = temp;

    }
    moveTowardsDestination();

  }
}
