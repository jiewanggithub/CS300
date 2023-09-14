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
import processing.core.PImage;

/**
 * This TankObjcets class implements the TankListener interface. Implementing the similarities of
 * tank Objects.
 * 
 * @author Jie Wang
 *
 */
public class TankObject implements TankListener {
  protected static FishTank tank; // PApplet object which represents
  // the display window
  protected PImage image; // image of this tank object
  private float x; // x-position of this tank in the display window
  private float y; // y-position of this tank in the display window
  private boolean isDragging; // indicates whether this tank object
  // is being dragged or not
  private static int oldMouseX; // old x-position of the mouse
  private static int oldMouseY;


  /**
   * This TankObject constructor load the imageFile and set the x and y position
   * of the new TankObject.
   * 
   * @param x             x position of the new tank object
   * @param y             y position of the new tank object
   * @param imageFileName file name of the new tan object
   */
  public TankObject(float x, float y, String imageFileName) {
    image = tank.loadImage(imageFileName);
    this.x = x;
    this.y = y;
    isDragging = false;
  }

  /**
   * This method sets the PApplet graphic display window for all TankObjects /**
   * 
   * @param tank PApplet object
   */
  public static void setProcessing(FishTank tank) {
    TankObject.tank = tank;
  }

  /**
   * This method moves this tank object with dx and dy
   * 
   * @param dx move to the x-position of this tank object
   * @param dy move to the y-position of this tank object
   */
  public void move(int dx, int dy) {
    x += dx;
    y += dy;
  }

  /**
   * This method returns the x-position of this tank object
   * 
   * @return returns the x-position of this tank object
   */
  public float getX() {
    return x;
  }

  /**
   * This method return the y-position of this tank object
   * 
   * @return returns the y-position of this tank object
   */
  public float getY() {
    return y;
  }

  /**
   * This method sets the x-position of this object
   * 
   * @param x x-position of this object
   */
  public void setX(float x) {
    this.x = x;
  }

  /**
   * This method sets the y-position of this object
   * 
   * @param y y-position of this object
   */
  public void setY(float y) {
    this.y = y;
  }

  /**
   * This method returns the image of this tank object
   * 
   * @return returns the image of this tank object
   */
  public PImage getImage() {
    return image;
  }


  /**
   * This is a getter of the isDragging field
   * 
   * @return true if this object is being dragged, false otherwise
   */
  public boolean isDragging() {
    return isDragging;
  }

  /**
   * This method starts dragging this tank object
   */
  public void startDragging() {
    oldMouseX = tank.mouseX;
    oldMouseY = tank.mouseY;
    this.isDragging = true;
  }

  /**
   * This method stops dragging this tank object
   */
  public void stopDragging() {
    this.isDragging = false;
  }

  /**
   * This method draw the fish tank object to the display windows
   */
  @Override
  public void draw() {
    if (isDragging) {
      int dx = tank.mouseX - oldMouseX;
      int dy = tank.mouseY - oldMouseY;
      move(dx, dy);
      oldMouseX = tank.mouseX;
      oldMouseY = tank.mouseY;
    }
    tank.image(image, x, y);
  }

  /**
   * This method set the fish tank object starting being dragged if the mouse is over the first
   * index of the objects
   */
  @Override
  public void mousePressed() {
    for (int index = 0; index < tank.objects.size(); index++) {
      if (tank.objects.get(index).isMouseOver()) {
        startDragging();

      }
    }

  }

  /**
   * This method set the fish tank object stopping being dragged if the mouse is over the first
   * index of the objects
   */
  @Override
  public void mouseReleased() {
    for (int index = 0; index < tank.objects.size(); index++) {
      if (tank.objects.get(index).isMouseOver()) {
        stopDragging();

      }
    }

  }

  /**
   * This method return true or false whether the mouse is over a image
   * 
   * @return true if the mouse is over the image, and false if the mouse is not over the image
   */
  @Override
  public boolean isMouseOver() {
    return tank.mouseX >= x - image.width / 2 && tank.mouseX <= x + image.width / 2
        && tank.mouseY >= y - image.height / 2 && tank.mouseY <= y + image.height / 2;


  }

}
