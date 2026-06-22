package week_8;

import java.util.LinkedHashSet;
import java.util.Set;

public class Ex6 {

    public static void main(String[] args) {

        Set<String> playlist = new LinkedHashSet<>();

        playlist.add("Escapism");
        playlist.add("Rockstar");
        playlist.add("Thank God");
        playlist.add("Obsesion");

        boolean added = playlist.add("Escapism");


        if (!added) {
            System.out.println("Melodia deja exista in playlist.");
        }


        System.out.println("\nWorkout Mix Playlist:");

        for (String song : playlist) {
            System.out.println(song);
        }


        playlist.clear();


        System.out.println("\nPlaylist cleared.");
        System.out.println("Empty Playlist " + playlist.isEmpty());
    }
}