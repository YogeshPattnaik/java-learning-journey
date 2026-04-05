package week1.day1;

public class Main {
    public static void main(String[] args) {
        // use of class
        Person person = new Person();
        System.out.println("My name is " + person.name + " and I am " + person.age + " years old." + " I am " + (person.isActive ? "active" : "inactive") + " I have got " + person.grade + " grade in my education." + " and my height is " + person.height + " feet.");

        // strings and its features
        String firstName = "Yogesh";
        String lastName = "Pattnaik";
        String fullName = firstName + " " + lastName + "  ";
        System.out.println("test " + fullName.trim());
        System.out.println(fullName.length());
        System.out.println(fullName.toUpperCase());
        System.out.println(fullName.toLowerCase());
        System.out.println(fullName.charAt(0));
        System.out.println(fullName.substring(0, 4));
        System.out.println(fullName.replace("Yogesh", "Yogesh Pattnaik"));
        System.out.println(fullName.contains("Yogesh"));

        // string comparison
        String name = "Yogesh";
        String onlyName = "yogesh";
        System.out.println(name.equals(onlyName));

        // control flow
        // if else
        int age = 20;
        if (age >= 18) {
            System.out.println("You are eligible to vote");
        } else {
            System.out.println("You are not eligible to vote");
        }

        // switch case
        int grade = 10;
        switch (grade) {
            case 10:
                System.out.println("A");
                break;
            case 9:
                System.out.println("B");
                break;
            case 8:
                System.out.println("C");
                break;
            default:
                System.out.println("Invalid grade");
                break;
        }

        // modern switch case
        String grade1 = "A";
        String result = switch (grade1) {
            case "A" -> "Excellent";
            case "B" -> "Good";
            case "C" -> "Average";
            default -> "Invalid grade";
        };

        System.out.println(result);

        // ternary operator
        String isEligible = age >= 18 ? "Eligible" : "Not Eligible";
        System.out.println(isEligible);

        // loos
        // for loop
        for (int i = 0; i < 10; i++) {
            System.out.println("for loop " + i);
        }

        // while loop
        int j = 0;
        while (j < 10) {
            System.out.println("while loop " + j);
            j++;
        }

        // do while loop
        int k = 0;
        do {
            System.out.println("do while loop " + k);
            k++;
        } while (k < 10);

        // Enhanced for loop
        String[] fruits = {"Apple", "Banana", "Orange"};
        for (String fruit : fruits) {
            System.out.println("Enhanced for loop " + fruit);
        }

        System.out.println(add(6,2));
        System.out.println(greet("Yogesh"));
        printMessage("Hello, World!");
        System.out.println(add(2.5, 3.5));
        System.out.println(add(2, 3, 4));

        // Arrays
        int[] numbers = {10, 20, 300, 40, 50};
        String[] names = {"Yogesh", "Sanjeev", "Alisha"};

        System.out.println(numbers.length);

        Calculator calc = new Calculator();
        System.out.println(calc.add(26, 38));
        numberPattern();

        System.out.println(findMax(numbers));
    }

    // Java method
    public static int add (int a, int b) {
        return a * 8 + b * 5;
    }

    public static String greet(String name) {
        return "Hello, " + name + "!";
    }

    // void = no return value
    public static void printMessage(String msg) {
        System.out.println(msg);
    }

    public static double add(double a, double b) {
        return a + b;
    }

    public static int add(int a, int b, int c) {
        return a + b + c;
    }

    public static void numberPattern() {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static int findMax(int[] numbers) {
        int max = numbers[0];
        for (int num : numbers) {
            if (num > max) {
                max = num;
            }
        }
        return max;
    }
}