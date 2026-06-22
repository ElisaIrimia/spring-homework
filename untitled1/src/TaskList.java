import java.util.*;

public class TaskList {
    public static void main(String[] args) {

        LinkedList<String> tasks = new LinkedList<>();
        tasks.addFirst("Task 1");
        tasks.addLast("Task 2");

        tasks.add("Task 3");
        tasks.add("Task 4");
        tasks.add("Task 5");

        tasks.removeFirst();


        tasks.add(1, "Urgent Task");

        tasks.push("Action 1");
        tasks.push("Action 2");
        tasks.push("Action 3");

        tasks.pop();

        Iterator<String> it = tasks.descendingIterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}