import java.util.Scanner;

class InvalidScoreException extends Exception {

    public InvalidScoreException(String message) {
        super(message);
    }
}

public class ExamRegistration {

    public static void validateScore(int score) throws InvalidScoreException {

        if (score < 25 || score > 100) {
            throw new InvalidScoreException("Punctajul trebuie sa fie intre 25 si 100 ");
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Introduceti puctajul examenului ");
            int score = scanner.nextInt();

            validateScore(score);

            System.out.println("Inregistrare cu succes ");

        } catch (InvalidScoreException e) {

            System.out.println(e.getMessage());

        } finally {

            System.out.println("Program finalizat");

        }

        scanner.close();
    }
}