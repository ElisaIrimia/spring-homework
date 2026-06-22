package week_11;

import java.util.List;
import java.util.Comparator;
import java.util.stream.Collectors;

public class SalesReport {

    public static void main(String[] args) {

        List<Integer> sales = List.of(3, 22, 7, 14, 65, 98);

        List<Integer> topSales = sales.stream()
                .filter(value -> value > 10)
                .map(value -> value * 2)
                .sorted(Comparator.reverseOrder())
                .limit(3)
                .collect(Collectors.toList());

        System.out.println("Original sales data: " + sales);
        System.out.println("Top processed values: " + topSales);
    }
}