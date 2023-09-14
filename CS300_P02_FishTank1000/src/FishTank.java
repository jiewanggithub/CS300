//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title: (Fish Tank 1000)
// Course: CS 300 Summer 2022
//
// Author: (Jie Wang)
// Email: (jwnag2585@wisc.edu email address)
// Lecturer: (Michelle Jensen)
///////////////////////////////////////////////////////////////////////////////
import java.util.Random;
import processing.core.PApplet;
import processing.core.PImage;

/**
 * This is the class named Fish Tank 1000 that allows the user to add up to 8 fish to a fish tank,
 * and move them arbitrary within the display window using the mouse.
 *
 * @author Jie Wang
 *
 */
public class FishTank {

    public static void main(String[] args) {
        // starts the application
        Utility.startApplication();
    }

    // PApplet object that represents the graphic interface of the JunglePark application
    private static PApplet processing;
    // PImage object that represents the background image
    private static PImage backgroundImage;
    // perfect size array storing the different fish present in the fish tank. These fish can be of
    // different species.
    private static Fish[] fishes;
    // Generator of random numbers
    private static Random randGen;

    /**
     * This setup method defines the initial environment properties of this application including set
     * the capacity of the fishes array and randomize the position fish appears in the display window.
     *
     * @param processingObj a reference to the graphic display window of this application
     */
    public static void setup(PApplet processingObj) {
        processing = processingObj;
        backgroundImage = processing.loadImage("images/background.png");
        processing.image(backgroundImage, processing.width / 2, processing.height / 2);


        fishes = new Fish[8]; // set the capacity of fishes up to 8
        randGen = new Random();

    }

    /**
     * This draw method raws and updates the application display window. This callback method called
     * in an infinite loop. First, loading the background image by trace the path
     * "images/background.png", then draw the fish if the index in the array of fishes is not equal to
     * null
     */
    public static void draw() {

        // load the image of the background
        backgroundImage = processing.loadImage("images/background.png");
        processing.image(backgroundImage, processing.width / 2, processing.height / 2);

        for (int index = 0; index < fishes.length; index++) {
            if (fishes[index] != null) {
                fishes[index].draw();
            }
        }


    }

    /**
     * This isMouseOver method will check if the mouse is over a specific Fish whose reference is
     * provided as input parameter. Both instance method getPostionX and getPositionY give the center
     * position of the fishes. Calculating the valid range from left and right, then if the mouse
     * position is in a valid range, the method will return a true, vice versa.
     *
     * @param Fish reference to a specific fish
     * @return true if the mouse is over the specific Fish object (i.e. over the image of the Fish),
     *         false otherwise
     */
    public static boolean isMouseOver(Fish fish) {
        if ((fish.getPositionX() - (fish.getImage().width / 2.0) <= processing.mouseX)
            && (fish.getPositionX() + (fish.getImage().width / 2.0) >= processing.mouseX)
            && (fish.getPositionY() - (fish.getImage().height / 2.0) <= processing.mouseY)
            && (fish.getPositionY() + (fish.getImage().height / 2.0) >= processing.mouseY)) {
            return true;
        }


        return false;
    }

    /**
     * This method is a callback method called each time the user presses the mouse. If index of
     * fishes be dragged and the index of fishes not equal to null, then the index of fishes will
     * setDragging, then using the break to stop continuing setDragging of other index of fishes.
     */
    public static void mousePressed() {
        for (int index = 0; index < fishes.length; index++) {
            if (fishes[index] != null && isMouseOver(fishes[index])) {
                fishes[index].setDragging(true);
                break; // stop executing the loop
            }
        }
    }

    /**
     * This mouseRealeasesd method is a callback method called each time the mouse is released. It is
     * kind same as the method above. If the mouse is release then the fishes cannot follow the mouse
     * in the display window.
     */
    public static void mouseReleased() {
        for (int index = 0; index < fishes.length; index++) {
            if (fishes[index] != null)
                fishes[index].setDragging(false);
        }
    }

    /**
     * This keyPressed method is a Callback method called each time the user presses a key. If the
     * user press the key 'f' or 'F' key at the same time the index of fishes array is equal to null,
     * then the index of fishes will get both random x and y position, finally appearing in the
     * display window. If the user press the key 'r' or 'R' and the index of fishes is not equal to
     * null, the index of the fishes will be removed from the array fishes and the display window.
     */
    public static void keyPressed() {
        float xPosition;
        float yPosition;

        for (int index = 0; index < fishes.length; index++) {
            if (processing.key == 'f' || processing.key == 'F') { // if key f or F be pressed
                if (fishes[index] == null) {
                    xPosition = (float) randGen.nextInt(processing.width); // generate random X position
                    yPosition = (float) randGen.nextInt(processing.height); // generate random Y position
                    fishes[index] = new Fish(processing, xPosition, yPosition);
                    break;
                }
            }
            if (processing.key == 'r' || processing.key == 'R') { // if key r or R be pressed
                if (fishes[index] != null && isMouseOver(fishes[index])) { // condition to remove fishes
                    fishes[index] = null;
                }
            }
        }
    }
}
