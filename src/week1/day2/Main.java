package week1.day2;

public class Main {
    public static void main(String[] args) {
        // User class
        User user = new User(1, "Yogesh Pattnaik", "yogeshofficial6feb@gmail.com", "admin", "pass@1234");
        System.out.println(user);
        System.out.println("Is Employee: " + user.hasRole("employee"));
        user.deactivate();
        System.out.println("Active: " + user.isActive());

        // Product class
        Product p = new Product(101, "Laptop", 75000.0, "Electronics", 10);
        System.out.println(p);
        System.out.println("In Stock: " + p.isInStock());
        p.sell(3);
        p.addStock(5);
        System.out.println("Total Value: " + p.getTotalValue());

        // BankAccount class
        BankAccount acc1 = new BankAccount("ACC001", "Alice", 10000.0, "SAVINGS");
        BankAccount acc2 = new BankAccount("ACC002", "Bob", 5000.0, "CURRENT");

        acc1.deposit(2000);
        acc1.withdraw(3000);
        acc1.transfer(acc2, 1500);

        System.out.println(acc1);
        System.out.println(acc2);

        // MathHelper class
        MathHelper mathHelper = new MathHelper();
        double area1 = mathHelper.circleArea(5.0);
        double area = MathHelper.circleArea(5.0);
        System.out.println("PI: " + MathHelper.PI);
        System.out.println("Count: " + MathHelper.getInstanceCount());
        System.out.println("Area of circle with radius 5: " + area1);
        System.out.println("Area of circle with radius 5: " + area);

        // Student Class
        int[] marks1 = {85, 90, 78, 92, 88};
        int[] marks2 = {55, 60, 70, 65, 58};

        Student s1 = new Student(1, "Alice", marks1);
        Student s2 = new Student(2, "Bob", marks2);

        System.out.println(s1);
        System.out.println(s2);
        System.out.println("Alice's highest: " + s1.getHighestMark());
    }
}
