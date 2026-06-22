package week_8;
import java.util.TreeMap;

public class Ex2 {

    public static void main(String[] args) {

        TreeMap<String, String> contacts = new TreeMap<>();

        contacts.put("Maria", "134-687");
        contacts.put("Mihai", "555-444");
        contacts.put("Ana", "989-232");
        contacts.put("Marius", "721-543");
        contacts.put("Zeus", "876-464");

        System.out.println("Contactele in ordine alfabetica:");
        System.out.println(contacts);

        String firstPerson = contacts.firstKey();

        System.out.println("First person in directory: " + firstPerson);

        try {
            contacts.put(null, "000-000");
        } catch (NullPointerException e) {
            System.out.println("Null keys are NOT allowed in TreeMap.");
        }
    }
}