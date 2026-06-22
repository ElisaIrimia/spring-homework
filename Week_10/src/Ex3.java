interface Message {
    void show();
}

interface StudentName {
    void print(String name);
}

interface Average {
    double calculate(double a, double b);
}

interface EvenCheck {
    boolean isEven(int number);
}

interface CurrentMessage {
    String getMessage();
}

interface Maximum {
    double max(double a, double b);
}

interface ArrayElement {
    void printElement(String element);
}

interface EmptyStringCheck {
    boolean isEmpty(String text);
}

interface CompareStrings {
    boolean compare(String s1, String s2);
}

public class Ex3 {

    public static void main(String[] args) {

        Message msg = () -> System.out.println("Hello Everybody");
        msg.show();

        StudentName student = (name) -> System.out.println(name);
        student.print("Mihai");

        Average avg = (a, b) -> (a + b) / 2;
        System.out.println("Average: " + avg.calculate(20, 20));

        EvenCheck even = number -> number % 2 == 0;
        System.out.println("Is even: " + even.isEven(8));

        CurrentMessage current = () -> "Current Message";
        System.out.println(current.getMessage());

        Maximum maximum = (a, b) -> (a > b) ? a : b;
        System.out.println("Maximum: " + maximum.max(15, 9));

        ArrayElement element = e -> System.out.println(e);

        String[] fruits = {"Ananas", "Capsuni", "Nectarine"};

        for (String fruit : fruits) {
            element.printElement(fruit);
        }

        EmptyStringCheck empty = text -> text.isEmpty();
        System.out.println("Empty: " + empty.isEmpty(""));


        CompareStrings compare = (s1, s2) -> s1.equals(s2);
        System.out.println("Compare: " + compare.compare("Java", "Java"));
    }
}