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


/**
 * A FIFO linked queue of SongNodes, conforming to our QueueADT interface.
 */
public class Playlist implements QueueADT<Song> {
    private SongNode first;
    //The current first song in the queue; the next one up to play (front of the queue)

    private SongNode last;
    //The current last song in the queue; the most-recently added one (back of the queue)

    private int numSongs;
    //The number of songs currently in the queue

    /**
     * Constructs a new, empty playlist queue
     */
    public Playlist() {
        first = null;
        last = null;
        numSongs = 0;
    }

    /**
     * Adds a new song to the end of the queue
     *
     * @param element the song to add to the Playlist
     */
    @Override public void enqueue(Song element) {
        SongNode newEnd = new SongNode(element);
        if (isEmpty()) {
            first = newEnd;
        } else {
            last.setNext(newEnd);
        }
        last = newEnd;
        numSongs++;
    }

    /**
     * Removes the song from the beginning of the queue
     *
     * @return the song that was removed from the queue, or null if the queue is empty
     */
    @Override public Song dequeue() {
        Song dequeued;
        if (isEmpty()) {
            dequeued = null;
        } else if (size() == 1) {
            dequeued = first.getSong();
            first = null;
            last = null;
            numSongs = 0;
        } else {
            dequeued = first.getSong();
            first = first.getNext();
            numSongs--;
        }
        return dequeued;
    }

    /**
     * Returns the song at the front of the queue without removing it
     *
     * @return the song that is at the front of the queue, or null if the queue is empty
     */
    @Override public Song peek() {
        if (isEmpty()) {
            return null;
        }
        return first.getSong();
    }

    /**
     * Returns true if and only if there are no songs in this queue
     *
     * @return true if this queue is empty, false otherwise
     */
    @Override public boolean isEmpty() {
        return numSongs == 0;
    }

    /**
     * true if this queue is empty, false otherwise
     *
     * @return the number of songs in this queue
     */
    @Override public int size() {
        return numSongs;
    }

    /**
     * Creates and returns a formatted string representation of this playlist, with the string
     * version of each song in the list on a separate line. For example: "He's A Pirate" (1:21) by
     * Klaus Badelt "Africa" (4:16) by Toto "Waterloo" (2:45) by ABBA "All I Want For Christmas Is
     * You" (4:10) by Mariah Carey "Sandstorm" (5:41) by Darude "Never Gonna Give You Up" (3:40) by
     * Rick Astley
     *
     * @return string representation of playlist
     */
    public String toString() {
        String list = "";
        int count = size();
        SongNode start = first;
        while (count > 0) {
            list = list.concat(start.getSong().toString() + "\n");
            start = start.getNext();
            count--;
        }
        return list;
    }
}
