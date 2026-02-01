// class demo {
//     public static void main(String[] args) {
//         System.out.println("hello world!");
//     }
// }


// operations 
// public class SumOfThreeNumbers {
//     public static void main(String[] args) {
//         // Step 1: Initialize three variables
//         int num1 = 10;
//         int num2 = 20;

//         int sum = num1 + num2 

//         System.out.println("The sum of the three numbers is: " + sum);
//     }
// }


//2nd question 
// public class ExpressionExamples {
//     public static void main(String[] args) {

//         int A = 10, B = 5, C = 3, D = 2, E = 4, F = 1;
//         int result1 = A + B - C;            
//         int result2 = A / B / C / D + E - F; 
//         int result3 = (A + B) * C - D;      
        
//         System.out.println("Result of A + B - C = " + result1);
//         System.out.println("Result of A / B / C / D + E - F = " + result2);
//         System.out.println("Result of (A + B) * C - D = " + result3);
        
//     }
// }


// scanner
// import java.util.Scanner;  

// public class SumOfThreeNumbersInput {
//     public static void main(String[] args) {

//         // Step 1: Create Scanner object to take input from user
//         Scanner sc = new Scanner(System.in);

//         // Step 2: Take three integer inputs from user
//         System.out.print("Enter first number: ");
//         int num1 = sc.nextInt();

//         System.out.print("Enter second number: ");
//         int num2 = sc.nextInt();

//         System.out.print("Enter third number: ");
//         int num3 = sc.nextInt();

//         // Step 3: Calculate the sum
//         int sum = num1 + num2 + num3;

//         // Step 4: Display the result
//         System.out.println("The sum of the three numbers is: " + sum);

//         // Step 5: Close the scanner (good practice)
//         sc.close();
//     }
// }


// 4th 
// import java.util.Scanner;

// public class EvenOddCheck {
//     public static void main(String[] args) {
//         Scanner scanner = new Scanner(System.in);

//         // Prompt user for input
//         System.out.print("Enter a number: ");
//         int number = scanner.nextInt();

//         // Check even or odd
//         if (number % 2 == 0) {
//             System.out.println(number + " is even.");
//         } else {
//             System.out.println(number + " is odd.");
//         }

//         scanner.close();
//     }
// }


// 5th laregest amomg 
// import java.util.Scanner;

// public class LargestNumber {
//     public static void main(String[] args) {
//         Scanner scanner = new Scanner(System.in);

//         // Take three numbers as input
//         System.out.print("Enter first number: ");
//         int num1 = scanner.nextInt();

//         System.out.print("Enter second number: ");
//         int num2 = scanner.nextInt();

//         System.out.print("Enter third number: ");
//         int num3 = scanner.nextInt();

//         // Find the largest number
//         int largest;

//         if (num1 >= num2 && num1 >= num3) {
//             largest = num1;
//         } else if (num2 >= num1 && num2 >= num3) {
//             largest = num2;
//         } else {
//             largest = num3;
//         }

//         // Print the result
//         System.out.println("The largest number is: " + largest);

//         scanner.close();
//     }
// }


// //5th
//  import java.util.Scanner;

// public class PositiveNegativezerocheck {
//     public static void main(String[] args) {
//         Scanner scanner = new Scanner(System.in);

//         // Take three numbers as input
//         System.out.print("Enter first number: ");
//         int num = scanner.nextInt();


//         // Find the positive 
//         int positive ;

//         if (num > 0 ) {
//             positive = num;
//         } else if (num < 0 ) {
//             num = negative;
//         } else {
//             largest = num3;
//         }

//         // Print the result
//         System.out.println("The largest number is: " + largest);

//         scanner.close();
//     }
// }


// import java.util.Scanner;

// public class AverageArray {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
        
//         System.out.print("Enter the number of elements: ");
//         int n = sc.nextInt();
        
//         int[] numbers = new int[n];
//         int sum = 0;
        
//         System.out.println("Enter " + n + " numbers:");
//         for (int i = 0; i < n; i++) {
//             numbers[i] = sc.nextInt();
//             sum += numbers[i];
//         }
        
//         double average = (double) sum / n;
        
//         System.out.println("Average of all elements: " + average);
        
//         sc.close();
//     }
// }


// public class StarPattern {
//     public static void main(String[] args) {
//         for (int i = 1; i <= 4; i++) {           // outer loop for rows
//             for (int j = 1; j <= i; j++) {       // inner loop for columns
//                 System.out.print("* ");
//             }
//             System.out.println();                // move to the next line after each row
//         }
//     }
// }


// import java.util.Scanner;

// public class PasswordCheck {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         String password;
        
//         do {
//             System.out.print("Enter password: ");
//             password = sc.nextLine();
            
