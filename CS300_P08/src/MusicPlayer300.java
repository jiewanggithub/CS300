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

import java.io.FileNotFoundException;
import java.util.Scanner;
import java.io.File;

/**
 * A linked-queue based music player which plays Actual Music Files based on keyboard input in an
 * interactive console method. This music player can load playlists of music or add individual song
 * files to the queue.
 */
public class MusicPlayer300 {
    private String filterArtist;
    //The artist to play if filterPlay is true; should be null otherwise

    private boolean filterPlay;
    //Whether the current playback mode should be filtered by artist; false by default

    private Playlist playlist;
    //The current playlist of Songs

    /**
     * Creates a new MusicPlayer300 with an empty playlist
     */
    public MusicPlayer300() {
        playlist = new Playlist();
        filterPlay = false;
        filterArtist = null;
    }

    /**
     * Stops any song that is playing and clears out the playlist
     */
    public void clear() {
        while (!playlist.isEmpty()) {
            if (playlist.peek().isPlaying()) {
                playlist.peek().stop();
            }
            playlist.dequeue();
        }
    }

    /**
     * Loads a playlist from a provided file, skipping any individual songs which cannot be loaded.
     * Note that filenames in the provided files do NOT include the audio directory, and will need
     * that added before they are loaded. Print "Loading" and the song's title in quotes before you
     * begin loading a song, and an "X" if the load was unsuccessful for any reason.
     *
     * @param file - the File object to load
     * @throws FileNotFoundException - if the playlist file cannot be loaded
     */
    public void loadPlaylist(File file) throws FileNotFoundException {
        Scanner scnr = new Scanner(file);

        while (scnr.hasNextLine()) {
            try {
                String[] info = scnr.nextLine().split(",");
                Song song = new Song(info[0], info[1], "./audio/" + info[2]);
                System.out.println("Loading" + song.getTitle());
                playlist.enqueue(song);
            } catch (Exception e) {
                System.out.println("X");
            }
        }
    }

    /**
     * Loads a single song to the end of the playlist given the title, artist, and filepath.
     * Filepaths for P08 must refer to files in the audio directory.
     *
     * @param title    - the title of the song
     * @param artist   - the artist of this song
     * @param filepath - the full relative path to the song file, begins with the "audio" directory
     *                 for P08
     * @throws IllegalArgumentException - if the song file cannot be read
     */
    public void loadOneSong(String title, String artist, String filepath)
        throws IllegalArgumentException {
        try {
            Song song = new Song(title, artist, filepath);
            playlist.enqueue(song);

        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Unable to load that song");
        }
    }

    /**
     * Provides a string representation of all songs in the current playlist
     *
     * @return a string representation of all songs in the current playlist
     */
    public String printPlaylist() {
        return playlist.toString();
    }

    /**
     * Creates and returns the menu of options for the interactive console program.
     *
     * @return the formatted menu String
     */
    public String getMenu() {
        return "[A <filename>] to enqueue a new song file to the end of this playlist\n"
            + "[F <filename>] to load a new playlist from the given file\n"
            + "[L] to list all songs in the current playlist\n"
            + "[P] to start playing ALL songs in the playlist from the beginning\n"
            + "[P -t <Title>] to play all songs in the playlist starting from <Title>\n"
            + "[P -a <Artist>] to start playing only the songs in the playlist by Artist\n"
            + "[N] to play the next song\n" + "[Q] to stop playing music and quit the program";
    }

    /**
     * Stops playback of the current song (if one is playing) and advances to the next song in the
     * playlist.
     *
     * @throws IllegalStateException - if the playlist is null or empty, or becomes empty at any
     *                               time during this method
     */
    public void playNextSong() throws IllegalStateException {
        if (playlist == null || playlist.isEmpty()) {
            throw new IllegalStateException("No songs left :(");
        }

        if (playlist.peek().isPlaying()) {
            playlist.peek().stop();
        }
        playlist.dequeue();
        if (playlist.isEmpty())
            throw new IllegalStateException("No songs left :(");
        while (filterPlay && !playlist.peek().getArtist().equals(filterArtist)) {
            playlist.dequeue();
            if (playlist.isEmpty())
                throw new IllegalStateException("No songs left :(");
        }
        playlist.peek().play();
        try {
            Thread.sleep(1000);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    /**
     * Interactive method to display the MusicPlayer300 menu and get keyboard input from the user.
     *
     * @param in - a Scanner hooked up to System.in.
     */
    public void runMusicPlayer300(Scanner in) {
        boolean terminate = false; //default to false, true when user presses Q
        String filePath;
        String title;
        String artist;
        do {
            System.out.println("Enter one of the following options:");
            System.out.println(getMenu());
            System.out.println(">");

            switch (in.next()) {
                case "A":
                    filePath = in.nextLine().trim();
                    System.out.println(filePath);
                    System.out.println("Title: ");
                    title = in.nextLine();
                    System.out.println("Artist: ");
                    artist = in.nextLine();
                    try {
                        loadOneSong(title, artist, filePath);
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                        continue;
                    }
                    break;
                case "F":
                    filePath = in.nextLine().trim();
                    System.out.println(filePath);
                    try {
                        loadPlaylist(new File(filePath));
                    } catch (FileNotFoundException e) {
                        System.out.println("File not found");
                    }
                    break;
                case "L":
                    System.out.println(printPlaylist());
                    break;
                case "P":
                    String[] info = in.nextLine().split(",");
                    if (info[0].isBlank()) {
                        try {
                            playlist.peek().play();
                        }
                        catch(NullPointerException e){
                            System.out.println("No songs left :(");
                            break;
                        }
                        while (true) {
                            try {
                                playNextSong();
                            } catch (IllegalStateException e) {
                                System.out.println(e.getMessage());
                                break;
                            }
                        }
                    } else if (info[0].trim().equals("-a")) {
                        filterPlay = true;
                        filterArtist = info[1];
                        playNextSong();
                    } else if (info[0].trim().equals("-t")) {
                        String filterTitle = info[1];
                        while (!playlist.isEmpty()) {
                            if (playlist.peek().getTitle().equals(filterTitle)) {
                                try {
                                    playNextSong();
                                } catch (Exception e) {
                                    System.out.println(e.getMessage());
                                }
                            } else {
                                playlist.dequeue();
                            }
                        }
                        System.out.println("No songs left :(");
                    }
                    break;
                case "N":
                    try {
                        playNextSong();
                    } catch (IllegalStateException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case "Q":
                    clear();
                    System.out.println("Goodbye!");
                    terminate = true;
                    break;
                default:
                    System.out.println("Instruction not valid");
            }
        } while (!terminate);
    }

    /**
     * main method to initialize the MusicPlayer300
     *
     * @param args - not required
     */
    public static void main(String[] args) {
        MusicPlayer300 play = new MusicPlayer300();
        Scanner scnr = new Scanner(System.in);
        play.runMusicPlayer300(scnr);
    }
}
