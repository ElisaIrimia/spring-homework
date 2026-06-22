package week_11;

import java.util.List;
import java.util.stream.Collectors;

public class StudentSorter {

    public static void main(String[] args) {

        List<String> students = List.of(
                "Zeus",
                "Mihai",
                "Andra",
                "Matei",
                "Cristian",
                "Elena",
                "Bianca"
        );

        System.out.println("Original student list:");
        students.forEach(System.out::println);

        List<String> sortedStudents = students.stream()
                .sorted()
                .collect(Collectors.toList());

        System.out.println("\nSorted student list:");
        sortedStudents.forEach(System.out::println);
    }
}