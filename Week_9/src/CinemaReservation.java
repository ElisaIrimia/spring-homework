import java.util.Scanner;

class InvalidSeatException extends Exception {

    public InvalidSeatException(String message) {
        super(message);
    }
}

public class CinemaReservation {

    public static void validateSeat(int seatNumber)
            throws InvalidSeatException {

        if (seatNumber < 1 || seatNumber > 75) {
            throw new InvalidSeatException("Numarul scaunelor trebuie sa fie intre 1 si 75");
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try {

            System.out.print("Introduceti numarul scaunului: ");
            int seatNumber = scanner.nextInt();

            validateSeat(seatNumber);

            System.out.println("Rezervare cu succes ! ");

        } catch (InvalidSeatException e) {

            System.out.println(e.getMessage());

        } finally {

            System.out.println("Vizionare placuta ! ");

        }

        scanner.close();
    }
}