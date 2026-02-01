// Program to call base class method using super keyword in Java

// Base class
class Parent {
    void show() {
        System.out.println("This is the Parent class method");
    }
}

// Derived class
class Child extends Parent {
    
    // Overriding show() method
    void show() {
        super.show();   // calling base class method
        System.out.println("This is the Child class method");
    }
}

public class SuperMethodDemo {
    public static void main(String[] args) {

        Child c = new Child();
        c.show();    // Calls child method which calls parent method through super
    }
}















 
