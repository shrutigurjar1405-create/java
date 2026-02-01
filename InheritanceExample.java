// // Base class

// import java.util.Scanner;

// class Index {
//     int count;
//     Index() {
//         count = 0;
//     }
//     Index(int c) {
//         count = c;
//     }
//     void increment() {            // Function to increment count
//         count++;
//     }
//     void display() {
//         System.out.println("Count = " + count);
//     }
// }

// class Index1 extends Index {       // Derived class
//     public void decrement() {
//         count -= 1;
//     }
// }
// public class InheritanceExample {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in); 

//         System.out.print("Enter initial count: ");
//         int c = sc.nextInt(); 
//         i.count = c;
//         Index1 i = new Index1();
//         i.increment();
//         i.display();
//         i.decrement();
//         i.display();
// }


import java.util.Scanner; 
class Index {
    int count;

    Index() {
        count = 0;
    }

    Index(int c) {
        count = c;
    }

    void increment() { 
        count++;
    }

    void display() {
        System.out.println("Count = " + count);
    }
}

// Derived class
class Index1 extends Index {
    void decrement() {
        count--;
    }
}

// Main class
public class InheritanceExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 

        System.out.print("Enter initial count: ");
        int c = sc.nextInt(); 

        Index1 i = new Index1(); 
        i.count = c;
        i.display();
        i.increment();
        i.display();
        i.decrement();
        i.display();
        sc.close(); 
    }
}

