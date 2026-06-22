package week_8;

import java.util.HashSet;
import java.util.Set;

public class Ex4 {

    public static void main(String[] args) {

        Set<String> guests = new HashSet<>();

        guests.add("Mihai");
        guests.add("Maria");
        guests.add("Andrei");
        guests.add("Ciprian");
        guests.add("Mihai"); // duplicate


        System.out.println("Lista invitati :");
        System.out.println(guests);

        if (guests.contains("Alice")) {
            System.out.println("Alice este pe lista pe invitati.");
        } else {
            System.out.println("Alice nu este pe lista pe invitati.");
        }


        System.out.println("Total invitati unici : " + guests.size());
    }
}