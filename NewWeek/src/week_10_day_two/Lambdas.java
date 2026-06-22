package week_10_day_two;
interface Plant{
    void grow();
}



public class Lambdas {
    public static void main(String[] args) {
        Plant plant = () -> System.out.println("The plant is growing (clasa anonima)");
            plant.grow();
            Plant plantLambda = () -> System.out.println("The plant is growing (clasa Lambda)");
            plantLambda.grow();
        }
    }
