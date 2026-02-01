// Program to implement method overloading in a single class

class OverloadDemo {

    void display(int a) {// Method with one integer parameter
        System.out.println("Display with 1 parameter: " + a);
    }

    void display(int a, int b) {// Overloaded method with two integer parameters
        System.out.println("Display with 2 parameters: " + a + ", " + b);
    }

    void display(String msg) {// Overloaded method with a string parameter
        System.out.println("Display with String parameter: " + msg);
    }
}

public class MethodOverloadingExample {
    public static void main(String[] args) {

        OverloadDemo obj = new OverloadDemo();

        obj.display(10);               // calls first method
        obj.display(10, 20);           // calls second method
        obj.display("Hello Java");     // calls third method
    }
}