import java.util.*;

public class UndoOperation {
    public static void main(String[] args) {

        Stack<String> actions = new Stack<>();

        actions.push("Type A");
        actions.push("Type B");
        actions.push("Type C");

        // undo
        System.out.println("Undo: " + actions.pop());
    }
}