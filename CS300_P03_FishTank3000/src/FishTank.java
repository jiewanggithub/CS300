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

import processing.core.PApplet;
import java.util.Random;
import java.util.ArrayList;
import java.io.File;
import processing.core.PImage;

/**
 * This is a class called FishTank, which will create many fishes as the user want. Also, the fishes
 * can swim from left to right or right to left. The user also can remove the fishes from the fish
 * tank.
 * 
 * @author Jie Wang
 * 
 */
public class FishTank extends PApplet {

  private PImage backgroundImage; // PImage object which represents the background image
  protected ArrayList<TankListener> objects; // list storing interactive objects
  protected Random randGen;

  public static void main(String[] args) {
    PApplet.main("FishTank");
    // TODO Auto-generated method stub

  }

  /**
   * This method set the background image to the size of 800 x 600
   */
  // sets the size of this PApplet to 800 width x 600 height
  @Override
  public void settings() {
    size(800, 600);
  }

  /**
   * This setup method defines initial environment properties such as screen size and loads the
   * background image and fonts as the program starts. It also initializes all data fields.
   */

  @Override
  public void setup() {
    // Set and display the title of the display window
    this.getSurface().setTitle("Fish Tank 3000");
    // Set the location from which images are drawn to CENTER
    this.imageMode(PApplet.CENTER);
    // Set the location from which rectangles are drawn.
    this.rectMode(PApplet.CORNERS);
    // rectMode(CORNERS) interprets the first two parameters of rect() method
    // as the location of one corner, and the third and fourth parameters as
    // the location of the opposite corner.
    // rect() method draws a rectangle to the display window

    this.focused = true; // Confirms that our Processing program is focused,
    // meaning that it is active and will accept mouse or keyboard input.

    // sets the text alignment to center
    this.textAlign(PApplet.CENTER, PApplet.CENTER);

    // load the background image and store the loaded image to backgroundImage
    // Note that you can call the loadImage() method directly (this.loadImage())
    backgroundImage = this.loadImage("images/background.png");

    // create an empty array list of objects
    objects = new ArrayList<TankListener>();

    // set randGen to the reference of a new Random objects
    randGen = new Random();

    TankObject.setProcessing(this);

    // declares 4 decoration objects including flower, log, shell, and ship.
    TankObject flower = new TankObject(430, 60, "images" + File.separator + "flower.png");

    TankObject log = new TankObject(580, 470, "images" + File.separator + "log.png");

    TankObject shell = new TankObject(65, 520, "images" + File.separator + "shell.png");

    TankObject ship = new TankObject(280, 535, "images" + File.separator + "ship.png");

    // add the the decorations to the Arraylist objects
    objects.add(ship);
    objects.add(flower);
    objects.add(log);
    objects.add(shell);

    // creating two black fishes object and add them to the objects arraylist
    BlackFish black1 = new BlackFish(log, flower);
    BlackFish black2 = new BlackFish(shell, flower);
    objects.add(black1);
    objects.add(black2);

    // creating four button objects and add them to the objects arraylist
    Button.setProcessing(this);
    AddBlueFishButton blueButton = new AddBlueFishButton(43, 16);
    AddOrangeFishButton orangeButton = new AddOrangeFishButton(129, 16);
    AddYellowFishButton yellowButton = new AddYellowFishButton(215, 16);
    ClearTankButton clearButton = new ClearTankButton(301, 16);

    objects.add(clearButton);
    objects.add(yellowButton);
    objects.add(orangeButton);
    objects.add(blueButton);
  }

  /**
   * This draw() method continues draws and updates the application display window
   */

  @Override
  public void draw() {
    // TODO clear the display window by drawing the background image
    this.image(backgroundImage, this.width / 2, this.height / 2);
    // TODO traverse the objects list and draw each of the objects to this display window
    for (int index = 0; index < objects.size(); index++) {
      objects.get(index).draw();

    }

  }

  /**
   * This method called each time the user presses the mouse
   */
  @Override
  public void mousePressed() {
    // TODO traverse the objects list and call mousePressed method
    // of the first object being clicked in the list
    for (int index = 0; index < objects.size(); index++) {
      if (objects.get(index).isMouseOver()) {
        objects.get(index).mousePressed();
      }

    }

  }

  /**
   * This mouseReleased method is a callback method called each time the mouse is released
   */

  @Override
  public void mouseReleased() {

    // TODO traverse the objects list and call each object's mouseReleased() method
    for (int index = 0; index < objects.size(); index++) {
      objects.get(index).mouseReleased();

    }
  }

  /**
   * 
   * This addObject method add new instance of ThanListener passed as input to the objects
   * arraylist.
   * 
   * @param object the new TankListenre object that will be added to the objects arraylist
   */

  public void addObject(TankListener object) {
    objects.add(object);


  }

  /**
   * This method clears all of the instances of the class Fish from this tank
   */

  public void clear() {
    for (int index = 0; index < objects.size(); index++) {
      if (objects.get(index) instanceof Fish) {
        objects.remove(index);
        index--;
      }
    }

  }

  /**
   * This keyPressed methods each time the user presses a key
   */

  @Override
  public void keyPressed() {
    switch (Character.toUpperCase(TankObject.tank.key)) {
      // if the user press the key 'o', the tank will appear a new orangeFish
      case 'O':
        Fish orangeFish = new Fish();
        objects.add(orangeFish);
        break;
      // if the user press the key 'y', the tank will appear a new yellow Fish
      case 'Y':
        Fish yellowFish = new Fish(2, "images" + File.separator + "yellow.png");
        objects.add(yellowFish);
        break;
      // if the user press the key 'r' and the mouse is over a the fish object, it
      // disappear from the tank.
      case 'R':
        for (int index = 0; index < objects.size(); index++) {
          if (objects.get(index) instanceof Fish && objects.get(index).isMouseOver()) {
            objects.remove(index);
            break;

          }

        }
        break;
      // if the user press the key 's', then the fishes in the tank will start to swim
      case 'S':

        for (int index = 0; index < objects.size(); index++) {
          if (objects.get(index) instanceof Fish) {
            Fish startSwim = (Fish) objects.get(index);
            startSwim.startSwimming();


          }
        }
        break;
      // if the user press the key 'x', then the fishes in the tank will stop to swim
      case 'X':
        for (int index = 0; index < objects.size(); index++) {
          if (objects.get(index) instanceof Fish) {
            Fish stopSwim = (Fish) objects.get(index);
            stopSwim.stopSwimming();

          }
        }
        break;
      // if the user press the key 'c', then all fishes in the tank will be removed
      case 'C':
        clear();
        break;
      // if the suer press the key 'b', then the new blue fish will be added to the tank
      case 'B':
        BlueFish blueFish = new BlueFish();
        objects.add(blueFish);
        break;

    }


  }


}
