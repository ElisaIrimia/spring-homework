import java.util.Scanner;

class InvalidPasswordException extends Exception {

    public InvalidPasswordException(String message) {
        super(message);
    }
}

public class PasswordValidation {

    public static void validatePassword(String password)
            throws InvalidPasswordException {

        if (password.length() < 5) {
            throw new InvalidPasswordException("Parola trebuie sa contina cel putin 5 caractere ");
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try {

            System.out.print("Introduceti parola: ");
            String password = scanner.nextLine();

            validatePassword(password);

            System.out.println("Parola acceptata");

        } catch (InvalidPasswordException e) {

            System.out.println(e.getMessage());

        }

        scanner.close();
    }
}