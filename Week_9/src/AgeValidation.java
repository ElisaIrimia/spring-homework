import java.util.Scanner;

public class AgeValidation {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Introduceti varsta: ");
            int age = scanner.nextInt();

            validateAge(age);

            System.out.println("Accesul acordat");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        scanner.close();
    }

    public static void validateAge(int age) throws Exception {

        if (age < 18) {
            throw new Exception("Varsta trebuie sa fie cel putin 18 ani !");
        }
    }
}