import java.util.Optional;

public class OptionalDemo {
    public static void main(String[] args) {
       Double result =  calculateSquareRoot(-1);
        //System.out.println(result.toString());

        Optional<Double> resultOptionalDemo = calculateSquareRoot(-1);
        if (resultOptionalDemo.isPresent());
        System.out.println(Double.sum(15.0,resultOptionalDemo.get());
    }
    private static Double calculateSquareRoot(Integer number) {
        if (number < 0) {
            return null;
        }
        return Math.sqrt(number);
    }

    private static Optional<Double>  calculateSquareRoot(Integer number) {
        if (number < 0) {
            return null;
        }
        return Optional.of(Math.sqrt(number));
    }
}
