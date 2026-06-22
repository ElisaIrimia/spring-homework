package week_11;

import java.util.List;
import java.util.stream.Collectors;

public class TextAnalyzer {

    public static void main(String[] args) {

        List<String> words = List.of(
                "ananas",
                "banana",
                "computer",
                "desktop",
                "dog",
                "programming",
                "java",
                "developer",
                "book"
        );


        System.out.println("Word List:");
        words.forEach(System.out::println);

        List<String> longWords = words.stream()
                .filter(word -> word.length() > 5)
                .collect(Collectors.toList());

        long count = longWords.size();

        System.out.println("\nWords longer than 5 characters:");
        longWords.forEach(System.out::println);

        System.out.println("\nCount: " + count);
    }
}