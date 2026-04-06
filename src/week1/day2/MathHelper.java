package week1.day2;

// Same concept in Java
public class MathHelper {
    public static final double PI = 3.14159;
    private static int instanceCount = 0;

    public static double circleArea(double radius) {
        return PI * radius * radius;
    }

    public MathHelper() {
        instanceCount++; // track how many objects created
    }

    public static int getInstanceCount() {
        return instanceCount;
    }
}
