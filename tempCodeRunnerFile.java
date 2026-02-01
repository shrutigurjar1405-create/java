// Program to implement simple inheritance in Java

// Parent class
class Animal {
    void eat() {
        System.out.println("Animal is eating...");
    }
}


class Dog extends Animal { // Child class inheriting Animal
    void bark() {
        System.out.println("Dog is barking...");
    }
}

public class InheritanceDemo {
    public static void main(String[] args) {
        Dog d = new Dog();   // Creating object of child class
        d.eat(); // Calling parent class method using child object
        d.bark(); // Calling child class method
    }
}