package week_8;

import java.util.ArrayList;
import java.util.List;

public class Ex8 {

    public static <E> void swapFirstAndLast(List<E> list) {

        if (list.size() < 2) {
            return;
        }

        E first = list.get(0);
        E last = list.get(list.size() - 1);


        list.set(0, last);
        list.set(list.size() - 1, first);
    }

    public static void main(String[] args) {

        List<String> names = new ArrayList<>();

        names.add("Ana");
        names.add("Mihai");
        names.add("Catalin");

        System.out.println("Before swap (Names): " + names);

        swapFirstAndLast(names);

        System.out.println("After swap (Names): " + names);
        List<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);

        System.out.println("\nBefore swap (Numbers): " + numbers);

        swapFirstAndLast(numbers);

        System.out.println("After swap (Numbers): " + numbers);
    }
}