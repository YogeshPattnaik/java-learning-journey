package week1.day1;

public class Calculator {
    public static int add(int a, int b) { return a + b;}
    public static int sub(int a, int b) { return a - b;}
    public static int mul(int a, int b) { return a * b;}
    public static int div(int a, int b) {
        if (b == 0) {
            System.out.println("Cannot divide by zero");
            return 0;
        }
        return a / b;
    }

    public static double sqrt(double a) {
        if (a < 0) {
            System.out.println("Cannot take square root of negative number");
            return Double.NaN;
        }
        return Math.sqrt(a);
    }

    public static void main(String[] args) {
        System.out.println(add(2, 3));
        System.out.println(sub(2, 3));
        System.out.println(mul(2, 3));
        System.out.println(div(2, 3));
        System.out.println(sqrt(4));
    }
}
