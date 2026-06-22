package week_8;

import java.util.Iterator;
import java.util.TreeSet;

public class Ex5 {

    public static void main(String[] args) {

        TreeSet<Integer> scores = new TreeSet<>();

        scores.add(470);
        scores.add(100);
        scores.add(887);
        scores.add(300);

        System.out.println("Leaderboard Scores:");
        System.out.println(scores);

        System.out.println("Lowest score: " + scores.first());
        System.out.println("Highest score: " + scores.last());

        Iterator<Integer> iterator = scores.iterator();

        while (iterator.hasNext()) {
            int score = iterator.next();

            if (score < 150) {
                iterator.remove();
            }
        }

        System.out.println("Updated Scores:");
        System.out.println(scores);
    }
}