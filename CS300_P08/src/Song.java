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

import java.io.IOException;

/**
 * A representation of a single Song. Interfaces with the provided AudioUtility class, which uses
 * the javax.sound.sampled package to play audio to your computer's audio output device
 */
public class Song {
    private AudioUtility audioClip; //This song's AudioUtility interface to javax.sound.sampled
    private String artist; //The artist of this song
    private int duration; //The duration of this song in number of seconds
    private String title; //The title of this song

    /**
     * //Initializes all instance data fields according to the provided values
     *
     * @param title    the title of the song, set to empty string if null
     * @param artist   the artist of this song, set to empty string if null
     * @param filepath the full relative path to the song file, begins with the "audio" directory
     *                 for P08
     * @throws IllegalArgumentException if the song file cannot be read
     */
    public Song(String title, String artist, String filepath) throws IllegalArgumentException {
        try {
            audioClip = new AudioUtility(filepath);
        } catch (IOException e) {
            throw new IllegalArgumentException("The song file cannot be read.");
        }
        this.title = title;
        this.artist = artist;
        duration = audioClip.getClipLength();
    }

    /**
     * Tests whether this song is currently playing using the AudioUtility
     *
     * @return true if the song is playing, false otherwise
     */
    public boolean isPlaying() {
        return audioClip.isRunning();
    }

    /**
     * Accessor method for the song's title
     *
     * @return the title of this song
     */
    public String getTitle() {
        return title;
    }

    /**
     * Accessor method for the song's artist
     *
     * @return the artist of this song
     */
    public String getArtist() {
        return artist;
    }

    /**
     * Uses the AudioUtility to start playback of this song, reopening the clip for playback if
     * necessary
     */
    public void play() {
        if (!audioClip.isReadyToPlay()) {
            audioClip.reopenClip();
        }
        audioClip.startClip();
        System.out.println("Playing..." + this);
    }

    /**
     * Uses the AudioUtility to stop playback of this song
     */
    public void stop() {
        audioClip.stopClip();
    }

    /**
     * Creates and returns a string representation of this Song, for example: "Africa" (4:16) by
     * Toto The title should be in quotes, the duration should be split out into minutes and seconds
     * (recall it is stored as seconds only!), and the artist should be preceded by the word "by".
     * It is intended for this assignment to leave single-digit seconds represented as 0:6, for
     * example, but if you would like to represent them as 0:06, this is also allowed.
     *
     * @return a formatted string representation of this Song
     */
    public String toString() {
        String time;
        int minute = audioClip.getClipLength() / 60;
        int second = audioClip.getClipLength() % 60;
        time = " (" + minute + ":" + second + ") ";
        return "\"" + getTitle() + "\"" + time + "by " + getArtist();
    }
}
