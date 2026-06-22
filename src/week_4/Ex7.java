package week_4;

class MathUtils {
    static int add(int a, int b) {
        return a + b;
    }

    static int subtract(int a, int b) {
        return a - b;
    }

    static boolean isEven(int number) {
        return number % 2 == 0;
    }

    static int max(int a, int b) {
        return a > b ? a : b;
    }
}

public class Ex7 {
    public static void main(String[] args) {
        System.out.println(MathUtils.add(3, 5));
        System.out.println(MathUtils.subtract(10, 4));
        System.out.println(MathUtils.isEven(6));
        System.out.println(MathUtils.max(7, 9));
    }
}