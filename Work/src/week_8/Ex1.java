package week_8;

import java.util.HashMap;
import java.util.Map;

public class Ex1 {

    public static void main(String[] args) {
        Map<String, Double> stocks = new HashMap<>();

        stocks.put("AAPL", 555.5);
        stocks.put("GOOG", 3750.00);
        stocks.put("TSLA", 720.30);
        stocks.put("AMZN", 3459.10);
        stocks.put("MSFT", 699.99);

        stocks.put("AAPL", 555.5);

        if (stocks.containsKey("TSLA")) {
            System.out.println("TSLA exista in colectie.");
        } else {
            System.out.println("TSLA nu exista in colectie.");
        }

        System.out.println("Stock tickers:");

        for (String key : stocks.keySet()) {
            System.out.println(key);
        }
    }
}