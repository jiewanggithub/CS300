//////////////// FILE HEADER (INCLUDE IN EVERY FILE) //////////////////////////
//
// Title:    P08 Music Player
// Course:   CS 300 Fall 2022
//
// Author:   Shuyi Li
// Email:    sli857@wisc.edu
// Lecturer: Mouna Kacem
//
////////////////////// PAIR PROGRAMMERS COMPLETE THIS SECTION ///////////////////
////
//// Partner Name:    Xuexuan Wang
//// Partner Email:   xwang2568@wisc.edu
//// Partner Lecturer's Name: Mouna Kacem
////
//// VERIFY THE FOLLOWING BY PLACING AN X NEXT TO EACH TRUE STATEMENT:
////   __x_ Write-up states that pair programming is allowed for this assignment.
////   __x_ We have both read and understand the course Pair Programming Policy.
////   __x_ We have registered our team prior to the team registration deadline.
////
///////////////////////// ALWAYS CREDIT OUTSIDE HELP //////////////////////////
//
// Persons:         none
// Online Sources:  none
//
///////////////////////////////////////////////////////////////////////////////

import java.io.File;
import java.io.IOException;

/**
 * This class provides tester methods for methods from all classes in Project Music Player 300
 */
public class MusicPlayerTester {
    /**
     * This method tests the functions of Song constructor
     *
     * @return true if it works correctly, false otherwise
     */
    public static boolean testSongConstructor() {
        boolean right1 = true;
        boolean right2 = true;
        boolean right3 = true;

        //case 1: invalid file name
        {
            try {
                Song song1 = new Song("song1", "David", ".");
                right1 = false;
            } catch (IllegalArgumentException ignored) {
            } catch (Exception e) {
                right1 = false;
            }
        }

        //case 2: valid input<1>
        {
            Song song2 = new Song("song2", "David", "audio" + File.separator + "1.mid");
            try {
                AudioUtility util = new AudioUtility("audio/1.mid");
                int minute = util.getClipLength() / 60;
                int second = util.getClipLength() % 60;
                String time = " (" + minute + ":" + second + ") ";
                String expected = "\"" + song2.getTitle() + "\"" + time + "by " + song2.getArtist();
                if (!song2.toString().equals(expected)) {
                    right2 = false;
                }
            } catch (Exception e) {
                right2 = false;
            }
        }

        //case 3: valid input<2>
        {
            Song song3 = new Song("song3", "Toto", "audio" + File.separator + "toto-africa.mid");
            try {
                AudioUtility util = new AudioUtility("audio/toto-africa.mid");
                int minute = util.getClipLength() / 60;
                int second = util.getClipLength() % 60;
                String time = " (" + minute + ":" + second + ") ";
                String expected = "\"" + song3.getTitle() + "\"" + time + "by " + song3.getArtist();
                if (!song3.toString().equals(expected)) {
                    right3 = false;
                }

            } catch (Exception e) {
                right3 = false;
            }
        }
        return right1 && right2 && right3;
    }

    /**
     * This method tests the functions of play()
     *
     * @return true if it works correctly, false otherwise
     */
    public static boolean testSongPlayback() {
        try {
            Song test = new Song("test1", "hobbes", "audio/1.mid");
            test.play();
            Thread.sleep(1000);
            if (!test.isPlaying()) {
                System.out.println("testSongPlayback e1");
                return false;
            }
            test.stop();
            if (test.isPlaying()) {
                System.out.println("testSongPlayback e2");
                return false;
            }

        } catch (Exception e) {
            System.out.println("error");
            return false;
        }
        return true;
    }

    /**
     * This method tests the functions of SongNode Constructors, getNext(), setNext(), getSong()
     *
     * @return true if it works correctly, false otherwise
     */
    public static boolean testSongNode() {
        boolean right1 = true;
        boolean right2 = true;
        boolean right3 = true;
        Song song1 = new Song("song1", "David", "audio/1.mid");
        Song song2 = new Song("song2", "David", "audio/2.mid");
        Song song3 = new Song("song3", "David", "audio/3.mid");
        try {
            SongNode node1 = new SongNode(song1);
            SongNode node2 = new SongNode(song2, node1);
            if (!node1.getSong().equals(song1) || node1.getNext() != null) {
                right1 = false;
            }
            if (!node2.getSong().equals(song2) || !node2.getNext().equals(node1)) {
                right2 = false;
            }
            SongNode node3 = new SongNode(song3);
            node1.setNext(node3);
            if (!node1.getNext().equals(node3)) {
                right3 = false;
            }
            return right1 && right2 && right3;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * This method tests the functions of enqueue()
     *
     * @return true if it works correctly, false otherwise
     */
    public static boolean testEnqueue() {
        boolean right = true;
        Song song1 = new Song("song1", "David", "audio/1.mid");
        Song song2 = new Song("song2", "David", "audio/2.mid");
        Song song3 = new Song("song3", "David", "audio/3.mid");
        Playlist list = new Playlist();
        //add first song
        list.enqueue(song1);
        if (!list.peek().equals(song1) || list.size() != 1) {
            right = false;
        }
        //add second song
        list.enqueue(song2);
        if (!list.peek().equals(song1) || list.size() != 2) {
            right = false;
        }
        //add third song
        list.enqueue(song3);
        if (!list.peek().equals(song1) || list.size() != 3) {
            right = false;
        }

        return right;
    }

    /**
     * This method tests the functions of dequeue()
     *
     * @return true if it works correctly, false otherwise
     */
    public static boolean testDequeue() {
        boolean right = true;
        Song song1 = new Song("song1", "David", "audio/1.mid");
        Song song2 = new Song("song2", "David", "audio/2.mid");
        Song song3 = new Song("song3", "David", "audio/3.mid");
        Playlist list = new Playlist();
        //make a playlist of 3 songs
        list.enqueue(song1);
        list.enqueue(song2);
        list.enqueue(song3);

        //first dequeue
        list.dequeue();
        if (!list.peek().equals(song2) || list.size() != 2) {
            right = false;
        }

        //second dequeue
        list.dequeue();
        if (!list.peek().equals(song3) || list.size() != 1) {
            right = false;
        }

        //third dequeue
        list.dequeue();
        if (!list.isEmpty()) {
            right = false;
        }
        return right;
    }

    /**
     * main method to call each tester method
     *
     * @param args not requited
     */
    public static void main(String[] args) {
        System.out.println(testSongConstructor());
        System.out.println(testSongPlayback());
        System.out.println(testSongNode());
        System.out.println(testEnqueue());
        System.out.println(testDequeue());
    }
}
