package week_11;

import java.util.List;
import java.util.stream.Collectors;

public class UsernameManager {

    public static void main(String[] args) {

        List<String> usernames = List.of(
                "Anca",
                "Mihai",
                "Gabriel",
                "Dominic",
                "Alexandru",
                "Bianca",
                "David",
                "Liviu"
        );

        System.out.println("Nume Originale:");
        System.out.println(usernames);

        List<String> cleanedUsernames = usernames.stream()
                .distinct()
                .filter(name -> name.length() >= 4)
                .map(String::toUpperCase)
                .sorted()
                .collect(Collectors.toList());

        System.out.println("\nProcessed usernames:");
        System.out.println(cleanedUsernames);
    }
}