import java.util.Scanner;

class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

class InvalidUsernameException extends Exception {
    public InvalidUsernameException(String message) {
        super(message);
    }
}

class PasswordValidation1 extends Exception {
    public PasswordValidation1(String message) {
        super(message);
    }
}

class InvalidGradeException extends Exception {
    public InvalidGradeException(String message) {
        super(message);
    }
}

public class StudentRegistrationSystem {

    // Age validation
    public static void validateAge(int age)
            throws InvalidAgeException {

        if (age < 18) {
            throw new InvalidAgeException("Varsta trebuie sa fie cel putin 18 ani");
        }
    }

    // Username validation
    public static void validateUsername(String username)
            throws InvalidUsernameException {

        if (username.length() < 4) {
            throw new InvalidUsernameException("Username-ul trebuie sa contina cel putin 4 caractere !");
        }
    }

    // Password validation
    public static void validatePassword(String password)
            throws InvalidPasswordException {

        if (password.length() < 5) {
            throw new InvalidPasswordException("Parola trebuie sa contina cel putin 5 caractere !");
        }
    }

    // Grade validation
    public static void validateGrade(double grade)
            throws InvalidGradeException {

        if (grade < 4 || grade > 10) {
            throw new InvalidGradeException("Nota trebuie sa fie intre 4 si 10 ");
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try {

            // Read data
            System.out.print("Introduceti varsta : ");
            int age = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Introduceti username-ul: ");
            String username = scanner.nextLine();

            System.out.print("Introduceti parola: ");
            String password = scanner.nextLine();

            System.out.print("Introduceti nota: ");
            double grade = scanner.nextDouble();

            validateAge(age);
            validateUsername(username);
            validatePassword(password);
            validateGrade(grade);

            System.out.println("Student inregistrat cu succes !");

        } catch (InvalidAgeException e) {

            System.out.println(e.getMessage());

        } catch (InvalidUsernameException e) {

            System.out.println(e.getMessage());

        } catch (InvalidPasswordException e) {

            System.out.println(e.getMessage());

        } catch (InvalidGradeException e) {

            System.out.println(e.getMessage());

        } finally {

            System.out.println("Thank you !");

        }

        scanner.close();
    }
}