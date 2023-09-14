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
 * This button class creates button tank objects to add fishes by pressing button in the display
 * window
 * 
 * @author Jie Wang
 *
 */
public class Button implements TankListener {
  private static final int WIDTH = 85; // Width of this Button
  private static final int HEIGHT = 32; // Height of this Button
  protected static FishTank tank; // PApplet object where this button will be displayed
  private float x; // x-position of this button in the display window
  private float y; // y-position of this button in the display window
  protected String label; // text/label which represents this button

  /**
   * THis methods creates a new Button at a given position within the display window // and sets its
   * label
   * 
   * @param label The text on the button
   * @param x     x position of the button
   * @param y     y position of the button
   */
  public Button(String label, float x, float y) {
    this.label = label;
    this.x = x;
    this.y = y;
  }


  /**
   * This method sets the PApplet display window
   * 
   * @param tank tank object that will displayed in the window
   */
  public static void setProcessing(FishTank tank) {
    Button.tank = tank;
  }

  /**
   * This method draws the color of the button, if it is pressed then I become dark grey. Otherwise,
   * it will be just grey. And draws the button (rectangle with a centered text)
   */
  @Override
  public void draw() {

    if (isMouseOver()) {
      tank.fill(100);

    } else
      tank.fill(200);

    // draw the button (rectangle with a centered text)
    tank.rect(x - WIDTH / 2.0f, y - HEIGHT / 2.0f, x + WIDTH / 2.0f, y + HEIGHT / 2.0f);
    tank.fill(0); // set the fill color to black
    tank.text(label, x, y); // display the text of the current button;


  }

  /**
   * This method print a text if the mouse is over a button
   */
  @Override
  public void mousePressed() {
    if (isMouseOver()) {
      System.out.print("A button was pressed");
    }
    // TODO Auto-generated method stub

  }

  /**
   * This method overrides mouseReleased method from the parent class
   */
  @Override
  public void mouseReleased() {

    // TODO Auto-generated method stub

  }

  /**
   * This method return true of false whether the mouse is overlap the button
   * 
   * @return true if the mouse is over the button, vice versa
   */
  @Override
  public boolean isMouseOver() {
    // TODO Auto-generated method stub
    return tank.mouseX >= x - WIDTH / 2 && tank.mouseX <= x + WIDTH / 2
        && tank.mouseY >= y - HEIGHT / 2 && tank.mouseY <= y + HEIGHT / 2;
  }

}
