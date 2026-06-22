package week_11;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class WhichIsTheNumber {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(5, 17, 47, 999, 32);

        Optional<Integer> max = numbers.stream()
                .max(Comparator.naturalOrder());

        max.ifPresent(value -> System.out.println("Maximum: " + value));
    }
}