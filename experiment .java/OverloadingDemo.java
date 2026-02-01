// Program to implement Method Overloading using Static Methods in Java

class MathOperation {
    static int add(int a, int b) {// Static method with two integers
        return a + b;
    }
    static int add(int a, int b, int c) {
        return a + b + c;
    }
    static double add(double a, double b) { // Overloaded static method with two double values
        return a + b;
    }
}

public class OverloadingDemo {
    public static void main(String[] args) {

        System.out.println("Addition of two integers: " + MathOperation.add(10, 20));
        System.out.println("Addition of three integers: " + MathOperation.add(10, 20, 30));
        System.out.println("Addition of two doubles: " + MathOperation.add(5.5, 4.3));
    }
}


