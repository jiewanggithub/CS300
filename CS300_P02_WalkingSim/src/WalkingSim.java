import java.util.Random;
import java.io.File;
import processing.core.PImage;

/**
 * This class will create a few figures that will walk (or not) independently, and these figures are
 * clickable and sensitive to key presses.
 *
 *
 */
public class WalkingSim {

  private static Random randGen; // Random field
  private static int bgColor; // integer field to save a number that will represent a color
  private static PImage[] frames; // frames array to save 8 images
  private static Walker[] walkers; // walkers array to save Walker object

  /**
   * This main method will run the Utility application for simplifying the programs
   * 
   * @param args
   */
  public static void main(String[] args) {
    Utility.runApplication(); // starts the application

  }

  /**
   * This setup method will setup the programs images and objects for implementing them in rest of
   * the program
   */
  public static void setup() {
    randGen = new Random(); // initialize
    bgColor = randGen.nextInt(); // initialize
    frames = new PImage[Walker.NUM_FRAMES];
    for (int index = 0; index < Walker.NUM_FRAMES; index++) {
      frames[index] = Utility.loadImage("images" + File.separator + "walk-" + index + ".png");
    } // this for loop save the images in images folder to the array frames by index in order
    walkers = new Walker[8];

    int numberRandom = randGen.nextInt(8); // a random number between 0 - 7
    for (int i = 0; i <= numberRandom; i++) {
      walkers[i] = new Walker(randGen.nextInt(Utility.width()), randGen.nextInt(Utility.height()));
    }
  }

  /**
   * This draw method will draw the walkers images to the window with different color, setting the
   * walkers images to move from left to right by 3 pixels
   */
  public static void draw() {

    Utility.background(bgColor); // setting color
    for (int i = 0; i < walkers.length; i++) {
      if (walkers[i] != null) {
        if (walkers[i].isWalking()) { // walkers index is not null and let them moving if they are
          // walking
          walkers[i].setPositionX(walkers[i].getPositionX() + 3);
        }
        if (walkers[i].getPositionX() > 800) {
          walkers[i].setPositionX(0); // if the walker's x position disappeared from the window
          // then the walker will appear in the left again
        }
        Utility.image(frames[walkers[i].getCurrentFrame()], walkers[i].getPositionX(),
            walkers[i].getPositionY());
      }
    }

    for (int i = 0; i < walkers.length; i++) {
      if (walkers[i] != null && walkers[i].isWalking() == true) {
        walkers[i].update(); // update
      }

    }

  }

  /**
   * This isMouseOver method will check whether the mouse is over a specific walker image in the
   * window
   * 
   * @param walkers
   * @return true if the mouse is within valid range of x and y position, otherwise return false;
   */
  public static boolean isMouseOver(Walker walkers) {
    if (walkers.getPositionX() - frames[walkers.getCurrentFrame()].width / 2 < Utility.mouseX()
        && walkers.getPositionX() + frames[walkers.getCurrentFrame()].width / 2 > Utility.mouseX()
        && walkers.getPositionY() - frames[walkers.getCurrentFrame()].height / 2 < Utility.mouseY()
        && walkers.getPositionY() + frames[walkers.getCurrentFrame()].height / 2 > Utility .mouseY()) {
      return true;
    }
    return false;

  }

  /**
   * This method will change the walking condition of the walker image in the window, if the mouse
   * is over a walker image in the window, then the walking condition of the image will set to true
   */
  public static void mousePressed() {
    for (int i = 0; i < walkers.length; i++) {
      if (walkers[i] != null && isMouseOver(walkers[i])){
          System.out.println("Mouse is over a walker!");
          walkers[i].setWalking(true); // set to true if the mouse is over
          break;
      }
    }
  }

  /**
   * This keyPressed method will be sensitive the key pressing, if user press a or A, then there
   * will appear one more walker in the window, if user press s or S, then all moving walker will
   * stop walking from left to right in the window
   * 
   * @param type
   */
  public static void keyPressed(char type) {
    switch (type) {
      case 'A':
        for (int i = 0; i < walkers.length; i++) {
          if (walkers[i] == null) {
            walkers[i] =
                new Walker(randGen.nextInt(Utility.width()), randGen.nextInt(Utility.height()));
            break;
          }
        }
        break;
      case 'a':
        for (int i = 0; i < walkers.length; i++) {
          if (walkers[i] == null) {
            walkers[i] =
                new Walker(randGen.nextInt(Utility.width()), randGen.nextInt(Utility.height()));
            break;
          }
        }
        break;
      case 's':
        for (int i = 0; i < walkers.length; i++) {
          if (walkers[i] != null) {
            walkers[i].setWalking(false);
          }
        }
        break;
      case 'S':
        for (int i = 0; i < walkers.length; i++) {
          if (walkers[i] != null) {
            walkers[i].setWalking(false);
          }
        }
        break;
    }
  }
}
