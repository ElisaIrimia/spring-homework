package week_8;
import java.util.LinkedHashMap;
import java.util.Iterator;
import java.util.Map;

public class Ex3 {

    public static void main(String[] args) {

        LinkedHashMap<String, String> visitors = new LinkedHashMap<>();

        visitors.put("User101", "09:00");
        visitors.put("User205", "09:05");
        visitors.put("User333", "09:10");
        visitors.put("User404", "09:15");

        visitors.put("User505", "09:20");

        System.out.println("Login History:");
        for (Map.Entry<String, String> entry : visitors.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }


        Iterator<String> iterator = visitors.keySet().iterator();

        if (iterator.hasNext()) {
            String firstUser = iterator.next();
            visitors.remove(firstUser);

            System.out.println("\nRemoved first user: " + firstUser);
        }


        System.out.println("\nUpdated Login History:");
        System.out.println(visitors);

        System.out.println("\nIs collection empty? " + visitors.isEmpty());
    }
}