//             if (!password.equals("admin123")) {
//                 System.out.println("Incorrect password. Try again.");
//             }
//         } while (!password.equals("admin123"));
        
//         System.out.println("Access Granted!");
        
//         sc.close();
//     }
// }


// public class EvenNumbers {
//     public static void main(String[] args) {
//         System.out.println("Even numbers from 1 to 100:");
        
//         for (int i = 1; i <= 100; i++) {
//             if (i % 2 == 0) {
//                 System.out.print(i + " ");
//             }
//         }
//     }
// }


// import java.util.Scanner;

// public class MultiplicationTable {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
        
//         System.out.print("Enter a number: ");
//         int num = sc.nextInt();
        
//         System.out.println("Multiplication Table of " + num + ":");
        
//         for (int i = 1; i <= 10; i++) {
//             System.out.println(num + " x " + i + " = " + (num * i));
//         }
        
//         sc.close();
//     }
// }



// public class Student {
//     // Data members
//     int studentId;
//     String studentName;

//     // Main method
//     public static void main(String[] args) {
//         // Create an object of Student
//         Student s1 = new Student();
//         s1.studentId = 11487;
//         s1.studentName = "Shruti gurjar";

//         // Display student information
//         System.out.println("Student ID: " + s1.studentId);
//         System.out.println("Student Name: " + s1.studentName);
//     }
// }

// import java.util.Scanner;
// public class Student{

//     int rollNumber;
//     String name;
//     float marks;

//     void getData(){
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter student name:");
//         name = sc.nextLine();
//         System.out.print("Enter roll number:");
//         rollNumber = sc.nextInt();
//         System.out.print("Enter student marks:");
//         marks = sc.nextFloat();


//     }

//     void showData(){
//         System.out.println("\n Student details");
//         System.out.println("Name:" + name);
//         System.out.println("R0ll number :" + rollNumber);
//         System.out.println("Marks :" + marks);
      

//     }

//     public static void main(String[] args){
//         Student s1 = new Student();
//         s1.getData();
//         s1.showData();
//     }

// }



// Parent class (Superclass)

// import java.util.Scanner;

// class University {
//     void subjectChoice() {
//         System.out.println("Every student must choose their own subject.");
//     }
// }
// // Child class (Subclass)
// class Student extends University {
//     void subjectChoice() {
//         System.out.println("Student has chosen java as their subject.");
//     }

//     public static void main(String[] args) {
//         Student s = new Student();

//         // Calling the overridden method
//         s.subjectChoice();
//     }
// }

//----------------------------- using ineterface also-----------------------------
// Superclass
// class Animal {
//     void makeSound() {
//         System.out.println("Animal makes a sound");
//     }
// }

// // Subclass Dog
// class Dog extends Animal {
//     @Override
//     void makeSound() {
//         System.out.println("Dog barks");
//     }
// }

// // Subclass Cat
// class Cat extends Animal {
//     @Override
//     void makeSound() {
//         System.out.println("Cat meows");
//     }
// }

// // Main class
// public class OverridingExample {
//     public static void main(String[] args) {
//         // Using Animal reference type
//         Animal a1 = new Animal();
//         Animal a2 = new Dog();
//         Animal a3 = new Cat();

//         // Calling the makeSound() method
//         a1.makeSound(); // Output: Animal makes a sound
//         a2.makeSound(); // Output: Dog barks
//         a3.makeSound(); // Output: Cat meows
//     }
// }
//-------------------------------------overloading---------------

// // Superclass
// class Student {
//     void displayDetails() {
//         System.out.println("This is a university student.");
//     }
// }
// // Subclass 1
// class Undergraduate extends Student {
//     @Override
//     void displayDetails() {
//         System.out.println("This is an undergraduate student.");
//     }
// }

// // Subclass 2
// class Postgraduate extends Student {
//     @Override
//     void displayDetails() {
//         System.out.println("This is a postgraduate student.");
//     }
// }

// // Main class
// public class UniversityExample {
//     public static void main(String[] args) {
//         // Create objects using Student reference type
//         Student s1 = new Student();
//         Student s2 = new Undergraduate();
//         Student s3 = new Postgraduate();

//         // Call the displayDetails() method for each
//         s1.displayDetails();
//         s2.displayDetails(); 
//         s3.displayDetails(); 
//     }
// }

// class university{
//     void subjectChoice(){
//         System.out.println("student can choose there subject according to there specilazation");
//     }

// class EngineeringStudent extends university(){
//     void subjectChoice(){
//         System.out.println();
//     }
// }

// }
 
// university program--------------------------------------------
class university{
    private String universityName ="vit university";
    void showdepartments(){
        class department{
            void display(String deptName){
                system.out.print("welcome to "+university+"-"+deptName)
            }
        }
    }
}